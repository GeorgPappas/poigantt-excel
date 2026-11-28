package Tests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;




@RunWith(Suite.class)
@SuiteClasses({ FormattingTest.class, GanttChartTest.class, IntermediateRepresentationTest.class, OutputFileCreationTest.class, TaskRetrievalTest.class , TestLoadData.class})
public class AllTests {
	//no need to add sth here. The above directives simply run all tests
}
