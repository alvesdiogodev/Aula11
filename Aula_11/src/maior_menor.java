import java.util.Scanner;import static java.lang.IO.*;
void main() {
    int soma =0;
    int maior = 0, menor = 0, pares = 0,impares= 0;
    float media = 0;


    //5 2 7 10 8 50 500 4 67 0
    for (int i = 1; i <= 10; i++) {
        int num = Integer.parseInt(readln("Digite um número de 1 a 10: "));
        soma += num; //653
        if (num % 2 == 0) {
            pares += 1;
        } else {
            impares += 1;
        }

        if (i == 1) {
            maior = num;
            menor = num;
        }


        if (num > menor) {
            menor = num;
        }
    }
     media = (float) soma / 10;
    IO.println("Maior= ");
    IO.println("Menor= ");
    IO.println("Média= ");
    IO.println("Soma= ");
    IO.println("Pare(S)= ");
    IO.println("Ímpare(S)= ");
}
