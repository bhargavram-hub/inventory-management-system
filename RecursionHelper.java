
/* 
   ===========================================
   CONCEPTS USED (CO)
   ===========================================
   ✔ CO-1: Basic Java Syntax & Methods  
   ✔ CO-2: Conditional Statements (Base Condition)
   ✔ CO-3: Recursion Concept Implementation  
   ✔ CO-4: Stack Trace Understanding in Recursion
   ===========================================
*/

public class RecursionHelper {
    public static void printStars(int n) {
        if (n == 0) return;     // Base case
        System.out.print("*");  // Work
        printStars(n - 1);      // Recursive call
    }
}
