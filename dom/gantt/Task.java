package dom.gantt;

import java.util.ArrayList;
import java.util.List;

public class Task extends TaskAbstract {
    public int start;
    public int end;
    public double cost;
    public double effort;
    private List<TaskAbstract> subtasks;

    public Task(int taskId, String taskText, int containerTaskId, int start, int end, double cost, double effort) {
        super(taskId, taskText, containerTaskId);
        this.start = start;
        this.end = end;
        this.cost = cost;
        this.effort = effort;
        this.subtasks = new ArrayList<>();
    }

    @Override
    public int getTaskStart() {
        return start;
    }

    @Override
    public int getTaskEnd() {
        return end;
    }

    @Override
    public double getCost() {
        return cost;
    }

    @Override
    public double getEffort() {
        return effort;
    }

    @Override
    public boolean isSimple() {
        return subtasks.isEmpty();
    }

    @Override
    public List<TaskAbstract> getSubtasks() {
        return subtasks;
    }

    public void addSubtask(TaskAbstract subtask) {
        subtasks.add(subtask);
    }
    
    public boolean isTopLevel() {
    	return getTaskId() == 0;
    }
}