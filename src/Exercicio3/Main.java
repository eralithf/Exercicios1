package Exercicio3;

import Exercicio1.Sexo;
import Exercicio2.CentralDeInformacoes;
import Exercicio2.Passageiro;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        CentralDeInformacoes central = new CentralDeInformacoes();

        Passageiro p1 = new Passageiro("João Silva", Sexo.MASCULINO, new Date(90, 5, 20), "joao@email.com");
        Passageiro p2 = new Passageiro("Maria Souza", Sexo.FEMININO, new Date(95, 3, 15), "maria@email.com");

        central.adicionarPassageiro(p1);
        central.adicionarPassageiro(p2);

        Persistencia persistencia = new Persistencia();
        String nomeArquivo = "central.xml";

        persistencia.salvarCentral(central, nomeArquivo);

        CentralDeInformacoes centralRecuperada = persistencia.recuperarCentral(nomeArquivo);

        for (Passageiro p : centralRecuperada.getTodosOsPassageiros()) {
            System.out.println(p + " | " + p.getEmail());
        }
    }
}

