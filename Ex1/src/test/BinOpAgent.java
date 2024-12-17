package test;

import java.util.function.BinaryOperator;

public class BinOpAgent implements Agent{

    private String name;
    private Topic t1, t2, t3;
    private BinaryOperator b;

    public BinOpAgent(String name, String firstTopic, String secondTopic, String out, BinaryOperator b) {
        this.name = new String(name);
        t1 = new Topic(firstTopic);
        t2 = new Topic(secondTopic);
        t3 = new Topic(out);
        t1.subscribe(this);
        t2.subscribe(this);
        this.b = b;
        
    }

    public void callback(String topic, Message msg){
        b.apply(topic, msg);
    }
    public void reset(){
       
    }
    public String getName(){
        return name;
    }

    public void close(){

    }
    
}
