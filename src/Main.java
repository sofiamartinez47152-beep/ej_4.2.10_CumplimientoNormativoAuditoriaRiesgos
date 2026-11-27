public class Main {
    public static void main(String[] args){
        CuentaCorporativa cuenta = new CuentaCorporativa("CORP-8840", "BAJO");
        //Instancio los tres subsistemas obligatorios
        ObservadorCuenta lavado = new SubsistemaLavadoDinero();
        ObservadorCuenta legal = new SubsistemaAnalisisLegal();
        ObservadorCuenta internacionales = new SubsistemaOrganismosInternacionales();
        //Los suscribo a la cuenta corporativa
        cuenta.suscribir(lavado);
        cuenta.suscribir(legal);
        cuenta.suscribir(internacionales);
        //1: Todos los subsistemas responden bien
        AuditoriaNotificacion auditoria1 = cuenta.modificarNivelRiesgo("MEDIO");
        imprimirAuditoria(auditoria1);
        //2: Falla Análisis Legal, pero Organismos Internacionales recibe la notificación igual
        AuditoriaNotificacion auditoria2 = cuenta.modificarNivelRiesgo("CRITICO");
        imprimirAuditoria(auditoria2);
    }
    //Muestra el resumen guardado en el registro inmutable
    private static void imprimirAuditoria(AuditoriaNotificacion auditoria){
        System.out.println("- Auditoría Inmutable (" +auditoria.getNumeroCuenta()+ " | " +auditoria.getCambioNivel()+ ").");
        System.out.println("Exitosas: " +auditoria.getEntidadesExitosas());
        System.out.println("Incidencias: "+auditoria.getEntidadesConIncidencias());
    }
}