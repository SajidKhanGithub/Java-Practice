package in.telegram;

public class Pattern {
	
	    public static void main(String[] args) {
			
	        int n = 3; // Change this value to adjust the size of the pattern
	        
	        for (int i = 1; i <= n; i++) {
	            // Print spaces
	            for (int j = n; j > i; j--) {
	                System.out.print(" ");
	            }
	            
	            // Print numbers in decreasing order
	            for (int j = i; j >= 1; j--) {
	                System.out.print(j);
	            }
	            
	            // Print numbers in increasing order
	            for (int j = 2; j <= i; j++) {
	                System.out.print(j);
	            }
	            
	            System.out.println();
	        }
	        
	        for (int i = n - 1; i >= 1; i--) {
	            // Print spaces
	            for (int j = n; j > i; j--) {
	                System.out.print(" ");
	            }
	            
	            // Print numbers in decreasing order
	            for (int j = i; j >= 1; j--) {
	                System.out.print(j);
	            }
	            
	            // Print numbers in increasing order
	            for (int j = 2; j <= i; j++) {
	                System.out.print(j);
	            }
	            
	            System.out.println();
	        }
	    }
	}
