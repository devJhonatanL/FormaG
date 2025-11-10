package Implementacao;
import java.awt.*;
import java.awt.event.KeyEvent;


public class Desenhar2d implements Desenhar {
    @Override
    public void desenhar(int lado) throws Exception {
        Runtime.getRuntime().exec("mspaint");
        Thread.sleep(2500); // Espera o Paint abrir completamente

        Robot bot = new Robot();
        bot.setAutoDelay(20);

        // Pega o tamanho da tela do computador
        Dimension tela = Toolkit.getDefaultToolkit().getScreenSize();
        int largura = tela.width;
        int altura = tela.height;

        // Define o tamanho do quadrado
        int tamanho = lado;

        // Calcula as coordenadas para centralizar o quadrado
        int x = (largura / 2) - (tamanho / 2);
        int y = (altura / 2) - (tamanho / 2);

        // --- Desenha o quadrado ---
        bot.mouseMove(x, y);
        bot.mousePress(KeyEvent.BUTTON1_DOWN_MASK);
        bot.mouseMove(x + tamanho, y);
        bot.mouseMove(x + tamanho, y + tamanho);
        bot.mouseMove(x, y + tamanho);
        bot.mouseMove(x, y);
        bot.mouseRelease(KeyEvent.BUTTON1_DOWN_MASK);

        System.out.println("Quadrado 2D centralizado desenhado no Paint!");

    }
}
