package br.com.atividade.factorymethod;

public class TesteFactoryMethod {

    public static void main(String[] args) {
        executar();
    }

    public static void executar() {
        PersonagemFactory zumbiFactory = new ZumbiFactory();
        PersonagemFactory roboFactory = new RoboFactory();
        PersonagemFactory alienFactory = new AlienFactory();

        System.out.println("Criando personagem: Zumbi");
        zumbiFactory.executarPersonagem();

        System.out.println();

        System.out.println("Criando personagem: Robo");
        roboFactory.executarPersonagem();

        System.out.println();

        System.out.println("Criando personagem: Alien");
        alienFactory.executarPersonagem();
    }
}
