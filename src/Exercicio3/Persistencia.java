package Exercicio3;

import Exercicio2.CentralDeInformacoes;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.StaxDriver;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;

public class Persistencia {

    public void salvarCentral(CentralDeInformacoes central, String nomeArquivo) {
        try {
            XStream xstream = new XStream(new StaxDriver());
            FileWriter writer = new FileWriter(nomeArquivo);
            xstream.toXML(central, writer);
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public CentralDeInformacoes recuperarCentral(String nomeArquivo) {
        try {
            File arquivo = new File(nomeArquivo);
            if (!arquivo.exists()) {
                return new CentralDeInformacoes();
            }
            XStream xstream = new XStream(new StaxDriver());
            FileReader reader = new FileReader(arquivo);
            CentralDeInformacoes central = (CentralDeInformacoes) xstream.fromXML(reader);
            reader.close();
            return central;
        } catch (Exception e) {
            e.printStackTrace();
            return new CentralDeInformacoes();
        }
    }
}

