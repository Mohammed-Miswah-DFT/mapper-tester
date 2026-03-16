package model;

public class User {
    private int trncode;

    public int trncode() { return trncode; }
    public void trncode(int id) { this.trncode = id; }

    @Override
    public String toString() {
        return "User{id=" + trncode + "'}";
    }
}
