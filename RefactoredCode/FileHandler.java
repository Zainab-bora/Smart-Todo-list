package RefactoredCode;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileHandler {

    private static final String FILE_NAME = "Refactored_Tasks.txt";

    public void saveTasks(ArrayList<Task> tasks) {

        try {

            FileWriter writer = new FileWriter(FILE_NAME);

            for (Task task : tasks) {

                writer.write(task.getTitle() + ",");
                writer.write(task.getDate() + ",");
                writer.write(task.getTime());

                if (task instanceof ReminderTask) {
                    writer.write(",YES");
                } else {
                    writer.write(",NO");
                }

                writer.write("\n");
            }

            writer.close();

        } catch (IOException e) {

            System.out.println("Error Saving Tasks.");
        }
    }

    public ArrayList<Task> loadTasks() {

        ArrayList<Task> tasks = new ArrayList<>();

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {

                file.createNewFile();
            }

            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();

                String[] parts = line.split(",");

                if (parts.length == 4) {

                    String title = parts[0];
                    String date = parts[1];
                    String time = parts[2];
                    String reminder = parts[3];

                    if (reminder.equals("YES")) {

                        tasks.add(
                            new ReminderTask(title, date, time, true)
                        );

                    } else {

                        tasks.add(
                            new Task(title, date, time)
                        );
                    }
                }
            }

            scanner.close();

        } catch (IOException e) {

            System.out.println("Error Loading Tasks.");
        }

        return tasks;
    }
}