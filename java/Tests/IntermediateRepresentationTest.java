package Tests;

import java.io.File;
import java.io.IOException;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import dom.gantt.TaskAbstract;
import midRepresentation.IntermediateRepresentation;
import service.MainController;
import util.FileTypes;
import static org.junit.Assert.*;

public class IntermediateRepresentationTest {
    private MainController controller;

    private static final String INPUT_XLS = "src/test/resources/input/EggsScrambled.xls";
    private static final String INPUT_XLSX = "src/test/resources/input/EggsScrambled.xlsx";
    private static final String INPUT_TSV = "src/test/resources/input/EggsScrambled.tsv";

    @Before
    public void setup() {
        controller = new MainController();
    }

    private int getTotalTime(List<TaskAbstract> tasks) {
        return tasks.stream()
                .mapToInt(TaskAbstract::getTaskEnd)
                .max()
                .orElse(0);
    }

    // --- ALL TASKS ---

    @Test
    public void testCreateIntermediateRepresentationOfTasksXLS() throws IOException {
        controller.load(INPUT_XLS, FileTypes.XLS);
        List<TaskAbstract> allTasks = controller.getAllTasks();

        String outputPath = "test_all_xls.xls";
        IntermediateRepresentation mid = new IntermediateRepresentation(outputPath);
        mid.createExcel(allTasks, getTotalTime(allTasks));

        File outputFile = new File(outputPath);
        assertTrue("The output file should exist", outputFile.exists());
        outputFile.delete();
    }

    @Test
    public void testCreateIntermediateRepresentationOfTasksXLSX() throws IOException {
        controller.load(INPUT_XLSX, FileTypes.XLSX);
        List<TaskAbstract> allTasks = controller.getAllTasks();

        String outputPath = "test_all_xlsx.xlsx";
        IntermediateRepresentation mid = new IntermediateRepresentation(outputPath);
        mid.createExcel(allTasks, getTotalTime(allTasks));

        File outputFile = new File(outputPath);
        assertTrue("The output file should exist", outputFile.exists());
        outputFile.delete();
    }

    @Test
    public void testCreateIntermediateRepresentationOfTasksTSV() throws IOException {
        controller.load(INPUT_TSV, FileTypes.TSV);
        List<TaskAbstract> allTasks = controller.getAllTasks();

        String outputPath = "test_all_tsv.xlsx";
        IntermediateRepresentation mid = new IntermediateRepresentation(outputPath);
        mid.createExcel(allTasks, getTotalTime(allTasks));

        File outputFile = new File(outputPath);
        assertTrue("The output file should exist", outputFile.exists());
        outputFile.delete();
    }

    // --- TOP-LEVEL TASKS ---

    @Test
    public void testCreateIntermediateRepresentationForTopLevelTasksXLS() throws IOException {
        controller.load(INPUT_XLS, FileTypes.XLS);
        List<TaskAbstract> topTasks = controller.getTopLevelTasksOnly();

        String outputPath = "test_top_xls.xls";
        IntermediateRepresentation mid = new IntermediateRepresentation(outputPath);
        mid.createExcel(topTasks, getTotalTime(topTasks));

        File outputFile = new File(outputPath);
        assertTrue("The output file should exist", outputFile.exists());
        outputFile.delete();
    }

    @Test
    public void testCreateIntermediateRepresentationForTopLevelTasksXLSX() throws IOException {
        controller.load(INPUT_XLSX, FileTypes.XLSX);
        List<TaskAbstract> topTasks = controller.getTopLevelTasksOnly();

        String outputPath = "test_top_xlsx.xlsx";
        IntermediateRepresentation mid = new IntermediateRepresentation(outputPath);
        mid.createExcel(topTasks, getTotalTime(topTasks));

        File outputFile = new File(outputPath);
        assertTrue("The output file should exist", outputFile.exists());
        outputFile.delete();
    }

    @Test
    public void testCreateIntermediateRepresentationForTopLevelTasksTSV() throws IOException {
        controller.load(INPUT_TSV, FileTypes.TSV);
        List<TaskAbstract> topTasks = controller.getTopLevelTasksOnly();

        String outputPath = "test_top_tsv.xlsx";
        IntermediateRepresentation mid = new IntermediateRepresentation(outputPath);
        mid.createExcel(topTasks, getTotalTime(topTasks));

        File outputFile = new File(outputPath);
        assertTrue("The output file should exist", outputFile.exists());
        outputFile.delete();
    }

    // --- RANGED TASKS ---

    @Test
    public void testCreateIntermediateRepresentationForRangedTasksXLS() throws IOException {
        controller.load(INPUT_XLS, FileTypes.XLS);
        List<TaskAbstract> rangedTasks = controller.getTasksInRange(100, 200);

        String outputPath = "test_ranged_xls.xls";
        IntermediateRepresentation mid = new IntermediateRepresentation(outputPath);
        mid.createExcel(rangedTasks, getTotalTime(rangedTasks));

        File outputFile = new File(outputPath);
        assertTrue("The output file should exist", outputFile.exists());
        outputFile.delete();
    }

    @Test
    public void testCreateIntermediateRepresentationForRangedTasksXLSX() throws IOException {
        controller.load(INPUT_XLSX, FileTypes.XLSX);
        List<TaskAbstract> rangedTasks = controller.getTasksInRange(100, 200);

        String outputPath = "test_ranged_xlsx.xlsx";
        IntermediateRepresentation mid = new IntermediateRepresentation(outputPath);
        mid.createExcel(rangedTasks, getTotalTime(rangedTasks));

        File outputFile = new File(outputPath);
        assertTrue("The output file should exist", outputFile.exists());
        outputFile.delete();
    }

    @Test
    public void testCreateIntermediateRepresentationForRangedTasksTSV() throws IOException {
        controller.load(INPUT_TSV, FileTypes.TSV);
        List<TaskAbstract> rangedTasks = controller.getTasksInRange(100, 200);

        String outputPath = "test_ranged_tsv.xlsx";
        IntermediateRepresentation mid = new IntermediateRepresentation(outputPath);
        mid.createExcel(rangedTasks, getTotalTime(rangedTasks));

        File outputFile = new File(outputPath);
        assertTrue("The output file should exist", outputFile.exists());
        outputFile.delete();
    }

    // --- INVALID OUTPUT FORMAT ---

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidOutputFormat() {
        new IntermediateRepresentation("output.txt");
    }
}