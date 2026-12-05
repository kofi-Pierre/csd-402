
/*     Pierre Takpah Souka
       14/04/2026
       This is a simple PHP script including HTML code, which outputs a brief message to the browser
       and displays a button.
*/
import javax.swing.*;
void main() {
    String water_Qty;
    String initial_Temp;
    String final_Temp;
    double  q;

    // This block of code receives input from the user using a message box and stores the value in the variables
    water_Qty = JOptionPane.showInputDialog(null,"Enter water mass in Kilograms");
    initial_Temp = JOptionPane.showInputDialog(null,"Enter initial temperature in Celsius");
    final_Temp = JOptionPane.showInputDialog(null,"Enter final temperature");

    /* This line of code converts the string input to a number and then uses the numeral value to calculate the
    * energy required to heat the water up to the desired temperature */
    q=(Double.parseDouble(water_Qty)*((Double.parseDouble(final_Temp)-Double.parseDouble(initial_Temp)))*4184);

    // this line prints a message and the value of the energy to the console.
    System.out.println(" You will need "+q +"Joules to heat the water to desired temperature");
};
