package RefactoredCode;

import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks;

    public TaskManager() {

        tasks = new ArrayList<>();
    }

    public void addTask(Task task) {

        tasks.add(task);
    }

    public void removeTask(int index) {

        tasks.remove(index);
    }

    public ArrayList<Task> getTasks() {

        return tasks;
    }

    public int getTaskCount() {

        return tasks.size();
    }

    public void displayTasks() {

        if (tasks.isEmpty()) {

            System.out.println("No Tasks Found.");
            return;
        }

        System.out.println("\n------ TASK LIST ------");

        for (int i = 0; i < tasks.size(); i++) {

            System.out.println((i + 1) + ". " + tasks.get(i).display());
        }
    }
}