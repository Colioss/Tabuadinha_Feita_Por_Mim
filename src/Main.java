import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n1, n2 = 0, n3;

        System.out.println("Tabuadinha");
        System.out.println("Digite um valor p mostrar a tabuada: ");
        n1 = sc.nextInt();
        while (n2 != 10){
            n2++;
            n3 = (n1 * n2);
            System.out.println(n1+" x "+n2+"= "+n3);
        }



    }
}