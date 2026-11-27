//Interfaz común para todos los subsistemas regulatorios que auditan la cuenta
public interface ObservadorCuenta{
    String getNombreEntidad();
    void actualizar(String numeroCuenta, String nivelAnterior, String nivelNuevo);
}