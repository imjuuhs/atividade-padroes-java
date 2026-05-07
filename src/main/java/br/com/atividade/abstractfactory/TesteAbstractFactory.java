package br.com.atividade.abstractfactory;

public class TesteAbstractFactory {

    public static void main(String[] args) {
        executar();
    }

    public static void executar() {
        UIFactory androidFactory = new AndroidFactory();
        AplicativoMobile appAndroid = new AplicativoMobile(androidFactory);

        System.out.println("Interface Android:");
        appAndroid.renderizarInterface();

        System.out.println();

        UIFactory iosFactory = new IOSFactory();
        AplicativoMobile appIOS = new AplicativoMobile(iosFactory);

        System.out.println("Interface iOS:");
        appIOS.renderizarInterface();
    }
}
