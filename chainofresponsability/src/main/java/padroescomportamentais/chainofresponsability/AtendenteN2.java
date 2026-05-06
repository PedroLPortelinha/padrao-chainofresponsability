package padroescomportamentais.chainofresponsability;

/**
 * Nível 2 de suporte — Técnico.
 * Resolve problemas técnicos como falhas de software e erros de configuração.
 */
public class AtendenteN2 extends Atendente {

    public AtendenteN2(Atendente superior) {
        listaProblemas.add(TipoProblemaFalhaSoftware.getTipoProblemaFalhaSoftware());
        listaProblemas.add(TipoProblemaConfiguracao.getTipoProblemaConfiguracao());
        setAtendenteNivel(superior);
    }

    @Override
    public String getNivelSuporte() {
        return "Suporte N2 - Técnico";
    }
}
