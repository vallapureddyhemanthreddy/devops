package com.taskmanager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("============================");
        System.out.println("   TASK MANAGER APPLICATION ");
        System.out.println("============================");

        do {
            System.out.println("\n1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Update Task Status");
            System.out.println("4. Update Task Priority");
            System.out.println("5. Delete Task");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter description: ");
                    String desc = sc.nextLine();
                    System.out.print("Enter priority (LOW / MEDIUM / HIGH): ");
                    String priority = sc.nextLine();
                    manager.addTask(title, desc, priority);
                    break;

                case 2:
                    manager.viewAllTasks();
                    break;

                case 3:
                    System.out.print("Enter task ID: ");
                    int sid = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter new status (TODO / IN_PROGRESS / DONE): ");
                    String status = sc.nextLine();
                    manager.updateStatus(sid, status);
                    break;

                case 4:
                    System.out.print("Enter task ID: ");
                    int pid = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter new priority (LOW / MEDIUM / HIGH): ");
                    String newPriority = sc.nextLine();
                    manager.updatePriority(pid, newPriority);
                    break;

                case 5:
                    System.out.print("Enter task ID to delete: ");
                    int did = sc.nextInt();
                    manager.deleteTask(did);
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
