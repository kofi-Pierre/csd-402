
import javax.swing.*;
void main() {
    String water_Qty;
    String initial_Temp;
    String final_Temp;
    double  q;

    water_Qty = JOptionPane.showInputDialog(null,"Enter water mass in Kilograms");
    initial_Temp = JOptionPane.showInputDialog(null,"Enter initial temperature in Celsius");
    final_Temp = JOptionPane.showInputDialog(null,"Enter final temperature");

    q=(Double.parseDouble(water_Qty)*((Double.parseDouble(final_Temp)-Double.parseDouble(initial_Temp)))*4184);

    System.out.println(" You will need "+q +"Joules to heat the water to desired temperature");
};
