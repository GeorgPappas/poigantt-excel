package dom.gantt;

public class TopLevelTask extends Task {
    public TopLevelTask(int taskId, String taskText, int start, int end, double cost, double effort) {
        super(taskId, taskText, 0, start, end, cost, effort); // containerTaskId = 0 is top-level
    }

    @Override
    public double getCost() {
        
        double totalCost = super.getCost();
        for (TaskAbstract subtask : this.getSubtasks()) {
            totalCost += subtask.getCost();
        }
        return totalCost;
    }

    @Override
    public double getEffort() {
        
        double totalEffort = super.getEffort();
        for (TaskAbstract subtask : this.getSubtasks()) {
            totalEffort += subtask.getEffort();
        }
        return totalEffort;
    }

    @Override
    public int getTaskEnd() {
        
        int end = super.getTaskEnd();
        for (TaskAbstract subtask : this.getSubtasks()) {
            end = Math.max(end, subtask.getTaskEnd());
        }
        return end;
    }

    @Override
    public int getTaskStart() {
       
        int start = super.getTaskStart();
        for (TaskAbstract subtask : this.getSubtasks()) {
            start = Math.min(start, subtask.getTaskStart());
        }
        return start;
    }
}