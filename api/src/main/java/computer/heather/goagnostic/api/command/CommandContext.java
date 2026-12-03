package computer.heather.goagnostic.api.command;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import computer.heather.goagnostic.api.annotations.Command.Argument;
import computer.heather.goagnostic.api.util.StringReader;
import computer.heather.goagnostic.api.util.StringReader.ParseException;

/*
A context class needed for commands.
This is the sole thing passed into the execute method of a command. Args can be obtained from it.
*/
/**
 * The source and parsed arguments of a command. Normally supplied to an annotated command method.
 */
public class CommandContext {
    
    /**
     * The source executing the command or being checked for permission.
     */
    public final CommandSource source;
    private final Map<String, Object> args;
    private final Consumer<String> messager;

    /**
     * Construct a context manually.
     * @param source the command source.
     * @param args the arguments by name, or null for a requirement check.
     * @param messager the callback used by {@link #sendMessage(String)}.
     */
    public CommandContext(CommandSource source, Map<String, Object> args, Consumer<String> messager) {
        this.source = source;
        this.args = args;
        this.messager = messager;
    }

    
    /**
     * Send a message using this context's message callback.
     * Contexts supplied by Go!Agnostic route this to the original command source, including
     * non-player sources represented by the server in {@link #source}.
     * @param message the message to send.
     */
    public void sendMessage(String message) {
        messager.accept(message);
    }

	/**
	 * Retrieve a declared argument using its expected Java type.
	 * Arguments aren't available in requirement checks. An unknown argument name is an error.
	 * @param <T> the expected Java type.
	 * @param arg the declared argument name.
	 * @return the parsed argument.
	 * @throws ClassCastException if the returned value is used as an incompatible type.
	 */
    @SuppressWarnings("unchecked")
	public <T> T getArgument(String arg) {
        T out = (T) args.get(arg);
        if (out != null) {
            return out;
        }
        throw new IllegalArgumentException("No such argument: " + arg);
    }

    /*
    Parses arguments and returns a commandcontext containing them.
    Requires the actual argument string, and a list of expected arguments.
     */
    /**
     * Parse a string into a command context using Go!Agnostic's own argument parser.
     * @param source the command source.
     * @param args the argument string, excluding the command name.
     * @param arguments the expected arguments in order.
     * @param messager the callback used by {@link #sendMessage(String)}.
     * @return the context containing the parsed arguments.
     * @throws ParseException For when the arguments cannot be parsed as specified.
     */
    public static CommandContext create(CommandSource source, String args, Argument[] arguments, Consumer<String> messager) throws ParseException {
        StringReader reader = new StringReader(args);
        ArrayList<Object> parsedArgs = new ArrayList<>();

        for (Argument argument : arguments) {
            reader.skipWhitespace();
            if (!reader.canRead()) break;
            parsedArgs.add(argument.type().parse(reader));
        }

        if (parsedArgs.size() != arguments.length) {
            throw new ParseException("Parsed arguments did not match expected argument length.", "Expected count:", String.valueOf(arguments.length), 
                "Parsed count:", String.valueOf(parsedArgs.size()), 
                "Input string:", args);
        }

        if (reader.canRead()) {
            throw new ParseException("Parsed arguments did not consume all input.", "Input string:", args, "Leftover input:", reader.readAll());
        }

        HashMap<String, Object> finalArgs = new HashMap<>();
        for (int i=0;i<arguments.length;i++) {
            finalArgs.put(arguments[i].name(), parsedArgs.get(i));
        }

        return new CommandContext(source, finalArgs, messager);
    }


}
