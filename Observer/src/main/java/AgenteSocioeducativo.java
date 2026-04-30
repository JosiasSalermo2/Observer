public class AgenteSocioeducativo implements Observador{
    private String nome;
    private String ultimaNotificacao;

    public AgenteSocioeducativo(String nome){
        this.nome = nome;
    }

    public void assinarEscala(CentroSocioeducativo centro){
        centro.adicionarObservador(this);
    }

    @Override
    public void atualizar(String mensagem){
        this.ultimaNotificacao = "Agente " + nome + " recebeu: " + mensagem;
    }

    public String getUltimaNotificacao(){
        return ultimaNotificacao;
    }
}
