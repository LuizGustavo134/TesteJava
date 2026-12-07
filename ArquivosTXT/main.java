package ArquivosTXT;
import ArquivosTXT.controller.*;

import java.util.Scanner;

public class main {
    public static void main(String[] args){
    leituras let = new leituras();
    Scanner scan = new Scanner(System.in);
    int num = 1;
        do {
        System.out.println("escolha 1 opção");
        System.out.println("(1) ler nomes (2) ler nomes com buferred");
        int opt =  scan.nextInt();
        scan.nextLine();
        if (opt == 1){
        let.leitura1();
        } else if (opt == 2) {
          let.leitura2();
        } else if (opt != 1) {
            System.out.println("inválido");
            num = -1;
        }
    }while (num == 1);
    }
}
