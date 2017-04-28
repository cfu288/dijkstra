package dijkstra.driver;
import java.util.*;
import dijkstra.util.*;
import dijkstra.classes.*;

public class Driver{
	public static void main(String args[]) {
		//Nodes are not given names, but numbers.
		//Nodes t,u,v,w,x,y,z -> 0,1,2,3,4,5,6 respectively
		int startNode = 4; //start with x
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

		DijkstraAlgoInterface da = new DijkstraAlgo(graphAdjMatrix, startNode);
		da.run();

		System.out.println(da);

		
		//Test, from second row(index 1) get item 3(index 2)
		//System.out.format("[1][2]:%s\n", graphAdjMatrix.get(1).get(2));
        System.out.println("FINISHED");
	} // end main(...)


} // end public class Driver

