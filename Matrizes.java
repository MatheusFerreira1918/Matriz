import java.util.Scanner;

public class Matrizes{
    public static void main(String[]args){
        Scanner scanner = new Scanner (System.in);

        System.out.println("Digite o tamanho da matriz: ");
        int M = scanner.nextInt();

        int [][] a = new int [M][M];
        int [][] b = new int [M][M];

        System.out.println("\n infrome os elementos da matriz a: ");
        lerMatriz(scanner, a);
        System.out.println("\n infrome os elementos da matriz b: ");
        lerMatriz(scanner, b);

        if(!eQuadrada(a) || !eQuadrada(b)){
            System.out.println("As matrizes devem ser quadradas.");
            return;
        }

        System.out.println("\n Matriz a: ");
        imprimirMatriz(a);
        System.out.println("\n Matriz b: ");
        imprimirMatriz(b);

        int [][] c = multiMatriz(a,b);
        System.out.println("\n resultado (a x b): ");
        imprimirMatriz(c);

        scanner.close();
    }
    public static void lerMatriz(Scanner scanner, int [][] matriz){
        int M = matriz.length;
        for(int i = 0; i < M; i++){
            System.out.println("Linha"+(i + 1)+":");
            for(int j = 0; j < M; j++){
                matriz[i][j] = scanner.nextInt();
            }
        }
    }
    public static boolean eQuadrada(int [][]matriz){
        int Linhas = matriz.length;
        for(int [] Linha:matriz){
            if (Linha.length != Linhas){
                return false;
            }
        }
        return true;
    }
    public static int soma(int a, int b){
        return a + b;
    }
    public static int multi (int a, int b){
        return a * b;
    }
    public static int [][] multiMatriz (int [][] a, int [][] b){
        int M = a.length;
        int [][] c = new int [M][M];

        System.out.println("Execusão da conta;");
        for(int i = 0; i < M; i++){
            for(int j = 0; j < M; j++){
                int total = 0;
                System.out.println("c[" + i + "][" + j + "] = ");
                for(int k = 0; k < M; k ++){
                    int n = multi(a[i][k], b[k][j]);
                    total = soma(total, M);
                    System.out.println(a[i][k]+ "*" + b[k][j] + "=" +  M);
                    if (k < M - 1) System.out.print("+");
                }
                System.out.println("="+ total);
                c[i][j] = total;
            }
        }
        return c;
    }
    public static void imprimirMatriz(int [][] matriz){
        for (int[] Linha : matriz){
            for (int valor : Linha){
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }
}