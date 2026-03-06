package utilityclasses;

public class MaxOf3 {
    public static void main(String[] args) {
        long _1stNumber = 45, _2ndNumber = 165, _3rdNumber = 105;
        // 1st Solution - Nested if
        if (_1stNumber > _2ndNumber) {
            if (_1stNumber > _3rdNumber) {
                System.out.println("Greatest is 1st Number" + _1stNumber);
            } else {
                System.out.println("Greatest is 3rd Number" + _3rdNumber);
            }
        } else {
            if (_2ndNumber > _3rdNumber) {
                System.out.println("Greatest is 2nd Number" + _2ndNumber);
            } else {
                System.out.println("Greatest is 3rd Number" + _3rdNumber);
            }
        }

        // 2nd Solution - if/else - Ladder
        if (_1stNumber > _2ndNumber && _1stNumber > _3rdNumber) {
            System.out.println("Greatest is 1st Number" + _1stNumber);
            // } else if (_2ndNumber > _1stNumber && _2ndNumber > _3rdNumber) {
        } else if (_2ndNumber > _3rdNumber) {
            System.out.println("Greatest is 2nd Number" + _2ndNumber);
        } else {
            System.out.println("Greatest is 3rd Number" + _3rdNumber);
        }
        // 3rd Solution - using ternary
        long max3 = (_1stNumber > _2ndNumber) ? ((_1stNumber > _3rdNumber) ? _1stNumber : _3rdNumber)
                : ((_2ndNumber > _3rdNumber) ? _2ndNumber : _3rdNumber);
        System.out.printf("Max of %d,%d & %d is %d", _1stNumber, _2ndNumber, _3rdNumber, max3);
    }
}
