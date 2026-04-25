// SUBCLASE
public class CarroDiesel extends Carro {

    // COMPOSICIÓN y INMUTABILIDAD
    private final Motor motor;                      // inmutabilidad
    private final RelacionesDiferenciales relacion; // inmutabilidad
    private final Suspension suspension;            // inmutabilidad

    // INYECCIÓN DE DEPENDENCIAS
    public CarroDiesel(Motor motor, RelacionesDiferenciales relacion, Suspension suspension) {
        this.motor     = motor;
        this.relacion  = relacion;
        this.suspension = suspension;
        System.out.println("Carro de Diesel"); 
    }

    // POLIMORFISMO y SOBRESCRITURA
    @Override
    public void tipoCarroOffRoad() {
        motor.tipo();       // polimorfismo
        relacion.tipo();    // polimorfismo
        suspension.tipo();  // polimorfismo
    }
}
