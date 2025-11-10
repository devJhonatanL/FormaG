package Implementacao;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Desenhar3d implements Desenhar{
    @Override
    public void desenhar(int lado) throws Exception {
        Runtime.getRuntime().exec("mspaint");
        Thread.sleep(2500); // Espera abrir

        Robot bot = new Robot();
        bot.setAutoDelay(20);

        // Pega o tamanho da tela
        Dimension tela = Toolkit.getDefaultToolkit().getScreenSize();
        int largura = tela.width;
        int altura = tela.height;

        // Define tamanho e deslocamento do cubo
        int tamanho = lado;
        int deslocamento = lado/2;

        // Calcula coordenadas para centralizar o cubo na tela
        int x = (largura / 2) - (tamanho / 2);
        int y = (altura / 2) - (tamanho / 2);

        // --- Desenha o quadrado da frente ---
        bot.mouseMove(x, y);
        bot.mousePress(KeyEvent.BUTTON1_DOWN_MASK);
        bot.mouseMove(x + tamanho, y);
        bot.mouseMove(x + tamanho, y + tamanho);
        bot.mouseMove(x, y + tamanho);
        bot.mouseMove(x, y);
        bot.mouseRelease(KeyEvent.BUTTON1_DOWN_MASK);

        Thread.sleep(300);

        // --- Desenha o quadrado de trás (deslocado para parecer 3D) ---
        bot.mouseMove(x + deslocamento, y - deslocamento);
        bot.mousePress(KeyEvent.BUTTON1_DOWN_MASK);
        bot.mouseMove(x + tamanho + deslocamento, y - deslocamento);
        bot.mouseMove(x + tamanho + deslocamento, y + tamanho - deslocamento);
        bot.mouseMove(x + deslocamento, y + tamanho - deslocamento);
        bot.mouseMove(x + deslocamento, y - deslocamento);
        bot.mouseRelease(KeyEvent.BUTTON1_DOWN_MASK);

        Thread.sleep(300);

        // --- Liga os vértices dos dois quadrados ---
        int[][] frente = {
                {x, y},
                {x + tamanho, y},
                {x + tamanho, y + tamanho},
                {x, y + tamanho}
        };
        int[][] tras = {
                {x + deslocamento, y - deslocamento},
                {x + tamanho + deslocamento, y - deslocamento},
                {x + tamanho + deslocamento, y + tamanho - deslocamento},
                {x + deslocamento, y + tamanho - deslocamento}
        };

        for (int i = 0; i < 4; i++) {
            bot.mouseMove(frente[i][0], frente[i][1]);
            bot.mousePress(KeyEvent.BUTTON1_DOWN_MASK);
            bot.mouseMove(tras[i][0], tras[i][1]);
            bot.mouseRelease(KeyEvent.BUTTON1_DOWN_MASK);
            Thread.sleep(200);
        }

        System.out.println("Cubo centralizado desenhado no Paint!");
    }

}
