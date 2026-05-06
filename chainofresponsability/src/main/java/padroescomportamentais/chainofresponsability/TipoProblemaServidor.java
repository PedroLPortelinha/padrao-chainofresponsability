package padroescomportamentais.chainofresponsability;

/**
 * Tipo de problema: Servidor.
 * Implementado como Singleton para garantir identidade por referência na lista de cada atendente.
 */
public class TipoProblemaServidor implements TipoProblema {

    private static TipoProblemaServidor instancia = new TipoProblemaServidor();

    private TipoProblemaServidor() {}

    public static TipoProblemaServidor getTipoProblemaServidor() {
        return instancia;
    }
}
