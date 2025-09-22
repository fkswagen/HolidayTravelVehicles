
public class main {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("SN001", "Holiday RV", "Model X", 2025, "Holiday Motors", 1200000);

        System.out.println(v1.getSerialNumber());
        System.out.println(v1.getName());
        System.out.println(v1.getModel());
        System.out.println(v1.getYear());
        System.out.println(v1.getManufacturer());
        System.out.println(v1.getCost());

    }

}
