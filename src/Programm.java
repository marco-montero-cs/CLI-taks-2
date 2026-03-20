import java.util.*;

public class Programm {

    private Scanner o;

    public Programm() {

        o = new Scanner(System.in);

    }

    public void runLoop(User u) {

        boolean running = false;

        while (!running) {

            System.out.println("Type \"help\" for help ");
            System.out.print(">");

            String command = o.nextLine();
            String[] parts = command.trim().split("\\s+");
            String to_do = parts[0].toLowerCase();

            switch (to_do) {
                case "add":
                    add(u, command, parts);
                    u.save();
                    break;

                case "delete":
                    deleteTasks(parts, u);
                    u.save();
                    break;

                case "update":
                    update(parts, u);
                    u.save();
                    break;

                case "done":
                    markAsDone(parts, u);
                    u.save();
                    break;

                case "ls":
                    showTasks(u);
                    break;

                case "clear":
                    clean(u);
                    break;

                case "clean":
                    clearScreen();
                    break;

                case "help":
                    help();
                    break;

                case "exit":
                    System.out.println("Bye!!👋🏻");
                    u.save();
                    running = true;
                    break;

                default:
                    System.out.println("Invalid command, try again please");
                    break;

            }
        }
    }

    // ADD TASKS
    public void add(User u, String answer, String[] parts) {

        if (parts.length < 2) {
            System.out.println("Invalid, try again please");
            return;
        }

        String add = answer.substring(4);
        u.addTask(new Task(add));

    }

    // DELETE TASKS
    public void deleteTasks(String[] parts, User u) {

        if (parts.length < 2) {
            System.out.println("Invalid, try again please");
            return;
        }
        int id = 0;
        try {

            id = Integer.parseInt(parts[1]);

        } catch (NumberFormatException e) {
            System.out.println("Enter a valid id please");
            return;
        }

        u.deleteTasks(id);

    }

    // UPDATE TASKS
    public void update(String[] parts, User u) {

        boolean status = false;
        if (parts.length < 2) {
            System.out.println("Invalid, try again please");
            return;
        }
        int index = 0;
        try {

            index = Integer.parseInt(parts[1]);

        } catch (NumberFormatException e) {
            System.out.println("Enter a valid ID please");
            o.nextLine();
            return;
        }

        if (index < 1) {
            System.out.println("Invalid index, try again please");
            return;
        }

        // CHECK INPUT SIZE
        if (checkSize(index, u)) {
            System.out.println("Invalid index, try again please.");
            return;

        }

        System.out.println("Enter the new Task name");
        System.out.print(">");
        String tName = o.nextLine();

        System.out.println("Enter the Task status (1 done, 0 not done)");
        int x = 0;
        System.out.print(">");
        try {
            x = o.nextInt();
            o.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid try again please");
            o.nextLine();
            return;
        }

        if (x == 1) {
            status = true;
        } else {
            status = false;
        }

        Task tempTask = new Task(tName);

        u.update(index, tempTask, status);

    }

    // SHOW TASKS
    public void showTasks(User u) {

        u.showTasks();

    }

    // CLEAR
    public void clearScreen() {

        for (int i = 0; i < 100; i++) {
            System.out.println();
        }

    }

    // MARK AS DONE
    public void markAsDone(String[] parts, User u) {

        if (parts.length < 2) {
            System.out.println("Invalid, try again please.");
            return;
        }

        int index = 0;
        try {

            index = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid index please");
            return;

        }
        u.markAsDone(index);

    }

    // HELP
    public void help() {

        String[] help = { "add", "delete", "update", "done", "ls", "clear" };

        for (int i = 0; i < help.length; i++) {

            System.out.print(help[i] + "\t");

        }
        System.out.println();
    }

    public void clean(User u) {

        u.clear();

    }

    public boolean checkSize(int index, User u) {

        return u.checkSize(index);

    }

}