/*Contributor 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package getcurrentdatetime;
import java.time.*;
/**
 *
 * @author Contributor
 */
public class GetCurrentDateTime {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        LocalDateTime datetime = LocalDateTime.now();
        System.out.println(datetime);
        LocalDate date = LocalDate.now();
        System.out.println(date);
        LocalTime time = LocalTime.now();
        System.out.println(time);
        System.out.println(date.isLeapYear());
        
        
        
        
        
    }
    
}
