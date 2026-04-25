// CLASES CONCRETAS
class SuspensionARB25 implements Suspension {
    // SOBRESCRITURA
    @Override
    public void tipo() {
        System.out.println("  Suspensión: ARB 2.5 pulgadas");
    }
}

class SuspensionTJM35 implements Suspension {
    // SOBRESCRITURA
    @Override
    public void tipo() {
        System.out.println("  Suspensión: TJM 3.5 pulgadas");
    }
}
