// CLASE ABSTRACTA
public abstract class Carro {

    public abstract void tipoCarroOffRoad();

    // SOBRECARGA DE MÉTODOS
    public void mostrarInfo() {
        System.out.println(" Carro 4x4 Off-Road ");
    }

    public void mostrarInfo(String competencia) {
        System.out.println(" Carro 4x4 Off-Road | Competencia: " + competencia + " ");
    }
}
