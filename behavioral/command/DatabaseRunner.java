package behavioral.command;

public class DatabaseRunner {
    public static void main(String[] args) {
        Database database = new Database();

        Developer developer = new Developer(
                new InsertCommand(database),
                new SelectCommand(database),
                new UpdateCommand(database),
                new DeleteCommand(database),
                new TriggerCommand(database)
        );
        developer.insertRecord();
        developer.deleteRecord();
        developer.updateRecord();
        developer.selectRecord();
        developer.triggerRecord();
    }
}
