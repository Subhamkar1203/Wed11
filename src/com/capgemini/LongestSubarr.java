package com.capgemini;

public class LongestSubarr {

	public static void main(String[] args) {
		String s = "abbbcccc";
		int count = 1;
		String result = "";

		for (int i = 1; i < s.length(); i++) {
			if (s.charAt(i) == s.charAt(i - 1)) {
				count++;

			} else {
				result += s.charAt(i - 1);
				result += count;
				count = 1;

			}
		}
		result += s.charAt(s.length() - 1);
		result += count;
		System.out.println(result);
	}
}
