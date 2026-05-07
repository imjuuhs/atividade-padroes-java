package br.com.atividade;

import br.com.atividade.factorymethod.TesteFactoryMethod;
import br.com.atividade.abstractfactory.TesteAbstractFactory;

public class Main {

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("ATIVIDADE - PADROES DE PROJETO EM JAVA");
        System.out.println("======================================");
        System.out.println();

        System.out.println("01) FACTORY METHOD");
        System.out.println("------------------");
        TesteFactoryMethod.executar();

        System.out.println();
        System.out.println("02) ABSTRACT FACTORY");
        System.out.println("--------------------");
        TesteAbstractFactory.executar();
    }
}
