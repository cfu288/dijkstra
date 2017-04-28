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
    
    public char retCh(int i){
        char[] tmp = { 't','u','v','w','x','y','z' };
        return tmp[i];
    }
    
    public void run(){
        int currentRow = 0;
        //set up results, first row sets up headers for print
        ArrayList<String> firstRow = new ArrayList<String>(Arrays.asList("ST","N'"));
        results.add(firstRow);
        for(int i = 0; i < graphAdjMatrix.get(0).size(); i++){
            if(i!=startNode) results.get(currentRow).add("D(" + retCh(i) + ")");
        }

        int step = 0;
        int currentNode = startNode;
        currentRow++;
        //add second row to result array
        ArrayList<String> secondRow = new ArrayList<String>(Arrays.asList(Integer.toString(step),Integer.toString(currentNode)));
        results.add(secondRow);
        int currentMin = Integer.MAX_VALUE;
        int currentMinNode = 0;
        for(int i = 0; i < graphAdjMatrix.get(0).size(); i++){
            if(i!=startNode) {
                String valToAdd = graphAdjMatrix.get(currentNode).get(i);
                try {
                    if( currentMin > Integer.parseInt(valToAdd) ) {
                        currentMin = Integer.parseInt(valToAdd);
                        currentMinNode = i;
                    }
                } catch (NumberFormatException e){}
                results.get(currentRow).add( valToAdd );
                //Integer.toString( graphAdjMatrix.get(currentNode).get(i) ) 
            }
        }
        System.out.format("Current min node is %c\n", retCh(currentMinNode));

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
     * */
	//public void setup(bookstoreName bin, CostInterface coin, CfInterface cfin, DurationInterface duin, EffortInterface efin){
    
    //}
   
}
