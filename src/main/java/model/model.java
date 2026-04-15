package model;

//this is just a placeholder we don't really use any of these method if you need pojo's make sure to copy it from UOB
public class model {
    private int id;

    public int id() { return id; }
    public void id(int id) { this.id = id; }

    @Override
    public String toString() {
        return "{id=" + id + "'}";
    }
}
