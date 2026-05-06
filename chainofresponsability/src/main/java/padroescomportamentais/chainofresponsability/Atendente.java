package padroescomportamentais.chainofresponsability;

import java.util.ArrayList;

/**
 * Classe abstrata que representa um atendente de suporte na cadeia de responsabilidade.
 * Cada atendente possui uma lista de tipos de problema que sabe resolver e uma referência
 * ao próximo atendente na cadeia (nível superior).
 *
 * Se o atendente atual não conseguir resolver o chamado, ele é repassado ao superior.
 * Se não houver superior, retorna "Sem solução".
 */
public abstract class Atendente {

    protected ArrayList<TipoProblema> listaProblemas = new ArrayList<>();
    private Atendente atendenteNivel;

    public Atendente getAtendenteNivel() {
        return atendenteNivel;
    }

    public void setAtendenteNivel(Atendente atendenteNivel) {
        this.atendenteNivel = atendenteNivel;
    }

    public abstract String getNivelSuporte();

    /**
     * Tenta resolver o chamado. Se o tipo de problema estiver na lista do atendente,
     * ele resolve. Caso contrário, repassa ao próximo nível da cadeia.
     */
    public String resolverChamado(Chamado chamado) {
        if (listaProblemas.contains(chamado.getTipoProblema())) {
            return getNivelSuporte();
        } else {
            if (atendenteNivel != null) {
                return atendenteNivel.resolverChamado(chamado);
            } else {
                return "Sem solução";
            }
        }
    }
}
