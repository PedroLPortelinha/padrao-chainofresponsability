package padroescomportamentais.chainofresponsability;

/**
 * Tipo de problema: Rede.
 * Implementado como Singleton para garantir identidade por referência na lista de cada atendente.
 */
public class TipoProblemaRede implements TipoProblema {

    private static TipoProblemaRede instancia = new TipoProblemaRede();

    private TipoProblemaRede() {}

    public static TipoProblemaRede getTipoProblemaRede() {
        return instancia;
    }
}
