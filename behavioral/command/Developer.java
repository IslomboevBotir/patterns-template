package behavioral.command;

public class Developer {
    Command insert;
    Command update;
    Command delete;
    Command select;
    Command trigger;

    public Developer(Command insert, Command update, Command delete, Command select, Command trigger) {
        this.insert = insert;
        this.update = update;
        this.delete = delete;
        this.select = select;
        this.trigger = trigger;
    }

    public void insertRecord() {
        insert.execute();
    }

    public void deleteRecord() {
        delete.execute();
    }

    public void updateRecord() {
        update.execute();
    }

    public void selectRecord() {
        select.execute();
    }

    public void triggerRecord() {
        trigger.execute();
    }
}
