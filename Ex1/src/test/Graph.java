package test;

import java.util.ArrayList;
import java.util.HashMap;

import test.TopicManagerSingleton.TopicManager;

public class Graph extends ArrayList<Node>{
    private Node[] nodes;
    
    public boolean hasCycles() {
        for(Node n : nodes){
            if(n.hasCycles()){
                return true;
            }
        }
        return false;
    }
    public void createFromTopics(){
       TopicManager tm =  TopicManagerSingleton.get();
       HashMap<String, Topic> map;
    }    

    
}
