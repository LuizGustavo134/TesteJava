package ArquivosTXT.controller;

import java.util.Scanner;
public class form {
    public void form1(){ // formulário de registro manual
        Scanner scan = new Scanner(System.in);
        leituras leti = new leituras();
        int pp = 0;
        do {
            System.out.printf("Informe o nome: ");
            String novoNome = scan.nextLine();
            leti.insertTXT(novoNome);
            System.out.println("continuar? Y/N");
            String q = scan.nextLine();
            if ( q.equalsIgnoreCase("n")) {
                pp = 1;
            }
        }while (pp == 0);
    }
}
