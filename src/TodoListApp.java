import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Task {

    private String description;
    private boolean completed;

    public Task(String description, boolean completed) {
        this.description = description;
        this.completed = completed;
    }

    public Task(String description) {
        this(description, false);
    }

    public void markCompleted() {
        completed = true;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        if (completed) {
            return "[✔] " + description;
        } else {
            return "[ ] " + description;
        }
    }

    public String toFileString() {
        if (completed) {
            return "1|" + description;
        } else {
            return "0|" + description;
        }
    }


    public static Task fromFileString(String line) {

        String[] parts = line.split("\\|");

        boolean completed = parts[0].equals("1");
        String description = parts[1];

        return new Task(description, completed);
    }
}

public class TodoListApp {

    private static final String FILE_NAME = "tasks.txt";

    private static List<Task> tasks = new ArrayList<>();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        loadTasks();

        int choice;

        do {

            showMenu();

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    completeTask();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    saveTasks();
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");

            }

        } while (choice != 5);
    }

    private static void showMenu() {

        System.out.println("\n===== TODO LIST MENU =====");

        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Complete Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");

        System.out.print("Enter choice: ");
    }

    private static void addTask() {

        System.out.print("Enter task description: ");

        String description = scanner.nextLine();

        tasks.add(new Task(description));

        System.out.println("Task added successfully!");
    }

    private static void viewTasks() {

        if (tasks.isEmpty()) {

            System.out.println("No tasks found.");
            return;
        }

        System.out.println("\nYour Tasks:");

        for (int i = 0; i < tasks.size(); i++) {

            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private static void completeTask() {

        viewTasks();

        if (tasks.isEmpty()) return;

        System.out.print("Enter task number to complete: ");

        int num = scanner.nextInt();

        if (num > 0 && num <= tasks.size()) {

            tasks.get(num - 1).markCompleted();

            System.out.println("Task completed!");
        } else {

            System.out.println("Invalid task number.");
        }
    }

    private static void deleteTask() {

        viewTasks();

        if (tasks.isEmpty()) return;

        System.out.print("Enter task number to delete: ");

        int num = scanner.nextInt();

        if (num > 0 && num <= tasks.size()) {

            tasks.remove(num - 1);

            System.out.println("Task deleted!");
        } else {

            System.out.println("Invalid task number.");
        }
    }

    // Load tasks from file
    private static void loadTasks() {

        File file = new File(FILE_NAME);

        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                tasks.add(Task.fromFileString(line));
            }

        } catch (IOException e) {

            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }

    private static void saveTasks() {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Task task : tasks) {

                bw.write(task.toFileString());
                bw.newLine();
            }

        } catch (IOException e) {

            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }
}