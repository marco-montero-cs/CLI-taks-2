import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.text.FieldPosition;
import java.util.*;

public class TaskList {

    private List<Task> tasks;
    private static final String FILE_NAME = "tasks.txt";
    Scanner o;

    public TaskList() {

        tasks = new ArrayList<>();
        o = new Scanner(System.in);
    }

    public void addTasks(Task tk) {

        tasks.add(tk);

    }

    public List<Task> getAllTasks() {

        return tasks;

    }

    public void markAsDone(int index) {

        index -= 1;

        if (index < 0 || index >= tasks.size()) {
            System.out.println("Out of boundaries, try again please");
            return;

        }

        tasks.get(index).markAsDoneStatus();

    }

    public Task getById(long Id) {

        Task tempTask = null;
        for (Task task : tasks) {
            if (task.getId() == Id) {
                tempTask = task;

            }
        }
        return tempTask;

    }

    // DELETE TASKS
    public void deleteTasks(long id) {

        if (tasks.isEmpty()) {
            System.out.println("Nothing to do here, try again please");
            return;
        }

        int index = (int) id;
        System.out.println("Erasing:" + tasks.get(index - 1).getName());
        tasks.remove(index - 1);

    }

    // UPDATE TASKS
    public void updateTask(int index, Task tk, boolean status) {

        Task tempTask = tasks.get(index - 1);

        tempTask.setName(tk.getName());
        tempTask.setStatus(status);

        return;

    }

    // SHOW TASKS
    public void showTasks() {

        if (tasks.isEmpty()) {
            System.out.println("Nothing to see here, try adding something please🙏");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {

            if (tasks.get(i).getStatus()) {

                System.out.println((i + 1) + "[x]" + " " + tasks.get(i).getName());

            } else {
                System.out.println((i + 1) + "[ ]" + "  " + tasks.get(i).getName());
            }

        }
    }

    public void clear() {

        if (tasks.isEmpty()) {
            System.out.println("Nothing to do here, try adding something please🙏");
            return;
        }

        System.out.println("Are you sure?");
        char c = ' ';
        try {
            c = o.next().trim().charAt(0);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Empty input!");
        } catch (NoSuchElementException e) {
            System.out.println("Error while reading the input");
        } catch (IllegalStateException e) {
            System.out.println("Error with the Scanner");
        }

        if (c == 'y' || c == 'Y') {
            tasks.clear();

        } else if (c == 'n' || c == 'N') {

            System.out.println("Clear canceled");

        }

    }

    // DELETE TASK
    public void saveFile() {

        try {

            PrintWriter pw = new PrintWriter("tasks.txt");

            for (Task task : tasks) {

                int score = 0;

                if (task.getStatus()) {

                    score = 1;

                } else {

                    score = 0;

                }

                pw.println(score + "|" + task.getName());

            }

            pw.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            return;
        }

    }

    public void loadFile() {

        File f = new File(FILE_NAME);

        if (!f.exists()) {
            System.out.println("The file doesn't exists");
            return;
        }

        try {

            Scanner file = new Scanner(f);

            while (file.hasNextLine()) {

                String line = file.nextLine();
                if (line.isBlank() || line.isEmpty())
                    continue;
                String[] parts = line.split("\\|");
                Task t = new Task(parts[1]);

                if (parts[0].equals("1")) {
                    t.markAsDoneStatus();
                }

                tasks.add(t);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File" + FILE_NAME + " not found");
            return;

        }

    }

    public int taskSize() {

        return tasks.size();

    }


    public boolean checkSize(int index){

        if(index>tasks.size())  
            return true;


        return false;

    }


}
