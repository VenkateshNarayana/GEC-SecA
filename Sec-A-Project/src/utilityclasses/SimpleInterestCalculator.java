package utilityclasses;

/*
This is a program to calculate the simple interest accrued when
a principal amount is deposited in a bank for a given rate of interest
and for a given time period.
*/
public class SimpleInterestCalculator {
    public static void main(String[] args) {
        // formula for SI = PRT/100
        // 1. Principal Amount (in Rs)
        // 2. Rate
        // 3. Time period(in years)
        // byte,int,short,long,float,double,char,boolean
        float principalAmt, rate;
        byte timePeriod;
        principalAmt = 100000;
        rate = 6.5f;
        timePeriod = 2;

        // calculate the simple interest
        float si = principalAmt * timePeriod * rate / 100;
        System.out.println("Simple Interest=" + si);
    }

}
