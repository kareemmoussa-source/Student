public class BinaryFormatPos
{

  public static void main(String[] args)

{
//cinstant definition
 final String BINARY_PERFIX = "0b";
 final String NIBBLE_DIVIDER= "_";
final int SIGN =0;
final int BINARY_BASE=2;
 final int SHIFT = 128;

//define integer to convert
int p = -1; //  any integer in the rang [0,127]

    // shift number 128

 int n = SHIFT + p;

    //notify user
	System.out.println("********************************");

System.out.println("conversion to binary of a decimal n where 0<=n <128");

System.out.println("********************************");

// Compute nibble1
String nibble1 = "";

// binary digit at index 0
int r0 = n % BINARY_BASE;
int q1 = n/ BINARY_BASE;
nibble1 = r0 + nibble1 ; // contains "r0"

//binary digit at index 1
int r1 = q1 % BINARY_BASE;
int q2 = q1 / BINARY_BASE;
nibble1= r1+nibble1;    // contains "r1r0"

// binary digit at index 2

int r2 = q2 % BINARY_BASE;
int q3 = q2 / BINARY_BASE;
nibble1= r2+nibble1;    // contains "r2r1r0"

// binary digit at index 3

int r3 = q3 % BINARY_BASE;
int q4 = q3 / BINARY_BASE;
nibble1 = r3 + nibble1;
// contains "r3r2r1r0"



// compute nibble 2

String nibble2= "";

// binary digit at index 4

int r4 = q4 % BINARY_BASE;
int q5 = q4 / BINARY_BASE;
nibble2= r4+nibble2;    // contains "r4"

// binary digit at index 5

int r5 = q5 % BINARY_BASE;
int q6 = q5 / BINARY_BASE;
nibble2= r5+nibble2;    // contains "r5r4"

// binary digit at index 6

int r6 = q6 % BINARY_BASE;
int q7 = q6 / BINARY_BASE;
nibble2= r6+nibble2;    // contains "r6r5r4"

// binary digit at index 7

int r7 = q7 % BINARY_BASE;
int q8 = q7 / BINARY_BASE;
nibble2= r7+nibble2;    // contains "r7r6r5r4"

// binary digit at index 7
nibble2 = SIGN + nibble2;  //contains "SIGNr6r5r4"

// compute the results
String s = BINARY_PERFIX + nibble2 + NIBBLE_DIVIDER + nibble1;
// print result on standard output
System.out.println("decimal " + n + " = " + s + " in binary " );

}
}