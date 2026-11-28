package dom.gantt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TaskManager {
    private ArrayList<TaskAbstract> tasks;
    //private HashMap<TaskAbstract, TaskAbstract> parentsChildMap;
    
    public TaskManager() {
        tasks = new ArrayList<>();
        //this.parentsChildMap = new HashMap<>();
    }
    
    public void associateSubtasks() {
    	Map<Integer, TaskAbstract> tasksMap = new HashMap<>();
    	for (TaskAbstract task : tasks) {
    		tasksMap.put(task.getTaskId(), task);
    	}
    	
    	for (TaskAbstract task : tasks) {
    		if(task.getContainerTaskId() != 0) {
    			TaskAbstract parentTask = tasksMap.get(task.getContainerTaskId());
    		
    			if (parentTask != null) {
    				parentTask.getSubtasks().add(task);
    			}
    		}
    	}
    }
    
    
    public ArrayList<TaskAbstract> updateTopLevelTask() {
        for (TaskAbstract task : tasks) {
            if (task instanceof Task && task.getContainerTaskId() == 0) { 
                
                Task topLevelTask = (Task) task;
                
                
                double totalCost = 0;
                double totalEffort = 0;
                int minStart = Integer.MAX_VALUE;
                int maxEnd = Integer.MIN_VALUE;   

                for (TaskAbstract subtask : topLevelTask.getSubtasks()) {
                	System.out.println("" + subtask);
                    totalCost += subtask.getCost();
                    totalEffort += subtask.getEffort();

                    // find minim start kai latest End
                    minStart = Math.min(minStart, subtask.getTaskStart());
                    maxEnd = Math.max(maxEnd, subtask.getTaskEnd());
                }

                // Ενημέρωση των πεδίων του top-level task
                topLevelTask.cost = totalCost;          
                topLevelTask.effort = totalEffort;      
                topLevelTask.start = minStart;      
                topLevelTask.end = maxEnd;          
            }
        }
        return tasks;
    }
    public void addTask(TaskAbstract task) {
        tasks.add(task);
    }

    public List<TaskAbstract> getAllTasks() {
        return tasks;
    }

    public List<TaskAbstract> getTopLevelTasksOnly() {
        return tasks.stream()
                .filter(task -> task.getContainerTaskId() == 0)
                .collect(Collectors.toList());
    }

    public List<TaskAbstract> getTasksInRange(int firstIncluded, int lastIncluded) {
    	if (firstIncluded > lastIncluded) {
            throw new IllegalArgumentException("Invalid range provided");
        }
    	return tasks.stream()
                .filter(task -> task.getTaskId() >= firstIncluded && task.getTaskId() <= lastIncluded)
                .collect(Collectors.toList());
    }
}
