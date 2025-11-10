package Abistracao;

import Implementacao.Desenhar;

public class Quadrado extends FormaG {
    private int lado;
    public Quadrado(int lado, Desenhar desenhar) {
        super(desenhar);
        this.lado = lado;
    }

    @Override
    public void desenharForma() throws Exception {
            desenhar.desenhar(lado);

    }
}
