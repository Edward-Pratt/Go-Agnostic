package computer.heather.goagnostic.api.annotations;

import java.lang.annotation.Target;

import computer.heather.goagnostic.api.command.args.ArgumentType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;



/*
Oh boy, this is gonna be complex.
Especially on later versions...

MAYBE NOT Commands MUST extend GoAgnosticCommand, just like @Mod.
Todo - figure out what I need to give to the register method?

*/
/**
 * Declare a command. Annotate nested classes with {@link Command} to declare subcommands.
 */
@Target(ElementType.TYPE)
public @interface Command {

    /**
     * @return the command or subcommand name, consisting only of lowercase letters a-z.
     */
    String name();


    /**
     * Mark the method which executes this command. Use at most one per command or subcommand.
     * The method must be public and static, return void and accept a single
     * {@link computer.heather.goagnostic.api.command.CommandContext}.
     */
    @Target(ElementType.METHOD)
    public static @interface Executes {

    }

    /**
     * Mark the optional permission check for this command. Use at most one per command or subcommand.
     * The method must be public and static, return a boolean and accept a single
     * {@link computer.heather.goagnostic.api.command.CommandContext}. Return true to allow access.
     * Arguments aren't available at this point. Requirements also apply to subcommands.
     * Without a requirement, the command is available to everyone, subject to its parent's requirements.
     */
    @Target(ElementType.METHOD)
    public static @interface Require {

    }

    //Runtime retention lets our runtime parsers handle it!
    /**
     * Declare an argument on an {@link Executes} method. Arguments are required and are read in declaration order.
     * {@link ArgumentType#GREEDY_STRING} must be last if used.
     */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @Repeatable(value = Arguments.class)
    public static @interface Argument {
        //Must be unique, and I think this is how we're doing it? Unsure..
        /**
         * @return the argument name, unique within this command or subcommand.
         */
        String name();
        /**
         * @return the type of argument to parse.
         */
        ArgumentType type();

        //Unused for most stuff but still just... here, for the sake of where the fuck else should it go

        //int min() default Integer.MIN_VALUE;
        //int max() default Integer.MAX_VALUE;
    }

    /**
     * Container for repeated {@link Argument} annotations.
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Arguments {
        /**
         * @return the arguments in declaration order.
         */
        Argument[] value();
    }

}   
