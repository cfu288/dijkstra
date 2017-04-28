package dijkstra.driver;
import java.util.*;
import dijkstra.util.*;
import dijkstra.classes.*;

public class Driver{
	public static void main(String args[]) {
		FileProcessor fp = new FileProcessor();
		fp.openReader("graphAdjMatrix.txt");
		//Create array of array to store adj matrix
		ArrayList<ArrayList<String>> graphAdjMatrix = new ArrayList<ArrayList<String>>();
		//Read in adj matrix and store
		String[] newLine = fp.getStringArray();
		while(newLine != null){
			ArrayList<String> row = new ArrayList<String>(Arrays.asList(newLine));
			graphAdjMatrix.add(row);
			newLine = fp.getStringArray();
		}
		
		//Test, from second row(index 1) get item 3(index 2)
		System.out.format("[1][2]:%s", graphAdjMatrix.get(1).get(2));
        System.out.println("TEST");
	} // end main(...)

} // end public class Driver

