package padroescomportamentais.chainofresponsability;

/**
 * Nível 3 de suporte — Especialista de Infraestrutura.
 * Resolve problemas de infra como falhas de rede e indisponibilidade de servidores.
 */
public class AtendenteN3 extends Atendente {

    public AtendenteN3(Atendente superior) {
        listaProblemas.add(TipoProblemaRede.getTipoProblemaRede());
        listaProblemas.add(TipoProblemaServidor.getTipoProblemaServidor());
        setAtendenteNivel(superior);
    }

    @Override
    public String getNivelSuporte() {
        return "Suporte N3 - Especialista de Infraestrutura";
    }
}
