
package prelim.canes;

import java.util.Scanner;
public class PrelimCanes {

  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        System.out.println("Enter price: ");
        float price = sc.nextFloat();
        
        System.out.println("Enter quantity: ");
        float quantity = sc.nextFloat();
        
        float total = price * quantity;
        
        System.out.printf("Total Amount: %.2f\n", total);       
          
    }
    
}
