public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        manager.addTask("Optimizar algoritmos de ordenamiento");
        manager.addTask("Configurar AWS Lambda");

        System.out.println("Tus tareas actuales:");
        for (String task : manager.getTasks()) {
            System.out.println("- " + task);
        }
    }
}