package LegacyCode;

import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.*;
import java.util.Timer;
import java.util.TimerTask;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Task> tasks = new ArrayList<Task>();

        FileHandler fh = new FileHandler();

        ReminderScheduler rs = new ReminderScheduler();

        tasks = fh.loadTasks();

        int x = 0;

        while (x != 5) {

            System.out.println("\n==============================");
            System.out.println(" SMART TODO LIST SYSTEM ");
            System.out.println("==============================");

            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Save Tasks");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            try {

                x = Integer.parseInt(sc.nextLine());

                if (x == 1) {

                    System.out.print("Enter Task Title: ");
                    String t = sc.nextLine();

                    System.out.print("Enter Date (dd/MM/yyyy): ");
                    String d = sc.nextLine();

                    System.out.print("Enter Time (HH:mm): ");
                    String tm = sc.nextLine();

                    System.out.print("Set Reminder? (yes/no): ");
                    String r = sc.nextLine();

                    if (r.equalsIgnoreCase("yes")) {

                        ReminderTask rt = new ReminderTask(t, d, tm, true);

                        tasks.add(rt);

                        rs.scheduleReminder(rt);

                        System.out.println("Reminder Task Added!");

                    } else {

                        Task tt = new Task(t, d, tm);

                        tasks.add(tt);

                        System.out.println("Normal Task Added!");
                    }

                    fh.saveTasks(tasks);

                } else if (x == 2) {

                    if (tasks.size() == 0) {

                        System.out.println("No Tasks Found.");

                    } else {

                        System.out.println("\n------ TASK LIST ------");

                        for (int i = 0; i < tasks.size(); i++) {

                            System.out.println((i + 1) + ". " + tasks.get(i).display());
                        }
                    }

                } else if (x == 3) {

                    if (tasks.size() == 0) {

                        System.out.println("No Tasks To Delete.");

                    } else {

                        for (int i = 0; i < tasks.size(); i++) {

                            System.out.println((i + 1) + ". " + tasks.get(i).display());
                        }

                        System.out.print("Enter Task Number To Delete: ");

                        int temp = Integer.parseInt(sc.nextLine());

                        tasks.remove(temp - 1);

                        fh.saveTasks(tasks);

                        System.out.println("Task Deleted.");
                    }

                } else if (x == 4) {

                    fh.saveTasks(tasks);

                    System.out.println("Tasks Saved Successfully.");

                } else if (x == 5) {

                    fh.saveTasks(tasks);

                    System.out.println("Exiting Program...");

                } else {

                    System.out.println("Invalid Choice.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Please Enter Numbers Only.");

            } catch (ArrayIndexOutOfBoundsException e) {

                System.out.println("Invalid Task Number.");

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}

class Task {

    public String title;
    public String date;
    public String time;

    public Task(String t, String d, String tm) {

        title = t;
        date = d;
        time = tm;
    }

    public String display() {

        return title + " | " + date + " | " + time;
    }
}

abstract class Notifiable {

    abstract void notifyUser();
}

class ReminderTask extends Task {

    public boolean hasReminder;

    public ReminderTask(String t, String d, String tm, boolean r) {

        super(t, d, tm);

        hasReminder = r;
    }

    public String display() {

        return title + " | " + date + " | " + time + " | Reminder ON";
    }

    void reminderMessage() {

        System.out.println("Reminder Set For: " + title);
    }
}

class FileHandler {

    public void saveTasks(ArrayList<Task> tasks) {

        try {

            FileWriter fw = new FileWriter("LegacyCode/legacy_tasks.txt");

            for (int i = 0; i < tasks.size(); i++) {

                Task t = tasks.get(i);

                fw.write(t.title + "," + t.date + "," + t.time);

                if (t instanceof ReminderTask) {

                    fw.write(",YES");
                } else {

                    fw.write(",NO");
                }

                fw.write("\n");
            }

            fw.close();

        } catch (IOException e) {

            System.out.println("File Saving Error.");
        }
    }

    public ArrayList<Task> loadTasks() {

        ArrayList<Task> tasks = new ArrayList<Task>();

        try {

            File f = new File("LegacyCode/legacy_tasks.txt");

            if (!f.exists()) {

                f.createNewFile();
            }

            Scanner sc = new Scanner(f);

            while (sc.hasNextLine()) {

                String line = sc.nextLine();

                String[] parts = line.split(",");

                if (parts.length == 4) {

                    if (parts[3].equals("YES")) {

                        tasks.add(new ReminderTask(parts[0], parts[1], parts[2], true));

                    } else {

                        tasks.add(new Task(parts[0], parts[1], parts[2]));
                    }
                }
            }

            sc.close();

        } catch (Exception e) {

            System.out.println("File Loading Error.");
        }

        return tasks;
    }
}

class ReminderScheduler {

    Timer timer = new Timer();

    public void scheduleReminder(ReminderTask t) {

        try {

            String dt = t.date + " " + t.time;

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            LocalDateTime taskDateTime =
                    LocalDateTime.parse(dt, formatter);

            LocalDateTime now = LocalDateTime.now();

            long delay =
                    Duration.between(now, taskDateTime).toMillis();

            if (delay > 0) {

                timer.schedule(new TimerTask() {

                    public void run() {

                        System.out.println("\n================================");
                        System.out.println(" REMINDER ALERT ");
                        System.out.println("Task: " + t.title);
                        System.out.println("Due NOW!");
                        System.out.println("================================");
                    }

                }, delay);
            }

        } catch (Exception e) {

            System.out.println("Reminder Scheduling Failed.");
        }
    }
}