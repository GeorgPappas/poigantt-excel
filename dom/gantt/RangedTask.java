package dom.gantt;

import java.util.List;
import java.util.ArrayList;

public class RangedTask extends Task {
    private int rangeStart;
    private int rangeEnd;
    private List<Task> tasksInRange; 

    
    public RangedTask(int rangeStart, int rangeEnd, List<Task> allTasks) {
        super(-1, "Ranged Task", 0, rangeStart, rangeEnd, 0, 0); // Dummy ID = den exoyme taskId sthn ranged giauto -1 & Text για RangedTask  , cost kai effort 0 sthn arxh
        this.rangeStart = rangeStart;
        this.rangeEnd = rangeEnd;
        this.tasksInRange = filterTasksByRange(allTasks); 
    }

    
    private List<Task> filterTasksByRange(List<Task> allTasks) {
        List<Task> tasksInRange = new ArrayList<>();
        for (Task task : allTasks) {
            if (task.getTaskEnd() >= rangeStart && task.getTaskStart() <= rangeEnd) {
                tasksInRange.add(task);
            }
        }
        return tasksInRange;
    }

    
    @Override
    public double getCost() {
        double totalCost = 0;
        for (Task t : tasksInRange) {
            totalCost += t.getCost();
        }
        return totalCost;
    }

   
    @Override
    public double getEffort() {
        double totalEffort = 0;
        for (Task t : tasksInRange) {
            totalEffort += t.getEffort();
        }
        return totalEffort;
    }

    
    @Override
    public int getTaskStart() {
        int minStart = Integer.MAX_VALUE;
        for (Task t : tasksInRange) {
            minStart = Math.min(minStart, t.getTaskStart());
        }
        return minStart == Integer.MAX_VALUE ? rangeStart : minStart;
    }

    
    @Override
    public int getTaskEnd() {
        int maxEnd = Integer.MIN_VALUE;
        for (Task t : tasksInRange) {
            maxEnd = Math.max(maxEnd, t.getTaskEnd());
        }
        return maxEnd == Integer.MIN_VALUE ? rangeEnd : maxEnd;
    }

   
    @Override
    public boolean isSimple() {
        return false;
    }

    
    @Override
    public List<TaskAbstract> getSubtasks() {
        return new ArrayList<>(this.tasksInRange); 
    }
}
