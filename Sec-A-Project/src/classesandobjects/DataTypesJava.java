package classesandobjects;

/* Data types in Java (Primitive)
Data Type           format specifier    Example                 Output
byte, short, int	%d, %i	            printf("%d", 42)	    42
long	            %d	                printf("%d", 42L)   	42
float	            %f	                printf("%.2f", 3.14f)	3.14
double	            %f	                printf("%f", 3.14159)	3.141590
char	            %c	                printf("%c", 'A')   	A
boolean	            %b, %B	            printf("%b", true)	    true
*/
public class DataTypesJava {
    public static void main(String[] args) {
        byte a = 10, b = 20, temp;
        System.out.println("Before SWAP: a=" + a + " b=" + b);
        temp = a;
        a = b;
        b = temp;
        System.out.println("After SWAP: a=" + a + " b=" + b);

    }

}
