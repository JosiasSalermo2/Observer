import java.util.ArrayList;
import java.util.List;

public abstract class Sujeito {
    private final List<Observador> observadores = new ArrayList<>();

    public void adicionarObservador(Observador observador){
        if(observador != null && !observadores.contains(observador)){
            observadores.add(observador);
        }
    }

    public void removerObservador(Observador observador){
        observadores.remove(observador);
    }

    protected void notificarObservadores(String mensagem){
        for(Observador observador : observadores){
            observador.atualizar(mensagem);
        }
    }

}
