package Exercicio4;

import Exercicio1.Sexo;
import Exercicio2.CentralDeInformacoes;
import Exercicio2.Passageiro;
import Exercicio3.Persistencia;

import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class Main {
    public static void main(String[] args) {
        Persistencia persistencia = new Persistencia();
        String nomeArquivo = "central.xml";
        CentralDeInformacoes central = persistencia.recuperarCentral(nomeArquivo);

        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        String opcao = "";
        while (!opcao.equalsIgnoreCase("S")) {
            System.out.println("1 - Novo passageiro");
            System.out.println("2 - Listar todos os passageiros");
            System.out.println("3 - Exibir informações de um passageiro específico");
            System.out.println("S - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Sexo (M/F): ");
                    String sexoInput = scanner.nextLine().toUpperCase();
                    Sexo sexo = sexoInput.equals("M") ? Sexo.MASCULINO : Sexo.FEMININO;

                    System.out.print("Data de nascimento (dd/MM/yyyy): ");
                    String dataStr = scanner.nextLine();
                    Date dataNascimento = null;
                    try {
                        dataNascimento = sdf.parse(dataStr);
                    } catch (ParseException e) {
                        System.out.println("Data inválida!");
                        break;
                    }

                    System.out.print("E-mail: ");
                    String email = scanner.nextLine();

                    Exercicio2.Passageiro passageiro = new Exercicio2.Passageiro(nome, sexo, dataNascimento, email);
                    boolean adicionado = central.adicionarPassageiro(passageiro);

                    if (adicionado) {
                        System.out.println("Passageiro adicionado com sucesso!");
                        persistencia.salvarCentral(central, nomeArquivo);
                    } else {
                        System.out.println("Não foi possível adicionar o passageiro (idade < 18 ou e-mail duplicado).");
                    }
                    break;

                case "2":
                    for (Exercicio2.Passageiro p : central.getTodosOsPassageiros()) {
                        System.out.println(p + " | " + p.getEmail());
                    }
                    break;

                case "3":
                    System.out.print("Digite o e-mail do passageiro: ");
                    String emailBusca = scanner.nextLine();
                    Passageiro encontrado = central.recuperarPassageiroPeloEmail(emailBusca);
                    if (encontrado != null) {
                        System.out.println("Nome: " + encontrado.getNome());
                        System.out.println("Sexo: " + encontrado.getSexo());
                        System.out.println("Data de Nascimento: " + sdf.format(encontrado.getDataNascimento()));
                        System.out.println("E-mail: " + encontrado.getEmail());
                    } else {
                        System.out.println("Passageiro não encontrado.");
                    }
                    break;

                case "S":
                case "s":
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        scanner.close();
    }
}

