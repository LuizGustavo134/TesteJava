package ArquivosTXT;
import ArquivosTXT.controller.*;

import java.util.Scanner;

public class main {
    public static void main(String[] args){
    leituras let = new leituras();
    form fo = new form();
    Scanner scan = new Scanner(System.in);
    int num = 1;
        do {
        System.out.println("escolha 1 opção");
        System.out.println("(1) leitura simples (2) leitura com buferred (3) try whith ressources");
        System.out.println("(4) inserir nome txt");
        int opt =  scan.nextInt();
        scan.nextLine();
        if (opt == 1){
        let.leitura1();
        } else if (opt == 2) {
          let.leitura2();
        } else if (opt == 3) {
            let.leitura3();
        } else if (opt == 4) { // insert+leitura
            fo.form1();
        } else if (opt != 1) {
            System.out.println("inválido");
            num = -1;
        }
    }while (num == 1);
    }
}
