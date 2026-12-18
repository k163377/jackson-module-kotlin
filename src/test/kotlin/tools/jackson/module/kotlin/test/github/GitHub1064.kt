package tools.jackson.module.kotlin.test.github

import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import tools.jackson.databind.exc.InvalidNullException
import tools.jackson.module.kotlin.jsonMapper
import tools.jackson.module.kotlin.kotlinModule
import tools.jackson.module.kotlin.readValue
import kotlin.test.assertEquals

class GitHub1064 {
    private val mapper = jsonMapper { addModule(kotlinModule()) }

    // From the issue
    data class RegistryJsonApiResponse(
        val wrapped: Map<String, List<Map<String, Any?>>>?,
        val unwrapped: List<Map<String, Any?>>?,
        val plain: Map<String, Any?>?,
    )

    data class NestedList(val value: List<List<Int?>>)
    data class NestedArray(val value: Array<Array<Int?>>)
    data class TripleNestedList(val value: List<List<List<Int?>>>)
    data class NullableMiddleList(val value: List<List<List<Int>?>>)

    // Failed before databind#5742 was fixed: the outer `contentNulls = FAIL` was applied to inner levels as well
    @Nested
    inner class NullableInnerContent {
        @Test
        fun unwrapped() {
            val result = mapper.readValue<RegistryJsonApiResponse>("""{"unwrapped":[{"target":null}]}""")
            assertEquals(listOf(mapOf("target" to null)), result.unwrapped)
        }

        @Test
        fun wrapped() {
            val result = mapper.readValue<RegistryJsonApiResponse>("""{"wrapped":{"SourceEntity":[{"target":null}]}}""")
            assertEquals(mapOf("SourceEntity" to listOf(mapOf("target" to null))), result.wrapped)
        }

        @Test
        fun nestedList() {
            val result = mapper.readValue<NestedList>("""{"value":[[null]]}""")
            assertEquals(listOf(listOf(null)), result.value)
        }

        @Test
        fun nestedArray() {
            val result = mapper.readValue<NestedArray>("""{"value":[[null]]}""")
            assertEquals(listOf(listOf(null)), result.value.map { it.toList() })
        }

        @Test
        fun tripleNestedList() {
            val result = mapper.readValue<TripleNestedList>("""{"value":[[[null]]]}""")
            assertEquals(listOf(listOf(listOf(null))), result.value)
        }

        @Test
        fun nullableMiddleList() {
            val result = mapper.readValue<NullableMiddleList>("""{"value":[[null]]}""")
            assertEquals(listOf(listOf(null)), result.value)
        }
    }

    // Passed before the fix as well
    @Nested
    inner class Unchanged {
        @Test
        fun plain() {
            val result = mapper.readValue<RegistryJsonApiResponse>("""{"plain":{"target":null}}""")
            assertEquals(mapOf("target" to null), result.plain)
        }

        @Test
        fun nullOuterContentIsStillRejected() {
            assertThrows<InvalidNullException> {
                mapper.readValue<RegistryJsonApiResponse>("""{"unwrapped":[null]}""")
            }
            assertThrows<InvalidNullException> {
                mapper.readValue<NullableMiddleList>("""{"value":[null]}""")
            }
        }
    }
}
