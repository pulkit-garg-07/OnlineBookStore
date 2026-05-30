package Entities;

public class Page {
    private int number;
    private String text;

    public Page(String text, int number) {
        this.text = text;
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public String getText() {
        return text;
    }
}
