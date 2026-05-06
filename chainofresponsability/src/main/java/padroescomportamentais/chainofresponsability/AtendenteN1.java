package padroescomportamentais.chainofresponsability;

/**
 * Nível 1 de suporte — Atendente básico.
 * Resolve problemas simples como redefinição de senha e dúvidas gerais de uso.
 */
public class AtendenteN1 extends Atendente {

    public AtendenteN1(Atendente superior) {
        listaProblemas.add(TipoProblemaSenha.getTipoProblemaSenha());
        listaProblemas.add(TipoProblemaUso.getTipoProblemaUso());
        setAtendenteNivel(superior);
    }

    @Override
    public String getNivelSuporte() {
        return "Suporte N1 - Atendente";
    }
}
