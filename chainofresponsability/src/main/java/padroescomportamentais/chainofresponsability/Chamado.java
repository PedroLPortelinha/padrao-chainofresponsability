package padroescomportamentais.chainofresponsability;

/**
 * Representa um chamado de suporte técnico.
 * Contém o tipo de problema que determina quem na cadeia pode resolvê-lo.
 */
public class Chamado {

    private TipoProblema tipoProblema;

    public Chamado(TipoProblema tipoProblema) {
        this.tipoProblema = tipoProblema;
    }

    public TipoProblema getTipoProblema() {
        return tipoProblema;
    }

    public void setTipoProblema(TipoProblema tipoProblema) {
        this.tipoProblema = tipoProblema;
    }
}
