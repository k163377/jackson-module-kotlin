package tools.jackson.module.kotlin.test.github

import com.fasterxml.jackson.annotation.JsonCreator
import org.junit.jupiter.api.assertThrows
import tools.jackson.databind.exc.InvalidFormatException
import tools.jackson.databind.exc.MismatchedInputException
import tools.jackson.module.kotlin.defaultMapper
import tools.jackson.module.kotlin.readValue
import kotlin.test.Test
import kotlin.test.assertEquals

// The value wrapped by a value class is deserialized as its full generic type, not as the erased class.
class Github1301 {
    data class User(val id: Int)

    @JvmInline
    value class Box<T>(val value: T)

    @JvmInline
    value class NumberBox<T : Number>(val value: T)

    @JvmInline
    value class ListBox<T>(val value: List<T>)

    @JvmInline
    value class Users(val value: List<User>)

    data class BoxDto(val box: Box<String>)
    data class NullableBoxDto(val box: Box<String>?)
    data class UserBoxDto(val box: Box<User>)
    data class NestedArgumentDto(val box: Box<Map<String, List<User>>>)
    data class ListBoxDto(val box: ListBox<User>)
    data class StarProjectionDto(val box: NumberBox<*>)

    @Test
    fun mismatchedInputForParameterIsRejected() {
        assertThrows<MismatchedInputException> {
            defaultMapper.readValue<BoxDto>("""{"box":{"x":1}}""")
        }
    }

    @Test
    fun mismatchedInputForNullableParameterIsRejected() {
        assertThrows<MismatchedInputException> {
            defaultMapper.readValue<NullableBoxDto>("""{"box":{"x":1}}""")
        }
    }

    @Test
    fun mismatchedInputForRootIsRejected() {
        assertThrows<MismatchedInputException> {
            defaultMapper.readValue<Box<String>>("""{"x":1}""")
        }
    }

    @Test
    fun mismatchedInputForElementIsRejected() {
        assertThrows<MismatchedInputException> {
            defaultMapper.readValue<List<Box<String>>>("""[{"x":1}]""")
        }
    }

    @Test
    fun typeArgumentIsUsed() {
        val result = defaultMapper.readValue<UserBoxDto>("""{"box":{"id":1}}""")

        assertEquals(UserBoxDto(Box(User(1))), result)
    }

    @Test
    fun nestedTypeArgumentIsUsed() {
        val result = defaultMapper.readValue<NestedArgumentDto>("""{"box":{"a":[{"id":1}]}}""")

        assertEquals(NestedArgumentDto(Box(mapOf("a" to listOf(User(1))))), result)
    }

    @Test
    fun typeArgumentInWrappedTypeIsUsed() {
        val result = defaultMapper.readValue<ListBoxDto>("""{"box":[{"id":1}]}""")

        assertEquals(ListBoxDto(ListBox(listOf(User(1)))), result)
    }

    @Test
    fun elementTypeOfNonGenericValueClassIsUsed() {
        val result = defaultMapper.readValue<Users>("""[{"id":1}]""")

        assertEquals(Users(listOf(User(1))), result)
    }

    @Test
    fun starProjectionIsLimitedToUpperBound() {
        val result = defaultMapper.readValue<StarProjectionDto>("""{"box":1}""")

        assertEquals(StarProjectionDto(NumberBox(1)), result)
        assertThrows<MismatchedInputException> {
            defaultMapper.readValue<StarProjectionDto>("""{"box":{"x":1}}""")
        }
    }

    @JvmInline
    value class ComparableListBox<T : Comparable<T>>(val value: List<T>)

    data class OuterDto<T : Comparable<T>>(val box: Box<T>, val listBox: ComparableListBox<T>)

    // Comparable cannot be deserialized, so the upper bound is not used in place of an unknown type argument.
    @Test
    fun upperBoundOfUnknownTypeArgumentIsNotUsed() {
        val result = defaultMapper.readValue<OuterDto<Int>>("""{"box":1,"listBox":[2]}""")

        assertEquals(OuterDto(Box(1), ComparableListBox(listOf(2))), result)
    }

    @JvmInline
    value class UserCount(val value: Int) {
        companion object {
            @JvmStatic
            @JsonCreator
            fun creator(users: List<User>): UserCount = UserCount(users.sumOf { it.id })
        }
    }

    @Test
    fun elementTypeOfFactoryArgumentIsUsed() {
        val result = defaultMapper.readValue<UserCount>("""[{"id":1},{"id":2}]""")

        assertEquals(UserCount(3), result)
    }

    // T of the factory function is not T of the value class.
    @JvmInline
    value class Wrapping<T>(val value: T) {
        companion object {
            @JvmStatic
            @JsonCreator
            fun <T> creator(element: T): Wrapping<List<T>> = Wrapping(listOf(element))
        }
    }

    @Test
    fun typeParameterOfFactoryIsIndependent() {
        val result = defaultMapper.readValue<Wrapping<List<String>>>("\"a\"")

        assertEquals(Wrapping(listOf("a")), result)
    }

    @Test
    fun typeArgumentIsUsedForMapKey() {
        val result = defaultMapper.readValue<Map<Box<Int>, String>>("""{"1":"a"}""")

        assertEquals(mapOf(Box(1) to "a"), result)
    }

    @Test
    fun mismatchedMapKeyIsRejected() {
        assertThrows<InvalidFormatException> {
            defaultMapper.readValue<Map<Box<Int>, String>>("""{"a":"a"}""")
        }
    }
}
