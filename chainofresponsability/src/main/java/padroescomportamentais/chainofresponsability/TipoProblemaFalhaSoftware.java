package padroescomportamentais.chainofresponsability;

/**
 * Tipo de problema: FalhaSoftware.
 * Implementado como Singleton para garantir identidade por referência na lista de cada atendente.
 */
public class TipoProblemaFalhaSoftware implements TipoProblema {

    private static TipoProblemaFalhaSoftware instancia = new TipoProblemaFalhaSoftware();

    private TipoProblemaFalhaSoftware() {}

    public static TipoProblemaFalhaSoftware getTipoProblemaFalhaSoftware() {
        return instancia;
    }
}
