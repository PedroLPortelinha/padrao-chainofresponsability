package padroescomportamentais.chainofresponsability;

/**
 * Tipo de problema: Senha.
 * Implementado como Singleton para garantir identidade por referência na lista de cada atendente.
 */
public class TipoProblemaSenha implements TipoProblema {

    private static TipoProblemaSenha instancia = new TipoProblemaSenha();

    private TipoProblemaSenha() {}

    public static TipoProblemaSenha getTipoProblemaSenha() {
        return instancia;
    }
}
