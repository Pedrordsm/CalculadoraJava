package br.ifes.projetosistemas.calculadora.dto;

import br.ifes.projetosistemas.calculadora.model.operation.IOperation;

public class RequestDTO {

    public int getOpcao() {
        return opcao;
    }

    public void setOpcao(int opcao) {
        this.opcao = opcao;
    }

    public int getValor1() {
        return valor1;
    }

    public void setValor1(int valor1) {
        this.valor1 = valor1;
    }

    public int getValor2() {
        return valor2;
    }

    public void setValor2(int valor2) {
        this.valor2 = valor2;
    }

    private int opcao;
    private int valor1;
    private int valor2;
    private Class<? extends IOperation> op;
    public RequestDTO(int opcao, int valor1, int valor2, Class<? extends IOperation> op) {
        this.opcao = opcao;
        this.valor1 = valor1;
        this.valor2 = valor2;
        this.op = op;
    }

    public Class<? extends IOperation> getOperationClass() {
        return op;
    }
}
