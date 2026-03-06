package actions;

import cli.CliConfig;
import cli.CommandConfig;
import environment.Environment;
import characters.Karaulkin;

import java.util.HashMap;
import java.util.Map;

public class ActionFactory {

    public static Map<String, Action> create(
            CliConfig config,
            Environment env,
            Karaulkin karaulkin
    ) {
        Map<String, Action> result = new HashMap<>();

        for (CommandConfig cmd : config.getCommands()) {
            Action action = switch (cmd.getAction()) {
                case "observe" -> new TVScreenAction(karaulkin);
                case "collapse" -> new FallAction();
                case "FallAction" -> new FallAction();
                case "run" -> new RunAction(karaulkin);
                case "RunAction" -> new RunAction(karaulkin);
                case "call" -> new CallPasserbyAction(env);
                case "CallPasserbyAction" -> new CallPasserbyAction(env);
                case "rescue" -> new RescueAction(env);
                case "RescueAction" -> new RescueAction(env);
                case "search" -> new SearchDebrisAction(env);
                case "SearchDebrisAction" -> new SearchDebrisAction(env);
                case "exit" -> new FinishAction();
                case "FinishAction" -> new FinishAction();
                default -> throw new IllegalArgumentException(
                        "Неизвестное действие: " + cmd.getAction()
                );
            };

            result.put(cmd.getName(), action);
        }

        return result;
    }
}