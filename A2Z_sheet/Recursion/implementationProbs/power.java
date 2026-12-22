package java.A2Z_sheet.Recursion.implementationProbs;

public class power {

    // looping approach
    public double myPow(double x, int n) {

        // brute force
        // just calculate the power by looping n times and multiplying pow with x
        // boolean negPower = n<0;
        // if(negPower) n = -1*n;
        // double pow = 1;
        // for(int i = 0; i<n; i++){
        // pow *= x;
        // }
        // if(negPower) return 1/pow;
        // return pow;

        // optimal solution

        boolean negPower = n < 0;
        if (negPower) {
            if (n == Integer.MIN_VALUE)
                n = Integer.MAX_VALUE - 1; // as abs(int_max) is 1 lesser
            else
                n = -1 * n;
        }
        double pow = 1;
        int exp = n;

        // in case of even exponent, just double the power and halve the exponent
        // in case of odd, simple multiply x , and decrement exp

        while (exp > 0) {

            if (exp % 2 == 0) {
                x *= x;
                exp /= 2;
            } else {
                pow *= x;
                exp--;
            }
        }

        if (negPower)
            return 1 / pow;
        return pow;

    }
}
