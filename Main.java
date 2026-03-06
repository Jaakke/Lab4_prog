import actions.*;
import actions.ActionFactory;
import characters.*;
import environment.*;
import items.*;
import cli.CliConfig;
import com.google.gson.Gson;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Environment env = new Environment(
                new Location(LocationType.POLICE_STATION, "Здание милиции")
        );

        Karaulkin karaulkin = new Karaulkin();
        Svistulkin svistulkin = new Svistulkin();
        Neznaika neznaika = new Neznaika();

        env.addCharacter(karaulkin);
        env.addCharacter(svistulkin);
        env.addCharacter(neznaika);

        env.addItem(new Helmet(1, "Свистулькин"));
        env.addItem(new TVScreen(2));
        env.addItem(new TVScreen(3));

        Gson gson = new Gson();
        CliConfig config;

        try (FileReader reader = new FileReader("lab4.json")) {
            config = gson.fromJson(reader, CliConfig.class);
        } catch (IOException e) {
            throw new RuntimeException("Не удалось загрузить lab4.json", e);
        }

        Map<String, Action> commands =
                ActionFactory.create(config, env, karaulkin);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if ("exit".equals(input)) {
                break;
            }

            Action action = commands.get(input);

            if (action != null) {
                action.execute();
            } else {
                System.out.println("Неизвестная команда");
            }
        }

        scanner.close();
    }
}