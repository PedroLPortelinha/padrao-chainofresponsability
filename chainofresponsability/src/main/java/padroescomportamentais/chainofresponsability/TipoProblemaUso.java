package padroescomportamentais.chainofresponsability;

/**
 * Tipo de problema: Uso.
 * Implementado como Singleton para garantir identidade por referência na lista de cada atendente.
 */
public class TipoProblemaUso implements TipoProblema {

    private static TipoProblemaUso instancia = new TipoProblemaUso();

    private TipoProblemaUso() {}

    public static TipoProblemaUso getTipoProblemaUso() {
        return instancia;
    }
}
