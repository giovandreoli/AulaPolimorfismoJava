package br.com.rompi.aula06.prog01.veiculos;

// INTERFACE - Nível máximo de abstração
public interface Veiculo {
    // Constantes (public static final por padrão)
    int VELOCIDADE_MAXIMA_URBANA = 60;
    String COMBUSTIVEL_PADRAO = "Gasolina";

    // Métodos abstratos (public abstract por padrão)
    void acelerar();
    void frear();
    void ligar();
    void desligar();

    // Método padrão (Java 8+) - implementação opcional
    default void buzinar() {
        System.out.println("Beep! Beep!");
    }

    // Método estático
    static void mostrarRegras() {
        System.out.println("Regras de trânsito devem ser respeitadas!");
    }
}