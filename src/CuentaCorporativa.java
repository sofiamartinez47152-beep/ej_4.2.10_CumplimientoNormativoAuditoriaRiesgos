import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CuentaCorporativa{
    private final String numeroCuenta;
    private String nivelRiesgoActual;
    //Uso CopyOnWriteArrayList para que la lista sea segura si varios hilos suscriben o notifican a la vez
    private final List<ObservadorCuenta> observadores;

    public CuentaCorporativa(String numeroCuenta, String nivelRiesgoInicial){
        this.numeroCuenta = numeroCuenta;
        this.nivelRiesgoActual = nivelRiesgoInicial;
        this.observadores = new CopyOnWriteArrayList<>();
    }
    public void suscribir(ObservadorCuenta observador){
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }
    public void desuscribir(ObservadorCuenta observador){
        observadores.remove(observador);
    }
    //Cambia el nivel de riesgo, ejecuta los observadores en orden y devuelve el registro inmutable
    public AuditoriaNotificacion modificarNivelRiesgo(String nuevoNivel){
        String nivelAnterior = this.nivelRiesgoActual;
        this.nivelRiesgoActual = nuevoNivel;

        System.out.println("\n[Banco Global] Cuenta " +numeroCuenta+ " pasó de riesgo " +nivelAnterior+ " a " +nuevoNivel);

        List<String> exitosos = new ArrayList<>();
        List<String> incidencias = new ArrayList<>();

        //Recorro uno por uno con try-catch para que un fallo en un subsistema no bloquee al resto
        for(ObservadorCuenta observador : observadores){
            try{
                observador.actualizar(numeroCuenta, nivelAnterior, nuevoNivel);
                exitosos.add(observador.getNombreEntidad());
            }catch(Exception e){
                incidencias.add(observador.getNombreEntidad() + " -> " +e.getMessage());
            }
        }
        return new AuditoriaNotificacion(numeroCuenta, nivelAnterior + " -> " + nuevoNivel, exitosos, incidencias);
    }
}