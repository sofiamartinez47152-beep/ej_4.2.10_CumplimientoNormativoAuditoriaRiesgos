public class SubsistemaLavadoDinero implements ObservadorCuenta{
    @Override
    public String getNombreEntidad(){
        return "Prevención de Lavado de Dinero";
    }
    @Override
    public void actualizar(String numeroCuenta, String nivelAnterior, String nivelNuevo){
        System.out.println("Lavado de Dinero: Verificando movimientos recientes de la cuenta " +numeroCuenta);
    }
}