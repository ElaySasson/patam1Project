package test;

import java.util.ArrayList;
import java.util.Map;
import test.TopicManagerSingleton.TopicManager;

public class Graph extends ArrayList<Node>{
    
    public boolean hasCycles() {
        for(Node n : toArray(new Node[0])){
            if(n.hasCycles()){
                return true;
            }
        }
        return false;
    }
    public void createFromTopics(){
       TopicManager tm =  TopicManagerSingleton.get();
       Map<String, Topic> map = tm.getData();
       StringBuilder sb = null;
       Node n = null, na = null;
       Topic t = null;

       for(Map.Entry<String, Topic> e : map.entrySet()){
        sb = new StringBuilder(e.getKey());
        sb.insert(0, 'T');

        n = new Node(sb.toString());
        t = e.getValue();

        for(Agent a : t.getSubs()){
            sb = new StringBuilder(a.getName());
            sb.insert(0, 'A');

            na = new Node(sb.toString());
            na.addEdge(n);

            
            n.addEdge(na);
            
            add(na);
        }
        add(n);
       }
    }    

    
}
