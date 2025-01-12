package test;

import test.TopicManagerSingleton.TopicManager;

public class PlusAgent implements Agent {
    private Topic t1, t2, t3; 
    private double x, y;      

    public PlusAgent(String[] subs, String[] pubs) {
        x = 0;
        y = 0;
        TopicManager tm = TopicManagerSingleton.get();
        t1 = tm.getTopic(subs[0]); 
        t2 = tm.getTopic(subs[1]); 
        t3 = tm.getTopic(pubs[0]); 

        t1.subscribe(this);  
        t2.subscribe(this);       
        t3.addPublisher(this);    
    }

    @Override
    public String getName() {
        return "PlusAgent";
    }

    @Override
    public void reset() {
        x = 0;
        y = 0;
    }

    @Override
    public void callback(String topic, Message msg) {
        if (topic.equals(t1.name)) {
            x = msg.asDouble; 
        } else if (topic.equals(t2.name)) {
            y = msg.asDouble; 
        }

        if (!Double.isNaN(x) && !Double.isNaN(y)) {
            t3.publish(new Message(x + y));
        }
    }

    @Override
    public void close() {
        reset();                  
        t3.removePublisher(this); 
        t2.unsubscribe(this);    
        t1.unsubscribe(this);     
    }
}
