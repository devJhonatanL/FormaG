package Abistracao;

import Implementacao.Desenhar;

public abstract class FormaG {
    protected Desenhar desenhar;

    public FormaG( Desenhar desenhar) {
        this.desenhar = desenhar;
    }
    public abstract void desenharForma() throws Exception;
}

