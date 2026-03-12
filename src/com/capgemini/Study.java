package com.capgemini;

public class Study {
	  public static boolean solve(String s) {
	        // Step 1: Check if already valid (no swap needed)
	        if (isValid(s)) return true;

	        char[] arr = s.toCharArray();
	        // Step 2: Try every possible single swap
	        for (int i = 0; i < arr.length; i++) {
	            for (int j = i + 1; j < arr.length; j++) {
	                
	                // SWAP
	                char temp = arr[i];
	                arr[i] = arr[j];
	                arr[j] = temp;

	                // CHECK if this one swap fixed it
	                if (isValid(new String(arr))) return true;

	                // SWAP BACK (Undo)
	                arr[j] = arr[i];
	                arr[i] = temp;
	            }
	        }
	        return false;
	    }

	    // Your logic without the sort
	    public static boolean isValid(String s) {
	        if (s.length() % 2 != 0) return false;
	        int count = 0;
	        for (char c : s.toCharArray()) {
	            if (c == '(') count++;
	            else count--;
	            if (count < 0) return false;
	        }
	        return count == 0;
	    }
	    public static void main(String[] args) {
			if(solve("())(")==true){
			System.out.println("true");
			}
			else {
				System.out.println("false");
			}
		}
}