package Exercicio2;

import Exercicio1.Sexo;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        CentralDeInformacoes central = new CentralDeInformacoes();

        Passageiro p1 = new Passageiro("João Silva", Sexo.MASCULINO, new Date(90, 5, 20), "joao@email.com");
        Passageiro p2 = new Passageiro("Maria Souza", Sexo.FEMININO, new Date(110, 3, 15), "maria@email.com");
        Passageiro p3 = new Passageiro("Carlos Oliveira", Sexo.MASCULINO, new Date(85, 1, 10), "joao@email.com");

        System.out.println(central.adicionarPassageiro(p1));
        System.out.println(central.adicionarPassageiro(p2));
        System.out.println(central.adicionarPassageiro(p3));

        Passageiro encontrado = central.recuperarPassageiroPeloEmail("joao@email.com");
        if (encontrado != null) {
            System.out.println(encontrado);
        } else {
            System.out.println("Passageiro não encontrado.");
        }
    }
}

