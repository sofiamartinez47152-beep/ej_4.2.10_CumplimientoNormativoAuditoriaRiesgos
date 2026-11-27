public class SubsistemaAnalisisLegal implements ObservadorCuenta{
    @Override
    public String getNombreEntidad(){
        return "Análisis Legal";
    }
    @Override
    public void actualizar(String numeroCuenta, String nivelAnterior, String nivelNuevo){
        //Simulo una caída cuando el riesgo pasa a critico para probar el aislamiento de errores
        if(nivelNuevo.equalsIgnoreCase("CRITICO")) {
            throw new RuntimeException("Servicio de validación jurídica fuera de línea");
        }
        System.out.println("Análisis Legal: Revisando contratos corporativos de la cuenta " +numeroCuenta);
    }
}