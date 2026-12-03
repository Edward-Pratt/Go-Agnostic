package computer.heather.goagnostictest;

import computer.heather.goagnostic.api.annotations.Command;
import computer.heather.goagnostic.api.annotations.Command.Argument;
import computer.heather.goagnostic.api.annotations.Command.Executes;
import computer.heather.goagnostic.api.command.CommandContext;
import computer.heather.goagnostic.api.command.args.ArgumentType;
import computer.heather.goagnostic.api.util.chat.ChatSymbols.Colour;

@Command(name = "nest") 
public class NestedCommands {
    

    @Command(name="one") 
    public static class one {

        @Command(name="blue")
        public static class blue {

            @Argument(name="text", type = ArgumentType.GREEDY_STRING)
            @Executes
            public static void run(CommandContext ctx) {
                
                String text = ctx.getArgument("text");
                ctx.source.sendMessage(Colour.BLUE + text);
            }

        }

        @Command(name="red")
        public static class red {

            @Argument(name="text", type = ArgumentType.GREEDY_STRING)
            @Executes
            public static void run(CommandContext ctx) {
                
                String text = ctx.getArgument("text");
                ctx.source.sendMessage(Colour.RED + text);
            }

        }

        //Officially, this is unsupported
        //But it appears to work.
        @Executes
        public static void run(CommandContext ctx) {
            ctx.source.sendMessage("hehehehehe");
        }

    }

    @Command(name = "two")
    public static class two {


        @Command(name="blue")
        public static class blue {

            @Argument(name="text", type = ArgumentType.GREEDY_STRING)
            @Executes
            public static void run(CommandContext ctx) {
                
                String text = ctx.getArgument("text");
                ctx.source.sendMessage(Colour.BLUE + text);
            }

        }

        //and this is VERY unsupported.
        @Argument(name = "text", type = ArgumentType.GREEDY_STRING)
        @Executes 
        public static void run(CommandContext ctx) {
            String text = ctx.getArgument("text");
            ctx.source.sendMessage(Colour.BLUE + text);
        }

    }


}
