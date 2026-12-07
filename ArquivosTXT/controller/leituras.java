package ArquivosTXT.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class leituras {
    public void leitura1(){
        File file = new File("C:\\GitHub\\TesteJava\\ArquivosTXT\\files\\nomes.txt");
        Scanner scan = null;
        try {
            scan = new Scanner(file);
            while (scan.hasNextLine()) {
                System.out.println(scan.nextLine());
               /* System.out.println("informe um nome: ");
                String novoNome = scan.nextLine();
               */
            }
        } catch (IOException e) {
            System.out.println("Error: "+ e.getMessage());
        }
        finally {
            if (scan != null){
                scan.close();
            }
            System.out.println();
            System.out.println();
        }
    }
    public void leitura2(){
        String path = "C:\\GitHub\\TesteJava\\ArquivosTXT\\files\\nomes.txt";
        FileReader fr = null;
        BufferedReader br = null;

        try {
           fr = new FileReader(path);
           br = new BufferedReader(fr);

           String line = br.readLine();

           while (line != null){
               System.out.println(line);
                line = br.readLine();
           }
        } catch (IOException e) {
            System.out.println("Error: "+ e.getMessage());
        }
        finally {
            try {
                if (br != null){
                    br.close();
                }
                if (fr != null){
                    fr.close();
                }
            } catch (IOException e){
                System.out.println("Error: "+ e.getMessage());
            }
        }
        System.out.println();
        System.out.println();
}}

