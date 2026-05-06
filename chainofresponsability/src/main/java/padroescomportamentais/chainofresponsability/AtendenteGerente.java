package padroescomportamentais.chainofresponsability;

/**
 * Nível máximo de suporte — Gerente.
 * Resolve problemas críticos como falhas de segurança e questões de cobrança.
 */
public class AtendenteGerente extends Atendente {

    public AtendenteGerente(Atendente superior) {
        listaProblemas.add(TipoProblemaSeguranca.getTipoProblemaSeguranca());
        listaProblemas.add(TipoProblemaCobranca.getTipoProblemaCobranca());
        setAtendenteNivel(superior);
    }

    @Override
    public String getNivelSuporte() {
        return "Gerente de Suporte";
    }
}
