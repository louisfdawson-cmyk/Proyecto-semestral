// "extends" = "hereda de": Ferrari recibe todo lo que tiene Auto.
// "super(...)" = llama al constructor del padre (Auto).

class Ferrari extends Auto {
    Ferrari() {
        super('F', "FERRARI", 220000);
    }

    @Override
    String descripcion() {
        return "Deportivo italiano de lujo";
    }

    // SOBRESCRITURA: cambia el mostrar() del padre, usando primero el original con super
    @Override
    public String mostrar() {
        return super.mostrar() + "\n   " + descripcion();
    }
}

class Lamborgini extends Auto {
    Lamborgini() {
        super('L', "LAMBORGINI", 180000);
    }

    @Override
    String descripcion() {
        return "Superdeportivo de alto rendimiento";
    }

    @Override
    public String mostrar() {
        return super.mostrar() + "\n   " + descripcion();
    }
}

class Porsche extends Auto {
    Porsche() {
        super('P', "PORSCHE 911", 100000);
    }

    @Override
    String descripcion() {
        return "Deportivo aleman clasico";
    }

    @Override
    public String mostrar() {
        return super.mostrar() + "\n   " + descripcion();
    }
}