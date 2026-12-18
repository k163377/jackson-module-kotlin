import org.junit.platform.launcher.core.*;
import org.junit.platform.launcher.listeners.*;
import static org.junit.platform.engine.discovery.DiscoverySelectors.*;
import java.io.*;
public class CheckSuite {
 public static void main(String[] args) throws Exception {
  var listener = new SummaryGeneratingListener();
  var request = LauncherDiscoveryRequestBuilder.request()
   .selectors(selectClass("tools.jackson.module.kotlin.test.github.GitHub1064"),selectClass("tools.jackson.module.kotlin.NestedStrictNullChecksInternalsTest")).build();
  LauncherFactory.create().execute(request, listener);
  var s=listener.getSummary();
  System.out.println(s.getTestsSucceededCount()+"/"+s.getTestsFoundCount()+" failed="+s.getTestsFailedCount()+" skips="+s.getTestsSkippedCount());
  for(var f:s.getFailures()){System.out.println(f.getTestIdentifier().getDisplayName()+" "+f.getException().toString().split("\\n")[0]);}
 }
}
