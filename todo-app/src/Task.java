/**
 * A single to-do item. Plain data class (the "model").
 */
public class Task {
    private final String title;
    private boolean done;

    public Task(String title, boolean done) {
        this.title = title;
        this.done = done;
    }

    public String getTitle() { return title; }
    public boolean isDone()  { return done; }
    public void markDone()   { this.done = true; }
    public void setTitle(String title) {this.title = title);

    @Override
    public String toString() {
        return (done ? "[x] " : "[ ] ") + title;
    }
}
