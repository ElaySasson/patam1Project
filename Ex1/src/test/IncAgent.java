package test;

import test.TopicManagerSingleton.TopicManager;

public class IncAgent implements Agent{

    private double x;
    private Topic t1, t2;
    public IncAgent(String[] subs, String[] pubs){
        x = 0;
        TopicManager tm = TopicManagerSingleton.get();
        t1 = tm.getTopic(subs[0]);
        t1.subscribe(this);
        t2 = tm.getTopic(pubs[0]);
    }

    @Override
    public String getName(){
        return "IncAgent";
    }

    @Override
    public void reset(){
        x = 0;
    }

    @Override
    public void callback(String topic, Message msg){
        if(topic.equals(t1.name)){
            x = msg.asDouble + 1;
            t2.publish(new Message(x));
            t2.addPublisher(this);
        }
    }

    @Override
    public void close(){
        reset();
        t2.removePublisher(this);
        t1.unsubscribe(this);
    }

    
}
