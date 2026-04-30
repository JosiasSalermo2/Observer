public class CentroSocioeducativo extends Sujeito{
    private String nome;
    private String statusEscala;

    public CentroSocioeducativo(String nome){
        this.nome = nome;
    }

    public void atualizarEscala(String novaEscala){
        this.statusEscala = novaEscala;
        notificarObservadores("Escala atualizada no " + nome + ": " + novaEscala);
    }

    public String getStatusEscala(){
        return statusEscala;
    }

    @Override
    public String toString(){
        return "CentroSocioeducativo{nome='" + nome + "'}";
    }
}
