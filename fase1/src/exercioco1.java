import java.util.Locale;

void main() {

    String product1 = "Computer";
    String product2 = "Office desk";

    int age = 30;
    int code = 5290;
    char gender = 'F';

    double price1 = 2100.0;
    double price2 = 650.50;
    double measure = 53.234567;

    IO.println("Products:");
    IO.println(product1 + " , which price is $ " + price1);
    IO.println(product2 + " , which price is $ " + price2 + "\n");

    IO.println("Record: " + age + " Years old, code " + code + " and gender: " + gender + "\n");

    IO.println("Measure with eight decimal places: " + String.format("%.8f", measure));
    IO.println("three decimal places: " + String.format("%.3f", measure));
    Locale.setDefault(Locale.US);
    IO.println("US decimal point: " + String.format("%.3f", measure));
}