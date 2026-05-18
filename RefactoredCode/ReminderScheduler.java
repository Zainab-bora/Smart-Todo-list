package RefactoredCode;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Timer;
import java.util.TimerTask;

public class ReminderScheduler {

    private Timer timer;

    public ReminderScheduler() {

        timer = new Timer();
    }

    public void scheduleReminder(ReminderTask reminderTask) {

        try {

            String dateTimeText =
                    reminderTask.getDate() + " " +
                    reminderTask.getTime();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            LocalDateTime taskDateTime =
                    LocalDateTime.parse(dateTimeText, formatter);

            LocalDateTime currentDateTime =
                    LocalDateTime.now();

            long delay =
                    Duration.between(
                            currentDateTime,
                            taskDateTime
                    ).toMillis();

            if (delay > 0) {

                timer.schedule(new TimerTask() {

                    @Override
                    public void run() {

                        reminderTask.notifyUser();
                    }

                }, delay);
            }

        } catch (Exception e) {

            System.out.println("Reminder Scheduling Failed.");
        }
    }
}