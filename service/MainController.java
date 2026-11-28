package service;

import java.io.*;
import java.util.*;



import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import dom.gantt.TaskAbstract;
import dom.gantt.Task;
import dom.gantt.TaskManager;
import dom.gantt.Formatting;
import util.FileTypes;
import util.ProjectInfo;

public class MainController implements IMainController {
	private TaskManager taskManager;
	private Formatting formatting;
	public MainController() {
		this.taskManager = new TaskManager();
	}

	@Override
	public List<String> load(String sourcePath, FileTypes filetype) {
		List<String> taskDescriptions = new ArrayList<>(); 
		try {
			switch(filetype) {
			
			case TSV:
				taskDescriptions = loadFromTSV(sourcePath);
				break;
			case XLS:
			case XLSX:
				taskDescriptions = loadFromExcel(sourcePath);
				break;
			default:
				throw new UnsupportedOperationException("File type not supported: " + filetype);
			}
			Collections.sort(taskDescriptions); 
		}catch (IOException e) {
			System.err.println("Error reading file: " + e.getMessage());
		}
		
		return taskDescriptions;
	}
	
	private List<String> loadFromTSV(String sourcePath) throws IOException {
	    List<String> taskDescriptions = new ArrayList<>();
	    try (BufferedReader reader = new BufferedReader(new FileReader(sourcePath))) {
	        String line;
	        while ((line = reader.readLine()) != null) {
	            TaskAbstract task = parseTaskFromTSV(line); 
	            taskManager.addTask(task); 
	            taskDescriptions.add(task.toString()); 
	        }
	        taskManager.associateSubtasks();
	        taskManager.updateTopLevelTask();
	    }
	    return taskDescriptions;
	}
	
	private List<String> loadFromExcel(String sourcePath) throws IOException {
	    List<String> taskDescriptions = new ArrayList<>();
	    try (FileInputStream fis = new FileInputStream(sourcePath);
	         Workbook workbook = sourcePath.endsWith(".xlsx") ? new XSSFWorkbook(fis) : new HSSFWorkbook(fis)) {

	        // Φόρτωση πρώτου φύλλου Excel
	        Sheet sheet = workbook.getSheetAt(0);

	        // Διάσχιση γραμμών και φόρτωση δεδομένων
	        for (Row row : sheet) {
	           // if (row.getRowNum() == 0) {
	            //    continue; // Παράκαμψη της πρώτης γραμμής (επικεφαλίδες)
	           // }

	            try {
	                TaskAbstract task = parseTaskFromExcel(row); // Ανάγνωση της γραμμής ως TaskAbstract
	                taskManager.addTask(task); // Προσθήκη του task στον διαχειριστή
	                taskDescriptions.add(task.toString()); // Προσθήκη της περιγραφής στη λίστα
	                
	            } catch (IllegalArgumentException e) {
	                System.err.println("Error parsing row " + row.getRowNum() + ": " + e.getMessage());
	            }
	        }
	        
	        taskManager.associateSubtasks();
	        taskManager.updateTopLevelTask();
	    } catch (Exception e) {
	        System.err.println("Error loading Excel file: " + e.getMessage());
	        throw e;
	    }
	    return taskDescriptions;
	}
	
	public boolean isDouble(String str) {
	    try {
	        Double.parseDouble(str);
	        return true;
	    } catch (NumberFormatException e) {
	        return false;
	    }
	}
	
	private TaskAbstract parseTaskFromTSV(String line) {
	    String[] fields = line.split("\t");
	    int taskId = Integer.parseInt(fields[0].trim());
	    String taskText = fields[1].trim();
	    int containerTaskId = Integer.parseInt(fields[2].trim());
	    Integer taskStart = null;
	    Integer taskEnd = null;
	    Double cost = null;
	    Double effort = null;
	    
	    if(fields.length > 3 && !fields[3].isEmpty()) {
	    	taskStart = parseIntOrNull(fields[3]);
	    }
	    if(fields.length > 4 && !fields[4].isEmpty()) {
	    	taskEnd = parseIntOrNull(fields[4]);
	    }
	    if(fields.length > 5 && !fields[5].isEmpty()) {
	    	cost = parseDoubleOrNull(fields[5]);
	    }
	    if(fields.length > 6 && !fields[6].isEmpty()) {
	    	effort = parseDoubleOrNull(fields[6]);
	    }
	    TaskAbstract task = new Task(taskId,taskText,containerTaskId,
	    		taskStart != null ? taskStart : 0,
	    		taskEnd != null ? taskEnd : 0,
	    		cost != null ? cost : 0.0,
	    		effort != null ? effort : 0.0);
	    
	    return task;
	}
	
	private Integer parseIntOrNull(String value) {
		try {
			return Integer.parseInt(value.trim());
		}catch(NumberFormatException e){
			return null;
		}
	}
	
	private Double parseDoubleOrNull(String value) {
		try {
			return Double.parseDouble(value.trim());
		}catch(NumberFormatException e){
			return null;
		}
	}
	
	
	private TaskAbstract parseTaskFromExcel(Row row) {
	    try {
	        // Ανάγνωση τιμών από τα κελιά
	        int taskId = (int) getNumericCellValue(row, 0, 0);
	        String taskName = getStringCellValue(row, 1, "");
	        int containerTaskId = (int) getNumericCellValue(row, 2, 0);
	        int start = (int) getNumericCellValue(row, 3, 0);
	        int end = (int) getNumericCellValue(row, 4, 0);
	        double cost = getNumericCellValue(row, 5, 0.0);
	        double effort = getNumericCellValue(row, 6, 0.0);

	        // Δημιουργία και επιστροφή του Task
	        return new Task(taskId, taskName, containerTaskId, start, end, cost, effort);

	    } catch (Exception e) {
	        throw new IllegalArgumentException("Invalid data in row " + row.getRowNum(), e);
	    }
	}

	// Βοηθητική μέθοδος για ανάγνωση αριθμητικών δεδομένων
	private double getNumericCellValue(Row row, int cellIndex, double defaultValue) {
	    Cell cell = row.getCell(cellIndex);
	    if (cell != null && cell.getCellType() == CellType.NUMERIC) {
	        return cell.getNumericCellValue();
	    }
	    return defaultValue;
	}

	// Βοηθητική μέθοδος για ανάγνωση δεδομένων String
	private String getStringCellValue(Row row, int cellIndex, String defaultValue) {
	    Cell cell = row.getCell(cellIndex);
	    if (cell != null && cell.getCellType() == CellType.STRING) {
	        return cell.getStringCellValue();
	    }
	    return defaultValue;
	}
	@Override
	public ProjectInfo prepareTargetWorkbook(FileTypes fileType, String targetPath) {
		this.formatting = new Formatting(targetPath);
	    int totalTasks = taskManager.getAllTasks().size();
	    int topLevelTasks = taskManager.getTopLevelTasksOnly().size();
	    
	    return new ProjectInfo(
	        "Project Name", 
	        targetPath, 
	        targetPath, 
	        totalTasks, 
	        topLevelTasks
	    );
	}

	@Override
	public List<TaskAbstract> getAllTasks() {
		return taskManager.getAllTasks();
	}

	@Override
	public List<TaskAbstract> getTopLevelTasksOnly() {
		return taskManager.getTopLevelTasksOnly();
	}

	@Override
	public List<TaskAbstract> getTasksInRange(int firstIncluded, int lastIncluded) {
		return taskManager.getTasksInRange(firstIncluded, lastIncluded);
	}

	@Override
	public boolean rawWriteToExcelFile(List<TaskAbstract> tasks, String filePath) {
		if (tasks == null) {
		    throw new IllegalArgumentException("Invalid data provided for writing to Excel");
		}
		if (filePath == null || filePath.trim().isEmpty()) {
		    throw new IllegalArgumentException("Invalid file path provided");
		}
		String filePathh = filePath;
		try(Workbook workbook = new XSSFWorkbook()){
			Sheet sheet = workbook.createSheet("Tasks");
			
			Row headerRow = sheet.createRow(0);
			String[] headers = {"","Task ID", "Task Text","Container Task ID", "Start" ,
					"End","Cost","Effort"};
			
			for(int i = 0; i < headers.length;i++) {
				Cell cell = headerRow.createCell(i);
				cell.setCellValue(headers[i]);
			}
			
			int rowNum = 1; 
			for(TaskAbstract task : tasks) {
				Row row = sheet.createRow(rowNum++);
				//kenh prwth sthlh
				row.createCell(0).setCellValue("");
				//Task ID 
				row.createCell(1).setCellValue(task.getTaskId());
				//Task Text
				row.createCell(2).setCellValue(task.getTaskText());
				//Container Task ID
				row.createCell(3).setCellValue(task.getContainerTaskId());
				//Start
				row.createCell(4).setCellValue(task.getTaskStart());
				//End
				row.createCell(5).setCellValue(task.getTaskEnd());
				//Cost
				row.createCell(6).setCellValue(task.getCost());
				//Effort
				row.createCell(7).setCellValue(task.getEffort());
			}
			for(int i = 0; i < headers.length;i++) {
				sheet.autoSizeColumn(i);
			}
			//Εγγραφή στο αρχείο
			try(FileOutputStream fos = new FileOutputStream(filePathh)){
				workbook.write(fos);
			}
			System.out.println("Excel file successfully created: "+ filePathh);
			return true;
		}catch (IOException e) {
			System.err.println("Error writing to Excel file: "+e.getMessage());
			return false;
		}
	}

	@Override
	public String addFontedStyle(String styleName, short styleFontColor, short styleFontHeightInPoints,
			String styleFontName, boolean styleFontBold, boolean styleFontItalic, boolean styleFontStrikeout,
			short styleFillForegroundColor, String styleFillPatternString, String HorizontalAlignmentString,
			boolean styleWrapText) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean createNewSheet(Workbook workbook, String sheetName, List<TaskAbstract> tasks,
	        CellStyle headerStyle, CellStyle topBarStyle, CellStyle topDataStyle,
	        CellStyle nonTopBarStyle, CellStyle nonTopDataStyle, CellStyle normalStyle) {
	    
	    	if (workbook == null || tasks == null) {
	    		return false;
	    	}

	    	try {
	    		Sheet sheet = workbook.createSheet(sheetName);
	        
	    		// Create and style header row
	    		Row headerRow = sheet.createRow(0);
	    		// Βασικές επικεφαλίδες
	    		String[] baseHeaders = {"Level", "Task ID", "Task Text", "Cost", "Effort"};
	        
	    		// Δημιουργία βασικών επικεφαλίδων
	    		for (int i = 0; i < baseHeaders.length; i++) {
	    			Cell cell = headerRow.createCell(i);
	    			cell.setCellValue(baseHeaders[i]);
	    			cell.setCellStyle(headerStyle);
	    		}
	        
	    		// Προσθήκη αριθμημένων στηλών 1-30
	    		for (int i = 1; i <= 30; i++) {
	    			Cell cell = headerRow.createCell(baseHeaders.length + i - 1);
	    			cell.setCellValue(i);
	    			cell.setCellStyle(headerStyle);
	    		}

	    		// Process tasks
	    		int rowIndex = 1;
	    		for (TaskAbstract task : tasks) {
	    			Row row = sheet.createRow(rowIndex++);
	    			boolean isTopLevel = !task.isSimple();
	            
	    			// Δημιουργία βασικών κελιών
	    			Cell[] baseCells = new Cell[baseHeaders.length];
	            
	    			// Level
	    			baseCells[0] = row.createCell(0);
	    			baseCells[0].setCellValue(isTopLevel ? "TOP" : "");
	            
	    			// Task ID
	    			baseCells[1] = row.createCell(1);
	    			baseCells[1].setCellValue(task.getTaskId());
	            
	    			// Task Text
	    			baseCells[2] = row.createCell(2);
	    			baseCells[2].setCellValue(task.getTaskText());
	            
	    			// Cost
	    			baseCells[3] = row.createCell(3);
	    			baseCells[3].setCellValue(task.getCost());
	            
	    			// Effort
	    			baseCells[4] = row.createCell(4);
	    			baseCells[4].setCellValue(task.getEffort());

	    			// Εφαρμογή στυλ στα βασικά κελιά
	    			CellStyle dataStyle = isTopLevel ? topDataStyle : nonTopDataStyle;
	    			for (Cell cell : baseCells) {
	    				cell.setCellStyle(dataStyle);
	    			}

	    			// Δημιουργία και χρωματισμός κελιών για τη διάρκεια του task
	    			for (int i = 1; i <= 30; i++) {
	    				Cell timeCell = row.createCell(baseHeaders.length + i - 1);
	    				if (i >= task.getTaskStart() && i <= task.getTaskEnd()) {
	    					// Το κελί είναι μέσα στη διάρκεια του task
	    					timeCell.setCellStyle(isTopLevel ? topBarStyle : nonTopBarStyle);
	    				} else {
	    					// Το κελί είναι εκτός διάρκειας του task
	    					timeCell.setCellStyle(normalStyle);
	    				}
	    			}
	    		}

	    		// Auto-size μόνο για τις βασικές στήλες
	    		for (int i = 0; i < baseHeaders.length; i++) {
	    			sheet.autoSizeColumn(i);
	    		}
	        
	    		// Σταθερό πλάτος για τις αριθμημένες στήλες
	    		for (int i = baseHeaders.length; i < baseHeaders.length + 30; i++) {
	    			sheet.setColumnWidth(i, 1000); // Προσάρμοσε το νούμερο για το επιθυμητό πλάτος
	    		}

	    		return true;
	        
	    	} catch (Exception e) {
	    		e.printStackTrace();
	    		return false;
	    	}
	}
	@Override
	public boolean createNewSheet(String sheetName, List<TaskAbstract> tasks, String headerStyleName,
			String topBarStyleName, String topDataStyleName, String nonTopBarStyleName, String nonTopDataStyleName,
			String normalStyleName) {
		// TODO Auto-generated method stub
		return false;
	}
}