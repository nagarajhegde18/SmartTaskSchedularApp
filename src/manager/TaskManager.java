package manager;

import model.Task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
    }

    public Task getNextTask() {
        return tasks.stream().sorted().findFirst().orElse(null);
    }

    public List<Task> getAllTasks() {
        return tasks.stream().sorted().collect(Collectors.toList());
    }

    public List<Task> getHighPriorityTasks() {
        return tasks.stream()
                .filter(t -> t.getPriority() >= 8) // threshold = 8+
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Task> getTodayTasks() {
        return tasks.stream()
                .filter(t -> t.getDeadline().toLocalDate().equals(LocalDate.now()))
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Task> getTasksRaw() {
        return tasks; // for saving/loading
    }

    public void setTasks(List<Task> newTasks) {
        tasks.clear();
        tasks.addAll(newTasks);
    }
}
