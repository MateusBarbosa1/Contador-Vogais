import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String palavra = scan.nextLine();

        char[] vogais = {'a','e','i','o','u'};
        int qtd = 0;

        for(int i = 0;i < palavra.length();i++) {
            for(int l = 0;l < vogais.length;l++) {
                if(palavra.charAt(i) == vogais[l]) qtd++;
            }
        }

        System.out.println(qtd);
    }
}