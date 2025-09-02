package Exercicio1;

import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Passageiro p1 = new Passageiro("Luiz Felipe", Sexo.MASCULINO, new Date(100, 5, 15), "luiz@email.com");
        Passageiro p2 = new Passageiro("Maria Clara", Sexo.FEMININO, new Date(102, 3, 20), "maria@email.com");

        
        System.out.println("Passageiro 1: " + p1 + " | Email: " + p1.getEmail());
        System.out.println("Passageiro 2: " + p2 + " | Email: " + p2.getEmail());
    }
}

