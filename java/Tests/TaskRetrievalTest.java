package Tests;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import dom.gantt.TaskAbstract;
import service.MainController;
import util.FileTypes;
import java.util.List;

public class TaskRetrievalTest {
    private MainController controller;

    private static final String INPUT_TSV = "src/test/resources/input/EggsScrambled.tsv";
    private static final String INPUT_XLS = "src/test/resources/input/EggsScrambled.xls";
    private static final String INPUT_XLSX = "src/test/resources/input/EggsScrambled.xlsx";

    @Before
    public void setup() {
        controller = new MainController();
    }

    @Test
    public void testRetrieveTasksFromTSV() {
        controller.load(INPUT_TSV, FileTypes.TSV);
        List<TaskAbstract> allTasks = controller.getAllTasks();
        assertNotNull("The list of all tasks should not be null (TSV File)", allTasks);
        assertFalse("The list of all tasks should not be empty (TSV File)", allTasks.isEmpty());
    }

    @Test
    public void testRetrieveTasksFromXLS() {
        controller.load(INPUT_XLS, FileTypes.XLS);
        List<TaskAbstract> allTasks = controller.getAllTasks();
        assertNotNull("The list of all tasks should not be null (XLS File)", allTasks);
        assertFalse("The list of all tasks should not be empty (XLS File)", allTasks.isEmpty());
    }

    @Test
    public void testRetrieveTasksFromXLSX() {
        controller.load(INPUT_XLSX, FileTypes.XLSX);
        List<TaskAbstract> allTasks = controller.getAllTasks();
        assertNotNull("The list of all tasks should not be null (XLSX File)", allTasks);
        assertFalse("The list of all tasks should not be empty (XLSX File)", allTasks.isEmpty());
    }

    @Test
    public void testRetrieveTopLevelTasksTSV() {
        controller.load(INPUT_TSV, FileTypes.TSV);
        List<TaskAbstract> topTasks = controller.getTopLevelTasksOnly();
        assertNotNull("The list of top level tasks should not be null", topTasks);
        assertFalse("The list of top level tasks should not be empty", topTasks.isEmpty());
        for (TaskAbstract task : topTasks) {
            assertFalse("All tasks in the list should be top-level tasks", task.isSimple());
        }
    }

    @Test
    public void testRetrieveTopLevelTasksXLS() {
        controller.load(INPUT_XLS, FileTypes.XLS);
        List<TaskAbstract> topTasks = controller.getTopLevelTasksOnly();
        assertNotNull("The list of top level tasks should not be null", topTasks);
        assertFalse("The list of top level tasks should not be empty", topTasks.isEmpty());
        for (TaskAbstract task : topTasks) {
            assertFalse("All tasks in the list should be top-level tasks", task.isSimple());
        }
    }

    @Test
    public void testRetrieveTopLevelTasksXLSX() {
        controller.load(INPUT_XLSX, FileTypes.XLSX);
        List<TaskAbstract> topTasks = controller.getTopLevelTasksOnly();
        assertNotNull("The list of top level tasks should not be null", topTasks);
        assertFalse("The list of top level tasks should not be empty", topTasks.isEmpty());
        for (TaskAbstract task : topTasks) {
            assertFalse("All tasks in the list should be top-level tasks", task.isSimple());
        }
    }

    @Test
    public void testRetrieveTasksInRangeInvalidTSV() {
        controller.load(INPUT_TSV, FileTypes.TSV);
        try {
            controller.getTasksInRange(10, 5);
            fail("System did not throw an exception for invalid range");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid range provided", e.getMessage());
        }
    }

    @Test
    public void testRetrieveTasksInRangeInvalidXLS() {
        controller.load(INPUT_XLS, FileTypes.XLS);
        try {
            controller.getTasksInRange(10, 5);
            fail("System did not throw an exception for invalid range");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid range provided", e.getMessage());
        }
    }

    @Test
    public void testRetrieveTasksInRangeInvalidXLSX() {
        controller.load(INPUT_XLSX, FileTypes.XLSX);
        try {
            controller.getTasksInRange(10, 5);
            fail("System did not throw an exception for invalid range");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid range provided", e.getMessage());
        }
    }
}