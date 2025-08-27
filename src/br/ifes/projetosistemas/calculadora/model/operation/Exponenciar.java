package br.ifes.projetosistemas.calculadora.model.operation;

public class Exponenciar implements IOperation {
    public int calc(int base, int expoente) {
        if (expoente < 0) {
            throw new ArithmeticException("Expoente negativo não é suportado para inteiros");
        }
        if (expoente == 0) {
            return 1;
        }
        int resultado = 1;
        for (int i = 0; i < expoente; i++) {
            resultado *= base;
        }
        return resultado;
    }
}
