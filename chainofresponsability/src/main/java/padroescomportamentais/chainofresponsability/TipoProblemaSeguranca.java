package padroescomportamentais.chainofresponsability;

/**
 * Tipo de problema: Seguranca.
 * Implementado como Singleton para garantir identidade por referência na lista de cada atendente.
 */
public class TipoProblemaSeguranca implements TipoProblema {

    private static TipoProblemaSeguranca instancia = new TipoProblemaSeguranca();

    private TipoProblemaSeguranca() {}

    public static TipoProblemaSeguranca getTipoProblemaSeguranca() {
        return instancia;
    }
}
