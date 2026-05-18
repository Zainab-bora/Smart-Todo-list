package RefactoredCode;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static TaskManager taskManager =
            new TaskManager();

    private static FileHandler fileHandler =
            new FileHandler();

    private static ReminderScheduler reminderScheduler =
            new ReminderScheduler();

    public static void main(String[] args) {

        loadSavedTasks();

        runMenu();
    }

    private static void runMenu() {

        int choice = 0;

        while (choice != 5) {

            displayMenu();

            try {

                System.out.print("Enter Choice: ");

                choice =
                        Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        handleAddTask();
                        break;

                    case 2:
                        taskManager.displayTasks();
                        break;

                    case 3:
                        handleDeleteTask();
                        break;

                    case 4:
                        saveTasks();
                        break;

                    case 5:
                        exitProgram();
                        break;

                    default:
                        System.out.println("Invalid Choice.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Enter Numbers Only.");
            }
        }
    }

    private static void displayMenu() {

        System.out.println("\n==============================");
        System.out.println(" SMART TODO LIST SYSTEM ");
        System.out.println("==============================");

        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Delete Task");
        System.out.println("4. Save Tasks");
        System.out.println("5. Exit");
    }

    private static void handleAddTask() {

        System.out.print("Enter Task Title: ");
        String taskTitle = scanner.nextLine();

        String taskDate = "";
        String taskTime = "";

        while (true) {

            try {

                System.out.print("Enter Date (dd/MM/yyyy): ");
                taskDate = scanner.nextLine();

                java.time.LocalDate.parse(
                        taskDate,
                        java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")
                );

                break;

            } catch (Exception e) {

                System.out.println("Invalid Date Format.");
            }
        }

        while (true) {

            try {

                System.out.print("Enter Time (24-hour HH:mm): ");
                taskTime = scanner.nextLine();

                java.time.LocalTime.parse(
                        taskTime,
                        java.time.format.DateTimeFormatter.ofPattern("HH:mm")
                );

                break;

            } catch (Exception e) {

                System.out.println("Invalid Time Format.");
            }
        }

        String reminderChoice;

        while (true) {

            System.out.print("Set Reminder? (yes/no): ");
            reminderChoice = scanner.nextLine();

            if (
                reminderChoice.equalsIgnoreCase("yes")
                ||
                reminderChoice.equalsIgnoreCase("no")
            ) {

                break;
            }

            System.out.println("Please Enter yes or no only.");
        }

        if (reminderChoice.equalsIgnoreCase("yes")) {

            ReminderTask reminderTask =
                    new ReminderTask(
                            taskTitle,
                            taskDate,
                            taskTime,
                            true
                    );

            taskManager.addTask(reminderTask);

            reminderScheduler.scheduleReminder(
                    reminderTask
            );

            System.out.println("Reminder Task Added.");

        } else {

            Task task =
                    new Task(
                            taskTitle,
                            taskDate,
                            taskTime
                    );

            taskManager.addTask(task);

            System.out.println("Normal Task Added.");
        }

        saveTasks();
    }

    private static void handleDeleteTask() {

        if (taskManager.getTaskCount() == 0) {

            System.out.println("No Tasks To Delete.");
            return;
        }

        taskManager.displayTasks();

        try {

            System.out.print(
                    "Enter Task Number To Delete: "
            );

            int selectedIndex =
                    Integer.parseInt(scanner.nextLine());

            taskManager.removeTask(selectedIndex - 1);

            saveTasks();

            System.out.println("Task Deleted.");

        } catch (Exception e) {

            System.out.println("Invalid Task Number.");
        }
    }

    private static void saveTasks() {

        fileHandler.saveTasks(
                taskManager.getTasks()
        );

        System.out.println("Tasks Saved Successfully.");
    }

    private static void loadSavedTasks() {

        ArrayList<Task> loadedTasks =
                fileHandler.loadTasks();

        for (Task task : loadedTasks) {

            taskManager.addTask(task);

            if (task instanceof ReminderTask) {

                reminderScheduler.scheduleReminder(
                        (ReminderTask) task
                );
            }
        }
    }

    private static void exitProgram() {

        saveTasks();

        System.out.println("Exiting Program.");
    }
}