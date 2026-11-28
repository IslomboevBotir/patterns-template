package behavioral.command;

public class TriggerCommand implements Command {
    Database database;

    public TriggerCommand(Database database) {
        this.database = database;
    }

    @Override
    public void execute() {
        database.trigger();
    }
}
