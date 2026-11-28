package Tests;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.junit.Test;
import static org.junit.Assert.*;

import dom.gantt.Formatting;
import dom.gantt.Task;
import dom.gantt.TaskAbstract;
import service.MainController;

public class GanttChartTest {

    @Test
    public void testCreateGanttSheet() throws IOException {
        List<TaskAbstract> tasks = Arrays.asList(
                new Task(1, "Task 1", 0, 1, 10, 100.0, 8.0),
                new Task(2, "Task 2", 0, 11, 15, 50.0, 4.0),
                new Task(3, "Task 3", 0, 16, 30, 200.0, 16.0)
        );

        String outputPath = "test_gantt_chart.xlsx";
        MainController controller = new MainController();
        Formatting formatting = new Formatting(outputPath);

        boolean created = controller.createNewSheet(
                formatting.getWorkbook(),
                "Gantt Diagram",
                tasks,
                formatting.getStyle("HeaderTitlesStyle"),
                formatting.getStyle("TopTaskBarStyle"),
                formatting.getStyle("TopTaskDataStyle"),
                formatting.getStyle("NonTopTaskBarStyle"),
                formatting.getStyle("NonTopTaskDataStyle"),
                formatting.getStyle("Normal")
        );

        assertTrue("Gantt chart sheet should be created", created);

        Sheet sheet = formatting.getWorkbook().getSheet("Gantt Diagram");
        assertNotNull("Sheet 'Gantt Diagram' should exist", sheet);
        assertEquals("Sheet should have 1 header row + 3 task rows", 4, sheet.getPhysicalNumberOfRows());

        formatting.saveToFile(outputPath);

        File tempFile = new File(outputPath);
        assertTrue("The excel file didn't get created", tempFile.exists());
        tempFile.delete();
    }
}