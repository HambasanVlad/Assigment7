package view;

/**
 * Abstract class for the Command Pattern used in the TextMenu.
 */
public abstract class Command {
    private final String key;
    private final String description;

    public Command(String key, String description) {
        this.key = key;
        this.description = description;
    }

    /**
     * Executes the command.
     */
    public abstract void execute();

    public String getKey() {
        return key;
    }

    public String getDescription() {
        return description;
    }
}
