package dijkstra.classes;

import java.util.*;


public class DijkstraAlgo implements DijkstraAlgoInterface{

    private ArrayList<ArrayList<String>> graphAdjMatrix;
    private ArrayList<ArrayList<String>> results;
    private int startNode;
    
    /**
     *  Constructor
     * */
    public DijkstraAlgo(ArrayList<ArrayList<String>> graphAdjMatrixIn, int startNodeIn){
	    graphAdjMatrix = graphAdjMatrixIn;
        //Create array of array to store results
        //[0] = step, [1] = list of nodes [2...len(row-1)]
        results = new ArrayList<ArrayList<String>>();
        startNode = startNodeIn;
    }
    
    
    public void run(){
        //set up results
        ArrayList<String> firstRow = new ArrayList<String>(Arrays.asList("STEP","N'"));
        results.add(firstRow);
        for(int i = 0; i < graphAdjMatrix.get(0).size(); i++){
            if(i!=startNode) results.get(0).add("D(" + i + ")");
        }

    }

    public String toString(){
        String res = "";
        for (int i = 0; i < results.size(); i++){
            for (int j = 0; j < results.get(i).size(); j++){
                res += results.get(i).get(j);
                res += "\t";
            }
            res += "\n";
        }
        return res;
    }
    /**
     *  setup - assigns private variables and passes proper values to co, cf, duin, and ef
     * */
	//public void setup(bookstoreName bin, CostInterface coin, CfInterface cfin, DurationInterface duin, EffortInterface efin){
    
    //}
   
}
