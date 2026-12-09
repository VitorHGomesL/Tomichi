package io.github.vitorhgomesl.tomichi;

import io.github.vitorhgomesl.tomichi.infrastructure.repository.UserDAO;
import io.github.vitorhgomesl.tomichi.domain.interfaces.InterfaceCLI;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class Main {
    public static void main(String args[]){

        UserDAO userDAO = new UserDAO();
        Scanner scanner = new Scanner(System.in);

        InterfaceCLI interfaceCLI = new InterfaceCLI(userDAO, scanner);


        interfaceCLI.run();
    }
}
