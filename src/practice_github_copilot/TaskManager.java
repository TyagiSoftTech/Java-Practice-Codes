
package practice_github_copilot;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a task with a description and a done flag.
 */
class Task {
    private String description;
    private boolean done;

    public Task(String description) {
        this.description = description;
        this.done = false;
    }

    public String getDescription() {
        return description;
    }

    public boolean isDone() {
        return done;
    }

    public void markDone() {
        this.done = true;
    }

    @Override
    public String toString() {
        return "Task{description='" + description + "', done=" + done + "}";
    }
}
public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();

    /**
     * Adds a new task with the given description.
     * @param description the task description
     */
    public void addTask(String description) {
        tasks.add(new Task(description));
    }

    /**
     * Returns the list of all tasks.
     * @return list of tasks
     */
    public List<Task> listTasks() {
        return new ArrayList<>(tasks);
    }

    /**
     * Marks the first task with the given description as done.
     * @param description the description to search for
     * @return true if a task was marked as done, false otherwise
     */
    public boolean markTaskAsDone(String description) {
        for (Task task : tasks) {
            if (task.getDescription().equals(description) && !task.isDone()) {
                task.markDone();
                return true;
            }
        }
        return false;
    }
}