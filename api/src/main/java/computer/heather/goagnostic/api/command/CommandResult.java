package computer.heather.goagnostic.api.command;

/**
 * The result of running a server command, containing its output and reported success.
 */
public class CommandResult {
    
    private final String message;
    private final Boolean success;

    
    /**
     * @param message the captured command output, never null.
     * @param success whether Minecraft reported success, never null.
     */
    public CommandResult(String message, Boolean success) {
        this.message = message;
        this.success = success;
    }


    /**
     * @return the captured command output, or an empty string if there was none. Never null.
     */
    public String getMessage() {
        return message;
    }


    /**
     * @return whether Minecraft reported success. Never null; this doesn't guarantee the desired effect was achieved.
     */
    public Boolean getSuccess() {
        return success;
    }

}
