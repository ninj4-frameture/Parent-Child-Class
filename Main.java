class CarBrand {
    private String name;
    private int cost;

    public CarBrand(String name, int cost) {
        this.name = name;
        this.cost = cost;
    }

    public String getname() {
        return name;
    }

    public int getcost() {
        return cost;
    }
}

class Car extends CarBrand {
    private String Major;

    public Car(String name, int cost, String Major) {
        super(name, cost);
        this.Major = Major;
    }

    public String getMajor() {
        return Major;
    }
}

class Main {
    public static void main(String[] args) {
        Car std = new Car("Lamborghini", 2000000, "Italy");
        System.out.println("Name:" + std.getname());
        System.out.println("Cost:" + std.getcost());
        System.out.println("Major:" + std.getMajor());
    }
}