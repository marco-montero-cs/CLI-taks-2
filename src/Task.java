public class Task {
    
    private String name;
    private boolean done;
    private long id;
    private static long nextId = 1;

    public Task(String name){

        this.name = name;
        done = false;
        id = nextId;
        nextId++;
    }


    // GETTERS


    public String getName(){

        return this.name;

    }



    public boolean getStatus(){

        return this.done;

    }


    public Long getId(){

        return this.id;

    }

    // SETTERS


    public void setName(String name){

        this.name = name;

    }



    public void setStatus(boolean done){

        this.done = done;

    }

    public void markAsDoneStatus(){

        this.done = true;

    }

}