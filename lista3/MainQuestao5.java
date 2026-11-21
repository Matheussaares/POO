package lista3;

public class MainQuestao5 {
    /*
     * Uma classe em Java pode implementar varias interfaces porque as interfaces
     * definem contratos de comportamento (assinaturas de metodos) sem carregar
     * estado/atributos de instancia proprios, evitando o problema do diamante da
     * heranca multipla de classes. Assim, um dispositivo pode combinar capacidades
     * distintas (como ser Ligavel e Conectavel) sem ambiguidade de estado.
     */
    public static void main(String[] args) {
        Televisao tv = new Televisao();
        Roteador roteador = new Roteador();
        Computador pc = new Computador();

        tv.ligar();
        tv.desligar();

        roteador.ligar();
        roteador.conectarInternet();
        roteador.desligar();

        pc.ligar();
        pc.conectarInternet();
        pc.desligar();
    }
}