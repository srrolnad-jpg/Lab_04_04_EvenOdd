//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class EvenOdd{
    public static void main (String[] args){
        int numToExamine = 5;
        int remainder = numToExamine %5;
        if (remainder == 0) {
            System.out.println(numToExamine + "is odd");
        }else{
            System.out.println(numToExamine + "is even");
        }
    }
}

