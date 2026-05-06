package padroescomportamentais.chainofresponsability;

/**
 * Tipo de problema: Cobranca.
 * Implementado como Singleton para garantir identidade por referência na lista de cada atendente.
 */
public class TipoProblemaCobranca implements TipoProblema {

    private static TipoProblemaCobranca instancia = new TipoProblemaCobranca();

    private TipoProblemaCobranca() {}

    public static TipoProblemaCobranca getTipoProblemaCobranca() {
        return instancia;
    }
}
