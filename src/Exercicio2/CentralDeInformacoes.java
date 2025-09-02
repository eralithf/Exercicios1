package Exercicio2;

import Exercicio5.Corrida;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class CentralDeInformacoes {
    private ArrayList<Passageiro> todosOsPassageiros;
    private ArrayList<Corrida> todasAsCorridas;

    public CentralDeInformacoes() {
        this.todosOsPassageiros = new ArrayList<>();
        this.todasAsCorridas = new ArrayList<>();
    }

    public boolean adicionarPassageiro(Passageiro passageiro) {
        for (Passageiro p : todosOsPassageiros) {
            if (p.getEmail().equalsIgnoreCase(passageiro.getEmail())) {
                return false;
            }
        }
        if (calcularIdade(passageiro.getDataNascimento()) < 18) {
            return false;
        }
        todosOsPassageiros.add(passageiro);
        return true;
    }

    public ArrayList<Passageiro> getTodosOsPassageiros() {
        return todosOsPassageiros;
    }

    public void setTodosOsPassageiros(ArrayList<Passageiro> todosOsPassageiros) {
        this.todosOsPassageiros = todosOsPassageiros;
    }

    public Passageiro recuperarPassageiroPeloEmail(String email) {
        for (Passageiro p : todosOsPassageiros) {
            if (p.getEmail().equalsIgnoreCase(email)) {
                return p;
            }
        }
        return null;
    }

    private int calcularIdade(Date dataNascimento) {
        Calendar hoje = Calendar.getInstance();
        Calendar nascimento = Calendar.getInstance();
        nascimento.setTime(dataNascimento);
        int idade = hoje.get(Calendar.YEAR) - nascimento.get(Calendar.YEAR);
        if (hoje.get(Calendar.DAY_OF_YEAR) < nascimento.get(Calendar.DAY_OF_YEAR)) {
            idade--;
        }
        return idade;
    }

    public boolean adicionarCorrida(Corrida corrida) {
        for (Corrida c : todasAsCorridas) {
            if (c.getId() == corrida.getId()) {
                return false;
            }
        }
        todasAsCorridas.add(corrida);
        return true;
    }

    public Corrida recuperarCorridaPeloId(long id) {
        for (Corrida c : todasAsCorridas) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public ArrayList<Corrida> recuperarCorridasDeUmPassageiro(String email) {
        Passageiro p = recuperarPassageiroPeloEmail(email);
        if (p == null) {
            return null;
        }
        ArrayList<Corrida> corridasDoPassageiro = new ArrayList<>();
        for (Corrida c : todasAsCorridas) {
            if (c.getPassageiro().getEmail().equalsIgnoreCase(email)) {
                corridasDoPassageiro.add(c);
            }
        }
        return corridasDoPassageiro;
    }

    public ArrayList<Corrida> getTodasAsCorridas() {
        return todasAsCorridas;
    }

    public void setTodasAsCorridas(ArrayList<Corrida> todasAsCorridas) {
        this.todasAsCorridas = todasAsCorridas;
    }
}
