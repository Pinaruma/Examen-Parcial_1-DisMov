// CLASES CONCRETAS
class Motor5000Diesel implements Motor {
    // SOBRESCRITURA
    @Override
    public void tipo() {
        System.out.println("  Motor: Diesel 5000 cc");
    }
}

class Motor6000Diesel implements Motor {
    // SOBRESCRITURA
    @Override
    public void tipo() {
        System.out.println("  Motor: Diesel 6000 cc");
    }
}

class Motor5000Gasolina implements Motor {
    // SOBRESCRITURA
    @Override
    public void tipo() {
        System.out.println("  Motor: Gasolina 5000 cc");
    }
}

class Motor6000Gasolina implements Motor {
    // SOBRESCRITURA
    @Override
    public void tipo() {
        System.out.println("  Motor: Gasolina 6000 cc");
    }
}
