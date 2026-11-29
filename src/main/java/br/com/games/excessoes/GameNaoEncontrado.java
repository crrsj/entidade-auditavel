package br.com.games.excessoes;

public class GameNaoEncontrado extends RuntimeException{
    public GameNaoEncontrado(String mensagem) {
        super(mensagem);
    }
}
