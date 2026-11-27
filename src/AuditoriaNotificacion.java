import java.util.List;
//Clase inmutable (final y sin setters) para guardar el resultado de cada auditoría sin que nadie pueda alterarlo
public final class AuditoriaNotificacion{
    private final String numeroCuenta;
    private final String cambioNivel;
    private final List<String> entidadesExitosas;
    private final List<String> entidadesConIncidencias;

    public AuditoriaNotificacion(String numeroCuenta, String cambioNivel, List<String> entidadesExitosas, List<String> entidadesConIncidencias){
        this.numeroCuenta = numeroCuenta;
        this.cambioNivel = cambioNivel;
        //Uso List.copyOf para que las listas queden bloqueadas contra modificaciones externas
        this.entidadesExitosas = List.copyOf(entidadesExitosas);
        this.entidadesConIncidencias = List.copyOf(entidadesConIncidencias);
    }
    public String getNumeroCuenta(){
        return numeroCuenta;
    }
    public String getCambioNivel(){
        return cambioNivel;
    }
    public List<String> getEntidadesExitosas(){
        return entidadesExitosas;
    }
    public List<String> getEntidadesConIncidencias(){
        return entidadesConIncidencias;
    }
}