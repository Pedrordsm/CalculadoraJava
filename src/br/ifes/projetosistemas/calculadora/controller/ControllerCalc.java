package src.br.ifes.projetosistemas.calculadora.controller;

import src.br.ifes.projetosistemas.calculadora.dto.RequestDTO;
import src.br.ifes.projetosistemas.calculadora.dto.ResponseDTO;
import src.br.ifes.projetosistemas.calculadora.model.Calc;
import src.br.ifes.projetosistemas.calculadora.model.ICalc;
import src.br.ifes.projetosistemas.calculadora.model.operation.IOperation;

public class ControllerCalc {

    public ResponseDTO calc(RequestDTO requestDTO) {
        ICalc calc = null;
        if (requestDTO.getOpcao() == 1) {
            calc = new Calc();
        }
        try {
            IOperation operation = requestDTO.getOperationClass()
                    .getDeclaredConstructor()
                    .newInstance();

            int result = calc.calculation(operation, requestDTO.getValor1(), requestDTO.getValor2());
            return new ResponseDTO(result);

        }
        catch (Exception e) {
            throw new RuntimeException("Erro ao instanciar operação", e);
        }

    }
}

