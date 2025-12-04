package hackathonExam;

import java.util.*;

	class Person implements Comparable<Person> {
	    int height;
	    int weight;

	    Person(int h, int w) {
	        this.height = h;
	        this.weight = w;
	    }

	    @Override
	    public int compareTo(Person other) {
	        // Sort by height first, and if same height, then by weight
	        if (this.height == other.height)
	            return this.weight - other.weight;
	        return this.height - other.height;
	    }

	    @Override
	    public String toString() {
	        return "(" + height + ", " + weight + ")";
	    }
	}

	public class  Q33_Circus2 {
	    // Method to compute longest increasing sequence based on weight
	    public static List<Person> longestTower(List<Person> people) {
	        // Sort people by height
	        Collections.sort(people);

	        int n = people.size();
	        List<List<Person>> towers = new ArrayList<>();

	        for (int i = 0; i < n; i++) {
	            List<Person> bestSeq = new ArrayList<>();
	            for (int j = 0; j < i; j++) {
	                if (people.get(i).weight > people.get(j).weight &&
	                    people.get(i).height > people.get(j).height &&
	                    towers.get(j).size() > bestSeq.size()) {
	                    bestSeq = towers.get(j);
	                }
	            }

	            List<Person> newSeq = new ArrayList<>(bestSeq);
	            newSeq.add(people.get(i));
	            towers.add(newSeq);
	        }

	        // Find the longest tower
	        List<Person> longest = new ArrayList<>();
	        for (List<Person> seq : towers) {
	            if (seq.size() > longest.size()) {
	                longest = seq;
	            }
	        }

	        return longest;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of people: ");
	        int n = sc.nextInt();

	        List<Person> people = new ArrayList<>();
	        System.out.println("Enter height and weight for each person:");

	        for (int i = 0; i < n; i++) {
	            int h = sc.nextInt();
	            int w = sc.nextInt();
	            people.add(new Person(h, w));
	        }

	        List<Person> result = longestTower(people);

	        System.out.println("\nThe longest tower is length " + result.size());
	        System.out.println("and includes from top to bottom:");
	        for (Person p : result) {
	            System.out.println(p);
	        }

	        sc.close();
	    }
	

}
