import java.util.Scanner;

public class main {

    private static int obterValor(char simbolo) {
        switch (simbolo) {
            case 'I' 'i': return 1;
            case 'V' 'v': return 5;
            case 'X' 'x': return 10;
            case 'L' 'l': return 50;
            case 'C' 'c': return 100;
            case 'D' 'd': return 500;
            case 'M' 'm': return 1000;
            default: return 0;
        }
    }

    public static int AlgarismoRomanoParaInteiro(String s) {
        int total = 0;
        
        for (int i = 0; i < s.length(); i++) {
            int valorAtual = obterValor(s.charAt(i));
            
            if (i + 1 < s.length()) {
                int valorProximo = obterValor(s.charAt(i + 1));
                
                if (valorAtual >= valorProximo) {
                    total += valorAtual;
                } else {
                    total += valorProximo - valorAtual;
                    i++;
                }
            } else {
                total += valorAtual;
            }
        }
        
        return total;
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            String algarismos = String.join("", args);
            int valor = AlgarismoRomanoParaInteiro(algarismos);
            System.out.println(valor);
            return;
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o algarismo: ");
        String algarismos = sc.nextLine();

        int valor = AlgarismoRomanoParaInteiro(algarismos);
        System.out.println(valor);
        
        sc.close();
    }
}