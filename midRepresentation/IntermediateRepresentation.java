package midRepresentation;



import org.apache.poi.ss.usermodel.*;

import dom.gantt.TaskAbstract;
import dom.gantt.Formatting;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class IntermediateRepresentation {
    private Formatting formatting;
    private String outputFilePath;

    public IntermediateRepresentation(String outputFilePath) {
        this.formatting = new Formatting(outputFilePath);
        this.outputFilePath = outputFilePath;
    }

  
   
    

    
   
    public void createExcel(List<TaskAbstract> tasks, int totalProjectTime) throws IOException {
        Workbook workbook = formatting.getWorkbook();
        Sheet sheet = workbook.createSheet("Intermediate Representation");

        
        formatting.createHeaderRow(sheet, totalProjectTime);

        
        int rowIndex = 1;
        for (TaskAbstract task : tasks) {
            formatting.createTaskRow(sheet, rowIndex++, task, totalProjectTime);
        }

        
        try (FileOutputStream fileOut = new FileOutputStream(outputFilePath)) {
            workbook.write(fileOut);
        }
    }
}