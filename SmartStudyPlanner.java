import java.util.*;

abstract class Task {
    protected String title;
    protected int difficulty;
    protected boolean completed;

    public Task(String title, int difficulty) {
        this.title = title;
        this.difficulty = difficulty;
        this.completed = false;
    }

    public abstract int calculatePriority();

    public void markCompleted() {
        completed = true;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void showTask() {
        System.out.println(title + " (Difficulty: " + difficulty + ")");
    }
}

class ExamTask extends Task {
    public ExamTask(String title, int difficulty) {
        // Calling parents class constructor
        super(title, difficulty);
    }

    @Override
    public int calculatePriority() {
        return difficulty * 3;
    }
}

class PracticeTask extends Task {
    public PracticeTask(String title, int difficulty) {
        // Calling parents class constructor
        super(title, difficulty);
    }

    @Override
    public int calculatePriority() {
        return difficulty * 2;
    }
}

class RevisionTask extends Task {
    public RevisionTask(String title, int difficulty) {
        // Calling parents class constructor
        super(title, difficulty);
    }

    @Override
    public int calculatePriority() {
        return difficulty;
    }
}

class Student {
    private String name;
    private int energyLevel; // 1–10
    private int completedTasks;

    public Student(String name, int energyLevel) {
        this.name = name;
        this.energyLevel = energyLevel;
        this.completedTasks = 0;
    }

    public int getEnergyLevel() {
        return energyLevel;
    }

    public void setEnergyLevel(int energyLevel) {
        this.energyLevel = energyLevel;
    }

    public void incrementCompletedTasks() {
        completedTasks++;
    }

    public int getCompletedTasks() {
        return completedTasks;
    }

    public String getName() {
        return name;
    }
}

// MAIN CLASS
public class SmartStudyPlanner {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create student
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your energy level (1-10): ");
        int energy = sc.nextInt();
        sc.nextLine();

        Student student = new Student(name, energy);

        // Create task list (fixed)
        List<Task> tasks = new ArrayList<>();
        tasks.add(new ExamTask("Math Exam Preparation", 8));
        tasks.add(new PracticeTask("Coding Practice", 5));
        tasks.add(new RevisionTask("Physics Revision", 3));
        tasks.add(new ExamTask("Chemistry Exam", 7));
        tasks.add(new PracticeTask("Algorithm Practice", 6));

        System.out.println("\n SMART STUDY RECOMMENDATIONS\n");

        // 1. SORT by priority (Dynamic Priority)
        tasks.sort((a, b) -> Integer.compare(b.calculatePriority(), a.calculatePriority()));

        int index = 1;

        
        for (Task t : tasks) {

            int priority = t.calculatePriority();

            if (student.getEnergyLevel() < 5 && priority > 12) {
                continue;
            }

            System.out.print(index + ". ");
            t.showTask();
            System.out.println("   Priority: " + priority);

            System.out.print("Do you want to complete this task? (yes/no): ");
            String choice = sc.nextLine(); 

            if (choice.equalsIgnoreCase("yes")) {
                t.markCompleted();
                student.incrementCompletedTasks();
                System.out.println("  Task Completed!\n");
            } else {
                System.out.println("  Skipped\n");
            }

            index++;
        }

        // 3. Progress
        System.out.println(" PROGRESS REPORT");
        System.out.println("Completed Tasks: " + student.getCompletedTasks());

        // 4. Feedback
        if (student.getCompletedTasks() >= 3) {
            System.out.println(" Great job! You're very productive!");
        } else if (student.getCompletedTasks() > 0) {
            System.out.println(" Good start, keep going!");
        } else {
            System.out.println(" Try to focus more next time.");
        }

        sc.close();
    }
}