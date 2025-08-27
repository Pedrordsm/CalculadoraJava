package br.ifes.projetosistemas.calculadora.view;

import br.ifes.projetosistemas.calculadora.dto.RequestDTO;
import br.ifes.projetosistemas.calculadora.dto.ResponseDTO;
import br.ifes.projetosistemas.calculadora.model.ICalc;

import java.util.*;

import br.ifes.projetosistemas.calculadora.model.operation.IOperation;
import org.reflections.Reflections;

public class Menu {
    private ArrayList<Class<? extends IOperation>> operationList = new ArrayList<>();

    public RequestDTO show(){
        this.loadOP();
        this.showMenu();
        return this.captureValues();
    }

    private RequestDTO captureValues (){

        Scanner input = new Scanner(System.in);
        int opcao = input.nextInt();
        if (opcao < 1 || opcao > operationList.size()){
            System.exit(0);
        }
        System.out.println("Informe o primeiro valor:");
        int valor1 = input.nextInt();
        System.out.println("Informe o segundo valor:");
        int valor2 = input.nextInt();

        Class<? extends IOperation> operation = operationList.get(opcao - 1);

        return new RequestDTO(opcao,valor1,valor2,operation);
    }


    private void loadOP(){
        Reflections reflections = new Reflections("br.ifes.projetosistemas.calculadora.model.operation");
        Set<Class<? extends IOperation>> classes = reflections.getSubTypesOf(IOperation.class);

        operationList = new ArrayList<>(classes);
        operationList.sort(Comparator.comparing(Class::getSimpleName));

    }
    private void showMenu(){

        System.out.println("Calculadora");

        for (int i = 0; i < operationList.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, operationList.get(i).getSimpleName());
        }
        System.out.println((operationList.size() + 1) + ". Sair");
        System.out.println("Escolha a operação:");
    }



    public void showResult (ResponseDTO responseDTO){
        System.out.println("O Resultado é: "+responseDTO.getResult());
    }
}

