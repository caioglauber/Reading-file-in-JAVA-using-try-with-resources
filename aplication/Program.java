package aplication;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Program {

    public static void main(String[] args) {

        String path = "C:\\Users\\caio_\\OneDrive\\Desktop\\"
                + "JAVA\\UDEMY\\ECLIPSE\\Projetos-Udemy\\Lendo Arquivo\\Try_with_Resourses\\src\\aplication\\in.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            
            String line = br.readLine();

            while (line != null) {
                System.out.println(line);
                line = br.readLine();
            }

        } catch (IOException e) {
            System.out.println("Erro :" + e.getMessage());
        }

    }
}
