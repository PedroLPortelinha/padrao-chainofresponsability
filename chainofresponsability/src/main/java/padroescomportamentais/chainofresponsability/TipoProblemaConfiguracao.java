package padroescomportamentais.chainofresponsability;

/**
 * Tipo de problema: Configuracao.
 * Implementado como Singleton para garantir identidade por referência na lista de cada atendente.
 */
public class TipoProblemaConfiguracao implements TipoProblema {

    private static TipoProblemaConfiguracao instancia = new TipoProblemaConfiguracao();

    private TipoProblemaConfiguracao() {}

    public static TipoProblemaConfiguracao getTipoProblemaConfiguracao() {
        return instancia;
    }
}
