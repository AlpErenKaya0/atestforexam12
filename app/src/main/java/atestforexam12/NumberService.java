package atestforexam12;
public class NumberService {

    
    public int reverseNumber(int number) {
        int reversed = 0;
        int temp = Math.abs(number);
        
        while (temp != 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp /= 10;
        }

        
        return (number < 0) ? -reversed : reversed;
   
   
   
    }
    public boolean isOriginalGreater(int number) {
       
       
        if (Math.abs(number) > 99999) {
            throw new IllegalArgumentException("Number must be max 5 digits!");
        }
        int reversed = reverseNumber(number);
        
        
        
        return number > reversed;
   
   
   
    }
}