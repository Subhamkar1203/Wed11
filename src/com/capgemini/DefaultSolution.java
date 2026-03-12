package com.capgemini;

import java.util.*;
import java.util.stream.Collectors;

public class DefaultSolution {

	public static void main(String[] args) {

		List<List<String>> data = new ArrayList<>();

		data.add(Arrays.asList("1", "John Doe", "1990-05-15", "10:30", "Active"));
		data.add(Arrays.asList("2", "Jane Smith", "1988-11-22", "15:45", "Inactive"));
		data.add(Arrays.asList("3", "Michael Johnson", "1995-02-10", "07:20", "Active"));
		data.add(Arrays.asList("4", "Emily Davis", "1992-07-08", "21:15", "Pending"));
		data.add(Arrays.asList("5", "Robert Brown", "1985-12-30", "01:05", "Active"));
		data.add(Arrays.asList("6", "Steve", "1985-12-30", "00:05", "Active"));

		data = solveWithComparator(data);

		for (List<String> record : data) {
			System.out.println(record);
		}
	}

	public static List<List<String>> solveWithComparator(List<List<String>> data) {

		if (data.isEmpty()) {
			return data;

		}

		return data.stream().sorted(Comparator.comparing((List<String> r) -> r.get(2)).thenComparing(r -> r.get(3))) // Time
				.collect(Collectors.toList());
	}

}