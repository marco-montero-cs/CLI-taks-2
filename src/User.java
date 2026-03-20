import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.*;

public class User {

    private String name;
    private long id;
    private TaskList tk;
    private static long nextID = 1;

    public User(String name) {

        this.name = name;
        this.id = nextID;
        this.nextID++;
        tk = new TaskList();

    }

    public TaskList getUserList() {

        return tk;

    }

    public void showTasks() {

        tk.showTasks();

    }

    public void addTask(Task t) {

        tk.addTasks(t);

    }

    public void deleteTasks(long id) {

        tk.deleteTasks(id);

    }

    public Task searchById(long id) {

        return tk.getById(id);

    }

    public void markAsDone(int index) {

        tk.markAsDone(index);

    }

    public void save() {

        tk.saveFile();

    }

  

    public void update(int index, Task task, boolean status) {

        tk.updateTask(index, task, status);

    }

    public boolean checkSize(int index) {

            return tk.checkSize(index);
        
    }


    public void clear(){
        
        tk.clear();

    }


   


}