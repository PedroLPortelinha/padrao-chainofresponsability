package padroescomportamentais.chainofresponsability;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para o padrão Chain of Responsibility aplicado ao sistema de suporte.
 *
 * Cadeia configurada: AtendenteN1 -> AtendenteN2 -> AtendenteN3 -> AtendenteGerente
 *
 * N1 resolve: Senha, Uso
 * N2 resolve: FalhaSoftware, Configuracao
 * N3 resolve: Rede, Servidor
 * Gerente resolve: Seguranca, Cobranca
 * Desconhecido: nenhum -> "Sem solução"
 */
class ChamadoTest {

    AtendenteN1 n1;
    AtendenteN2 n2;
    AtendenteN3 n3;
    AtendenteGerente gerente;

    @BeforeEach
    void setUp() {
        gerente = new AtendenteGerente(null);
        n3 = new AtendenteN3(gerente);
        n2 = new AtendenteN2(n3);
        n1 = new AtendenteN1(n2);
    }

    @Test
    void deveRetornarN1ParaProblemasDeSenha() {
        assertEquals("Suporte N1 - Atendente",
                n1.resolverChamado(new Chamado(TipoProblemaSenha.getTipoProblemaSenha())));
    }

    @Test
    void deveRetornarN1ParaProblemasDeUso() {
        assertEquals("Suporte N1 - Atendente",
                n1.resolverChamado(new Chamado(TipoProblemaUso.getTipoProblemaUso())));
    }

    @Test
    void deveRetornarN2ParaFalhaDeSoftware() {
        assertEquals("Suporte N2 - Técnico",
                n1.resolverChamado(new Chamado(TipoProblemaFalhaSoftware.getTipoProblemaFalhaSoftware())));
    }

    @Test
    void deveRetornarN2ParaProblemasDeConfiguracao() {
        assertEquals("Suporte N2 - Técnico",
                n1.resolverChamado(new Chamado(TipoProblemaConfiguracao.getTipoProblemaConfiguracao())));
    }

    @Test
    void deveRetornarN3ParaProblemasDeRede() {
        assertEquals("Suporte N3 - Especialista de Infraestrutura",
                n1.resolverChamado(new Chamado(TipoProblemaRede.getTipoProblemaRede())));
    }

    @Test
    void deveRetornarN3ParaProblemasDeServidor() {
        assertEquals("Suporte N3 - Especialista de Infraestrutura",
                n1.resolverChamado(new Chamado(TipoProblemaServidor.getTipoProblemaServidor())));
    }

    @Test
    void deveRetornarGerenteParaProblemasDeSeguranca() {
        assertEquals("Gerente de Suporte",
                n1.resolverChamado(new Chamado(TipoProblemaSeguranca.getTipoProblemaSeguranca())));
    }

    @Test
    void deveRetornarGerenteParaProblemasDeCobranca() {
        assertEquals("Gerente de Suporte",
                n1.resolverChamado(new Chamado(TipoProblemaCobranca.getTipoProblemaCobranca())));
    }

    @Test
    void deveRetornarSemSolucaoParaProblemaDesconhecido() {
        assertEquals("Sem solução",
                n1.resolverChamado(new Chamado(TipoProblemaDesconhecido.getTipoProblemaDesconhecido())));
    }
}
