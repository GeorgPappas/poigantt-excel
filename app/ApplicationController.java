package app;


import java.io.IOException;
import java.util.List;
import java.util.Objects;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;

import dom.gantt.Formatting;

import dom.gantt.TaskAbstract;
import service.IMainController;
import service.MainControllerFactory;
import util.FileTypes;
import util.ProjectInfo;

public class ApplicationController {
	private MainControllerFactory factory;
	private IMainController mainController;
	private Formatting formatting;
	
	
	public ApplicationController() {
		this.factory = new MainControllerFactory ();
		this.mainController = factory.createMainController();
		
		if (Objects.isNull(this.mainController)){
			System.err.println("MainController : null controller, exiting.");
			System.exit(-1);
		}
		
		
    }
	
	
	public List<String> load(String fileName, FileTypes filetype) {
		return this.mainController.load(fileName, filetype);
	}

	public ProjectInfo prepareTargetWorkbook(FileTypes fileType, String targetPath) {
		this.formatting = new Formatting(targetPath);
		return this.mainController.prepareTargetWorkbook(fileType, targetPath);
	}
	//Formatting formatting = new Formatting(targetPath);

	public List<TaskAbstract> getAllTasks(){
		return this.mainController.getAllTasks();
	}

	public List<TaskAbstract> getTopLevelTasksOnly(){
		return this.mainController.getTopLevelTasksOnly();
	}


	public List<TaskAbstract> getTasksInRange(int firstIncluded, int lastIncluded){
		return this.mainController.getTasksInRange(firstIncluded, lastIncluded);
	}

	public String addFontedStyle(String styleName, short styleFontColor, short styleFontHeightInPoints, 
	        String styleFontName, boolean styleFontBold, boolean styleFontItalic, 
	        boolean styleFontStrikeout, short styleFillForegroundColor,
	        String styleFillPatternString, String horizontalAlignmentString, 
	        boolean styleWrapText) {
	    
	    CellStyle customStyle = this.formatting.createCustomStyle(
	        styleFontName, 
	        styleFontHeightInPoints, 
	        styleFontBold, 
	        styleFontItalic, 
	        styleFontStrikeout,
	        HorizontalAlignment.valueOf(horizontalAlignmentString.toUpperCase()),
	        IndexedColors.valueOf(IndexedColors.class, "COLOR_" + styleFontColor)
	    );
	    
	    this.formatting.addCustomStyle(styleName, customStyle);
	    return styleName;
	}

	public boolean createNewSheet(String sheetName, List<TaskAbstract> tasks) {
	    return this.mainController.createNewSheet(
	        this.formatting.getWorkbook(), 
	        sheetName, 
	        tasks, 
	        this.formatting.getStyle("HeaderTitleStyle"),
	        this.formatting.getStyle("TopTaskBarStyle"),
	        this.formatting.getStyle("TopTaskDataStyle"),
	        this.formatting.getStyle("NonTopTaskBarStyle"),
	        this.formatting.getStyle("NonTopTaskDataStyle"),
	        this.formatting.getStyle("Normal")
	    );
	}

	//public boolean rawWriteToExcelFile(List<TaskAbstract> tasks) {
	//	return this.mainController.rawWriteToExcelFile(tasks);
	//}
	
	public void saveWorkbook(String filePath) throws IOException {
	    this.formatting.saveToFile(filePath);
	}
	
}//end class
