import Abistracao.FormaG;
import Abistracao.Quadrado;
import Implementacao.Desenhar;
import Implementacao.Desenhar2d;
import Implementacao.Desenhar3d;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("informe o valor do lado");
        int lado = sc.nextInt();
        Desenhar desenho3d = new Desenhar3d();
        Desenhar desenhar3d2 = new Desenhar2d();


        Quadrado quadrado = new Quadrado(lado, desenho3d);
        quadrado.desenharForma();

    }
}