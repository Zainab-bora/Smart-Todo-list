package RefactoredCode;

public class ReminderTask extends Task {

    private boolean hasReminder;

    public ReminderTask(String title, String date, String time, boolean hasReminder) {

        super(title, date, time);
        this.hasReminder = hasReminder;
    }

    public boolean hasReminder() {
        return hasReminder;
    }

    public void setReminder(boolean hasReminder) {
        this.hasReminder = hasReminder;
    }

    @Override
    public String display() {

        return getTitle() + " | " +
               getDate() + " | " +
               getTime() + " | Reminder ON";
    }

    public void notifyUser() {

        System.out.println("\n================================");
        System.out.println(" REMINDER ALERT ");
        System.out.println("Task: " + getTitle());
        System.out.println("Due NOW!");
        System.out.println("================================");
    }
}