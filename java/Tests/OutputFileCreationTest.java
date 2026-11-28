package Tests;

import org.junit.Before;
import org.junit.Test;
import java.io.File;
import java.io.IOException;
import java.util.List;
import dom.gantt.Formatting;
import dom.gantt.TaskAbstract;
import service.MainController;
import util.FileTypes;
import static org.junit.Assert.*;

public class OutputFileCreationTest {
    private MainController controller;

    private static final String INPUT_XLSX = "src/test/resources/input/EggsScrambled.xlsx";

    @Before
    public void setup() {
        controller = new MainController();
        controller.load(INPUT_XLSX, FileTypes.XLSX);
    }

    @Test
    public void testCreateNewExcelFile() {
        List<TaskAbstract> allTasks = controller.getAllTasks();
        String outputPath = "output.xlsx";
        boolean result = controller.rawWriteToExcelFile(allTasks, outputPath);
        File outputFile = new File(outputPath);
        assertTrue("File should be created successfully", result);
        assertTrue("File should exist", outputFile.exists());
        outputFile.delete();
    }

    @Test
    public void testCreateNewSheetInExcelFile() throws IOException {
        List<TaskAbstract> allTasks = controller.getAllTasks();
        String outputPath = "NewSheet.xlsx";
        Formatting formatting = new Formatting(outputPath);

        boolean result = controller.createNewSheet(
                formatting.getWorkbook(),
                "New Sheet",
                allTasks,
                formatting.getStyle("HeaderTitlesStyle"),
                formatting.getStyle("TopTaskBarStyle"),
                formatting.getStyle("TopTaskDataStyle"),
                formatting.getStyle("NonTopTaskBarStyle"),
                formatting.getStyle("NonTopTaskDataStyle"),
                formatting.getStyle("Normal")
        );

        formatting.saveToFile(outputPath);

        File outputFile = new File(outputPath);
        assertTrue("Sheet should be created in the excel file", result);
        assertTrue("File should exist", outputFile.exists());
        outputFile.delete();
    }

    @Test
    public void testCreateFileWithInvalidData() {
        try {
            controller.rawWriteToExcelFile(null, "output.xlsx");
            fail("Expected IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Expected error message", "Invalid data provided for writing to Excel", e.getMessage());
        }
    }

    @Test
    public void testCreateFileWithInvalidPath() {
        List<TaskAbstract> allTasks = controller.getAllTasks();
        try {
            controller.rawWriteToExcelFile(allTasks, "");
            fail("Expected IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Expected error message", "Invalid file path provided", e.getMessage());
        }
    }
}