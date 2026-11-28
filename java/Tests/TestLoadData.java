package Tests;

import org.junit.Before;
import org.junit.Test;
import app.ApplicationController;
import java.util.List;
import dom.gantt.TaskAbstract;
import util.FileTypes;
import static org.junit.Assert.*;

public class TestLoadData {
    private ApplicationController appController;

    private static final String INPUT_TSV = "src/test/resources/input/EggsScrambled.tsv";
    private static final String INPUT_XLS = "src/test/resources/input/EggsScrambled.xls";
    private static final String INPUT_XLSX = "src/test/resources/input/EggsScrambled.xlsx";

    @Before
    public void setUp() {
        appController = new ApplicationController();
    }

    @Test
    public void testLoadValidTSVFile() {
        List<String> resultTSV = appController.load(INPUT_TSV, FileTypes.TSV);
        assertNotNull("Valid TSV file should not return null", resultTSV);
        assertFalse("Valid TSV file should not be empty", resultTSV.isEmpty());
    }

    @Test
    public void testLoadValidXLSFile() {
        List<String> resultXLS = appController.load(INPUT_XLS, FileTypes.XLS);
        assertNotNull("Valid XLS file should not return null", resultXLS);
        assertFalse("Valid XLS file should not be empty", resultXLS.isEmpty());
    }

    @Test
    public void testLoadValidXLSXFile() {
        List<String> resultXLSX = appController.load(INPUT_XLSX, FileTypes.XLSX);
        assertNotNull("Valid XLSX file should not return null", resultXLSX);
        assertFalse("Valid XLSX file should not be empty", resultXLSX.isEmpty());
    }

    @Test
    public void testVerifyTasksLoaded() {
        appController.load(INPUT_XLSX, FileTypes.XLSX);
        List<TaskAbstract> allTasks = appController.getAllTasks();
        assertNotNull("Task list should not be null", allTasks);
        assertFalse("Task list should not be empty", allTasks.isEmpty());
    }
}