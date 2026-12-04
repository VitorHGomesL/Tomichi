package io.github.vitorhgomesl.tomichi.service;

import io.github.vitorhgomesl.tomichi.exception.UserNotFoundException;
import io.github.vitorhgomesl.tomichi.interfaces.basicInterface;
import io.github.vitorhgomesl.tomichi.model.UserPerformerModel;
import io.github.vitorhgomesl.tomichi.repository.UserDAO;

import java.util.Scanner;
import java.util.UUID;
import java.util.stream.Collectors;

/*
*   ########### INTERFACE PROVISÓRIA PARA TESTES MANUAIS ###########
*/

public class InterfaceCLI implements basicInterface {
    private final UserDAO userDAO;
    private final Scanner scanner;

    public InterfaceCLI(UserDAO userDAO, Scanner scanner) {
        this.userDAO = userDAO;
        this.scanner = scanner;
    }

    public void run() {
        int option;

        do {
            option = exibirMenu();

            switch (option) {
                case 1 -> createNewUser();
                case 2 -> checkUser();
                case 3 -> updateUser();
                case 4 -> deleteUser();
                case 5 -> showAll();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (option != 0);
    }

    private int exibirMenu() {
        System.out.println("""
                
                ===== TOMICHI =====
                1. Cadastrar usuário
                2. Consultar usuário
                3. Atualizar usuário
                4. Excluir usuário
                5. Exibir todos os usuários
                0. Sair
                """);

        System.out.print("Escolha uma opção: ");
        String entrada = scanner.nextLine();

        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException exception) {
            return -1;
        }
    }

    private void createNewUser() {
        UserPerformerModel user = askData(UUID.randomUUID());
        userDAO.save(user);

        System.out.println("Usuário cadastrado.");
    }

    private void checkUser() {
        String username = solicitarUsername();

        try {
            UserPerformerModel user = userDAO.findByUserName(username);
            exibirUsuario(user);
        } catch (UserNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private void updateUser() {
        String usernameAtual = solicitarUsername();

        try {
            UserPerformerModel usuarioAtual =
                    userDAO.findByUserName(usernameAtual);

            UserPerformerModel novosDados =
                    askData(usuarioAtual.getId());

            UserPerformerModel usuarioAtualizado =
                    userDAO.update(usernameAtual, novosDados);

            System.out.println("Usuário atualizado.");
            exibirUsuario(usuarioAtualizado);
        } catch (UserNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private void deleteUser() {
        String username = solicitarUsername();

        try {
            userDAO.delete(username);
            System.out.println("Usuário excluído.");
        } catch (UserNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private UserPerformerModel askData(UUID id) {
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        return new UserPerformerModel(id, username, email);
    }

    private String solicitarUsername() {
        System.out.print("Username: ");
        return scanner.nextLine();
    }

    private void exibirUsuario(UserPerformerModel user) {
        System.out.println("ID: " + user.getId());
        System.out.println("Username: " + user.getUsername());
        System.out.println("E-mail: " + user.getEmail());
        System.out.println("Ativo: " + user.isActive());
    }


    private void showAll(){
            System.out.println(
                    userDAO.showAll().stream()
                    .map(UserPerformerModel::toString)
                    .collect(Collectors.joining("\n"))
            );
            }
}