package main;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import app.ApplicationController;
import dom.gantt.TaskAbstract;
import dom.gantt.TaskManager;
import dom.gantt.Formatting;
import util.FileTypes;
import util.ProjectInfo;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ApplicationController appController = new ApplicationController();

        try {
            // Ζήτηση του μονοπατιού του αρχείου εισόδου
            System.out.print("Enter the file path of the source file: ");
            String sourceFilePath = scanner.nextLine();

            // Επιλογή τύπου αρχείου εισόδου
            System.out.print("Enter the type of the source file (TSV/XLS/XLSX): ");
            String fileTypeInput = scanner.nextLine().trim().toUpperCase();
            FileTypes fileType = FileTypes.valueOf(fileTypeInput);

            // Φόρτωση δεδομένων
            List<String> taskDescriptions = appController.load(sourceFilePath, fileType);
            System.out.println("Loaded tasks:");
            taskDescriptions.forEach(System.out::println);

            // Ζήτηση του μονοπατιού για το τελικό αρχείο
            System.out.print("Enter the target file path for the output Excel file: ");
            String targetFilePath = scanner.nextLine();

            // Ετοιμασία του workbook και λήψη πληροφοριών έργου
            ProjectInfo projectInfo = appController.prepareTargetWorkbook(FileTypes.XLSX, targetFilePath);
            System.out.println("Project Information:");
            System.out.println(projectInfo);

            // Ανάκτηση όλων των tasks
            List<TaskAbstract> allTasks = appController.getAllTasks();
            TaskManager taskManager = new TaskManager();
            taskManager.getAllTasks().sort(Comparator.comparingInt(TaskAbstract::getTaskStart));
            // Δημιουργία του διαγράμματος στο Excel
            String sheetName = "Gantt Chart";
            boolean sheetCreated = appController.createNewSheet(sheetName, allTasks);
            if (sheetCreated) {
                System.out.println("Gantt chart sheet created successfully.");
            } else {
                System.err.println("Failed to create Gantt chart sheet.");
            }

            // Αποθήκευση του αρχείου
            Formatting formatting = new Formatting(targetFilePath);
            appController.saveWorkbook(targetFilePath);
            System.out.println("Excel file saved successfully at: " + targetFilePath);
            
        } catch (IllegalArgumentException e) {
            System.err.println("Error: Invalid input - " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error: Could not save Excel file - " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred - " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}