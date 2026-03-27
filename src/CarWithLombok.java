import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@Getter
@Setter
@AllArgsConstructor
@ToString(exclude = "quantity")
@EqualsAndHashCode(of = "brand")
public class CarWithLombok {
    private String model;
    private String brand;
    private int year;
    private int price;
    private String color;
    private int quantity;
}
class CarDemoWithLombok {
    public static void main(String[] args) {
        CarWithLombok carWithLombok1 = new CarWithLombok("GLE", "Mercedes", 2020, 350000, "white", 5);
        CarWithLombok carWithLombok2 = new CarWithLombok("GLC", "Mercedes", 2023, 200000, "silver", 3);
        System.out.println(carWithLombok1);
        System.out.println(carWithLombok2);
        System.out.println(carWithLombok1.getColor());
        int year = carWithLombok1.getYear();
        carWithLombok1.setColor("black");
        System.out.println("Are these objects equal? " + carWithLombok1.equals(carWithLombok2));
        System.out.println("The HashCode of this object is: " + carWithLombok1.hashCode());
        System.out.println("The HashCode of this object is: " + carWithLombok2.hashCode());
    }
}