import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class CentroSocioeducativoTest {

    @Test
    void deveNotificarUmAgente(){
        CentroSocioeducativo centro = new CentroSocioeducativo("Centro Leste");
        AgenteSocioeducativo josias = new AgenteSocioeducativo("Josias");
        josias.assinarEscala(centro);


        centro.atualizarEscala("Noturno - Plantão 12x36");

        assertEquals("Agente Josias recebeu: Escala atualizada no Centro Leste: Noturno - Plantão 12x36", josias.getUltimaNotificacao());

    }

    @Test
    void deveNotificarVariosAgentes(){
        CentroSocioeducativo centro = new CentroSocioeducativo("Centro Norte");
        AgenteSocioeducativo agente1 = new AgenteSocioeducativo("Carlos");
        AgenteSocioeducativo agente2 = new AgenteSocioeducativo("Marcos");
        agente2.assinarEscala(centro);
        agente1.assinarEscala(centro);

        centro.atualizarEscala("Diurno - Especial");

        assertEquals("Agente Carlos recebeu: Escala atualizada no Centro Norte: Diurno - Especial", agente1.getUltimaNotificacao());
        assertEquals("Agente Marcos recebeu: Escala atualizada no Centro Norte: Diurno - Especial", agente2.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarAgenteNaoInscrito(){
        CentroSocioeducativo centro = new CentroSocioeducativo("Centro Sul");
        AgenteSocioeducativo agente = new AgenteSocioeducativo("Roberto");

        centro.atualizarEscala("Folga Geral");

        assertNull(agente.getUltimaNotificacao());
    }

    @Test
    void devePararDeNotificarAgenteRemovido(){
        CentroSocioeducativo centro = new CentroSocioeducativo("Centro Oeste");
        AgenteSocioeducativo agente = new AgenteSocioeducativo("Sérgio");
        agente.assinarEscala(centro);
        centro.removerObservador(agente);

        centro.atualizarEscala("Mudança de Posto");

        assertNull(agente.getUltimaNotificacao());
    }

    @Test
    void deveRetornarToStringCorreto(){
        CentroSocioeducativo centro = new CentroSocioeducativo("Unidade 1");
        assertEquals("CentroSocioeducativo{nome='Unidade 1'}", centro.toString());
    }

    @Test
    void deveRetornarStatusEscalaCorreto(){
        CentroSocioeducativo centro = new CentroSocioeducativo("Unidade 1");
        centro.atualizarEscala("Escala A");
        assertEquals("Escala A", centro.getStatusEscala());

    }
}
