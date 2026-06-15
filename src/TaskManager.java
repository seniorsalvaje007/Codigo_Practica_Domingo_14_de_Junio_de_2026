import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<String> tasks = new ArrayList<>();

    public void addTask(String task) {
        if (task != null && !task.isEmpty()) {
            tasks.add(task);
        }
    }

    public List<String> getTasks() {
        return new ArrayList<>(tasks); // Devuelve copia para proteger el encapsulamiento
    }
}