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
    
    public String retCh(int i){
        String[] tmp = { "t","u","v","w","x","y","z" };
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
        ArrayList<Integer> nodeList = new ArrayList<Integer>();

        //add second row to result array
        while(currentRow < graphAdjMatrix.get(0).size()){
            currentRow++;
            step++;
            ArrayList<String> secondRow = new ArrayList<String>(Arrays.asList(Integer.toString(step),retCh(currentNode)));
            results.add(secondRow);
            int currentMin = Integer.MAX_VALUE;
            int currentMinNode = 0;
            //get min of current line
            for(int i = 0; i < graphAdjMatrix.get(0).size(); i++){
                if(i!=startNode) {
                    String valToAdd = graphAdjMatrix.get(currentNode).get(i);
                    System.out.println(valToAdd);
                    if(nodeList.contains(i)){ 
                        results.get(currentRow).add( "+" ); 
                    }
                    else{
                        try {
                            //pick min node
                            if( currentMin > Integer.parseInt(valToAdd) ) {
                                currentMin = Integer.parseInt(valToAdd);
                                currentMinNode = i;
                            }
                            results.get(currentRow).add( valToAdd );
                        } catch (NumberFormatException e){results.get(currentRow).add( "." );}     
                    }

                    //Integer.toString( graphAdjMatrix.get(currentNode).get(i) ) 
                }
            }
            nodeList.add( currentMinNode );
            currentNode = currentMinNode;
            System.out.format("Current min node is %s\n", retCh(currentMinNode));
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
     * */
	//public void setup(bookstoreName bin, CostInterface coin, CfInterface cfin, DurationInterface duin, EffortInterface efin){
    
    //}
   
}
