// CLASE PRINCIPAL
public class EnsamblarCarros {

    // SOBRECARGA DE MÉTODOS
    private static void ensamblar(Carro carro) {
        // POLIMORFISMO
        carro.mostrarInfo();          // sobrecarga sin parámetro
        carro.tipoCarroOffRoad();     // polimorfismo
        System.out.println();
    }

    // SOBRECARGA DE MÉTODOS
    private static void ensamblar(Carro carro, String etiqueta) {
        carro.mostrarInfo(etiqueta);  // sobrecarga con parámetro String
        carro.tipoCarroOffRoad();     // polimorfismo
        System.out.println();
    }

    public static void main(String[] args) {

        // Motores diesel
        Motor m5d = new Motor5000Diesel();
        Motor m6d = new Motor6000Diesel();

        // Motores gasolina
        Motor m5g = new Motor5000Gasolina();
        Motor m6g = new Motor6000Gasolina();

        // Relaciones de diferencial
        RelacionesDiferenciales r47 = new Relacion47();
        RelacionesDiferenciales r49 = new Relacion49();

        // Suspensiones
        Suspension arb = new SuspensionARB25();
        Suspension tjm = new SuspensionTJM35();

        System.out.println("\n══ENSAMBLANDO CARROS 4x4 CON 16 COMBINACIONES══\n");

        // POLIMORFISMO
        Carro[] carros = {

            // INYECCIÓN DE DEPENDENCIAS

            // 8 combinaciones DIESEL

            new CarroDiesel(m5d, r47, arb),  // Combinación  1
            new CarroDiesel(m5d, r47, tjm),  // Combinación  2
            new CarroDiesel(m5d, r49, arb),  // Combinación  3
            new CarroDiesel(m5d, r49, tjm),  // Combinación  4
            new CarroDiesel(m6d, r47, arb),  // Combinación  5
            new CarroDiesel(m6d, r47, tjm),  // Combinación  6
            new CarroDiesel(m6d, r49, arb),  // Combinación  7
            new CarroDiesel(m6d, r49, tjm),  // Combinación  8

            // 8 combinaciones GASOLINA

            new CarroGasolina(m5g, r47, arb), // Combinación  9
            new CarroGasolina(m5g, r47, tjm), // Combinación 10
            new CarroGasolina(m5g, r49, arb), // Combinación 11
            new CarroGasolina(m5g, r49, tjm), // Combinación 12
            new CarroGasolina(m6g, r47, arb), // Combinación 13
            new CarroGasolina(m6g, r47, tjm), // Combinación 14
            new CarroGasolina(m6g, r49, arb), // Combinación 15
            new CarroGasolina(m6g, r49, tjm), // Combinación 16
        };

        System.out.println("\n══ DETALLE DE CADA COMBINACIÓN ══\n");

        // POLIMORFISMO
        int numero = 1;
        for (Carro carro : carros) {
            // SOBRECARGA
            ensamblar(carro, "Combinación " + numero++);
        }

        System.out.println("Total de combinaciones ensambladas: " + (numero - 1));
    }
}
