package dom.gantt;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import dom.gantt.TaskAbstract;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Formatting {
    private Workbook workbook;
    private Map<String, CellStyle> styleGallery;
    public Formatting(String filePath) {
        // Corrected file type check
        if (filePath.endsWith(".xlsx")) {
            this.workbook = new XSSFWorkbook();
        } else if (filePath.endsWith(".xls")) {
            this.workbook = new HSSFWorkbook();
        } else {
            throw new IllegalArgumentException("Unsupported file format. Use .xlsx or .xls");
        }
        this.styleGallery = new HashMap<>();
        makeDefaultStyles();
    }
    
    public void makeDefaultStyles() {
        styleGallery.put("Normal", createNormalStyle());
        styleGallery.put("DefaultHeaderStyle", createHeaderStyle());
        styleGallery.put("TopTaskBarStyle", createTopTaskBarStyle());
        styleGallery.put("TopTaskDataStyle", createTopTaskDataStyle());
        styleGallery.put("NonTopTaskBarStyle", createNonTopTaskBarStyle());
        styleGallery.put("NonTopTaskDataStyle", createNonTopTaskDataStyle());
        styleGallery.put("HeaderTitlesStyle", createHeaderTitlteStyle());
    }
    private CellStyle createHeaderTitlteStyle() {
    	CellStyle style = workbook.createCellStyle();
    	Font font = workbook.createFont();
    	font.setFontName("Arial");
    	font.setFontHeightInPoints((short)12);
    	font.setBold(true);
    	style.setFont(font);
    	style.setFillForegroundColor(IndexedColors.VIOLET.getIndex());
    	style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
    	style.setAlignment(HorizontalAlignment.CENTER);
    	return style;
    }
    private CellStyle createNormalStyle() {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setFontName("Arial");
        font.setFontHeightInPoints((short) 10);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.LEFT);
        return style;
    }

    private CellStyle createHeaderStyle() {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setFontName("Arial");
        font.setFontHeightInPoints((short) 13);
        font.setBold(true);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setBorderBottom(BorderStyle.THIN);
        style.setFillForegroundColor(IndexedColors.GREY_50_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        return style;
    }

    private CellStyle createTopTaskBarStyle() {
        CellStyle style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }

    private CellStyle createTopTaskDataStyle() {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontName("Arial");
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }

    private CellStyle createNonTopTaskBarStyle() {
        CellStyle style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }

    private CellStyle createNonTopTaskDataStyle() {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setFontName("Arial");
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.LEFT);
        return style;
    }
    
    public CellStyle createCustomStyle(
            String fontName, 
            short fontSize, 
            boolean isBold, 
            boolean isItalic, 
            boolean isStrikeout,
            HorizontalAlignment alignment,
            IndexedColors fontColor
        ) {
            CellStyle style = workbook.createCellStyle();
            Font font = workbook.createFont();
            
            font.setFontName(fontName);
            font.setFontHeightInPoints(fontSize);
            font.setBold(isBold);
            font.setItalic(isItalic);
            font.setStrikeout(isStrikeout);
            font.setColor(fontColor.getIndex());
            
            style.setFont(font);
            style.setAlignment(alignment);
            
            return style;
        }

    public void addCustomStyle(String styleName, CellStyle style) {
        styleGallery.put(styleName, style);
    }

    public CellStyle getStyle(String styleName) {
        return styleGallery.getOrDefault(styleName, styleGallery.get("Normal"));
    }

    public void saveToFile(String filePath) throws IOException {
        if (workbook == null) {
            throw new IllegalStateException("Workbook has not been initialized");
        }
        
        try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
            workbook.write(fileOut);
        }
    }

    public Workbook getWorkbook() {
        return this.workbook;
    }
    
    public void createHeaderRow(Sheet sheet, int totalProjectTime) {
        Row headerRow = sheet.createRow(0);
        headerRow.setRowStyle(getStyle("HeaderTitleStyle"));
        
        
        String[] headers = {"", "Type", "Cost", "Effort"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(getStyle("HeaderTitleStyle"));
        }
        
        
        for (int time = 1; time <= totalProjectTime + 1; time++) {//isos na valw perissotero i ligoteri arithmisi tha deiksei sto teliko arxeio
            Cell cell = headerRow.createCell(headers.length + time - 1);
            cell.setCellValue(time);
            cell.setCellStyle(getStyle("HeaderTitleStyle"));
        }
    }
    public void createTaskRow(Sheet sheet, int rowIndex, TaskAbstract task, int totalProjectTime) {
        Row row = sheet.createRow(rowIndex);
        
  
        CellStyle taskDataStyle = !task.isSimple() ? getStyle("TopTaskDataStyle") : getStyle("NonTopTaskDataStyle");
        CellStyle taskBarStyle = !task.isSimple() ? getStyle("TopTaskBarStyle") : getStyle("NonTopTaskBarStyle");

       
        row.createCell(0).setCellValue("");

        
        Cell typeCell = row.createCell(1);
        typeCell.setCellValue(!task.isSimple() ? "TOP" : "");
        typeCell.setCellStyle(taskDataStyle);

        Cell costCell = row.createCell(2);
        costCell.setCellValue(task.getCost());
        costCell.setCellStyle(taskDataStyle);

        Cell effortCell = row.createCell(3);
        effortCell.setCellValue(task.getEffort());
        effortCell.setCellStyle(taskDataStyle);

        for (int time = 1; time <= totalProjectTime; time++) {
            Cell durationCell = row.createCell(4 + time - 1);
            if (time >= task.getTaskStart() && time <= task.getTaskEnd()) {
                durationCell.setCellValue("");  
                durationCell.setCellStyle(taskBarStyle); 
            }
        }
    }
}