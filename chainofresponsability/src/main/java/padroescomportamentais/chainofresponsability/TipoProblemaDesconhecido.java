package padroescomportamentais.chainofresponsability;

/**
 * Tipo de problema: Desconhecido.
 * Implementado como Singleton para garantir identidade por referência na lista de cada atendente.
 */
public class TipoProblemaDesconhecido implements TipoProblema {

    private static TipoProblemaDesconhecido instancia = new TipoProblemaDesconhecido();

    private TipoProblemaDesconhecido() {}

    public static TipoProblemaDesconhecido getTipoProblemaDesconhecido() {
        return instancia;
    }
}
