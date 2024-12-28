package test;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;


public class TopicManagerSingleton{

    public static class TopicManager{
        private static final TopicManager instance = new TopicManager();

        private TopicManager(){
            
        }

        private Map<String, Topic> data = new HashMap<>();
        public Map<String, Topic> getData(){
            return data;
        }
        
        public Topic getTopic(String name){
            if(data.containsKey(name)){
                return data.get(name);
            } else {
                Topic t = new Topic(name);
                data.put(name, t);
                return t;
            }
        }
    
        public  Collection getTopics(){
            return data.values();
        }
    
        public void clear(){
            data.clear();
        }
    }

    public static TopicManager get(){
        return TopicManager.instance;
    }

}
