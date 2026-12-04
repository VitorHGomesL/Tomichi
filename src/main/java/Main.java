import io.github.vitorhgomesl.tomichi.model.*;
import io.github.vitorhgomesl.tomichi.repository.UserDAO;
import io.github.vitorhgomesl.tomichi.service.InterfaceCLI;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String args[]){

        UserDAO userDAO = new UserDAO();
        Scanner scanner = new Scanner(System.in);

        InterfaceCLI interfaceCLI = new InterfaceCLI(userDAO, scanner);


        interfaceCLI.run();
    }
}
