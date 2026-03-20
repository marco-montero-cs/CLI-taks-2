import java.util.*;
import java.io.*;

    public class Main{
        public static void main(String[] args){


            
            Programm p = new Programm();
            TaskList tkList = new TaskList();
            User u = new User("Marco");
            u.getUserList().loadFile();
            
            p.runLoop(u);
            



















        }
    }