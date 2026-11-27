public class SubsistemaOrganismosInternacionales implements ObservadorCuenta{
    @Override
    public String getNombreEntidad(){
        return "Organismos Regulatorios Internacionales";
    }
    @Override
    public void actualizar(String numeroCuenta, String nivelAnterior, String nivelNuevo){
        System.out.println("Organismos Internacionales: Reporte enviado por cambio de riesgo a " +nivelNuevo);
    }
}