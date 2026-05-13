public class EvenOdd {
    public static void checkNumber() {
        
        Integer num = 8;

        if (Math.mod(num, 2) == 0) {
            System.debug('Even Number');
        } else {
            System.debug('Odd Number');
        }
    }
}
