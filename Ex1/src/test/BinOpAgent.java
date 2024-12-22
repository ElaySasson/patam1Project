package test;

import java.util.function.BinaryOperator;

public class BinOpAgent implements Agent{

    private Node n;
    private Topic t1, t2, t3;
    private BinaryOperator<Double> b;
    private Double v1 = null, v2 = null;

    public BinOpAgent(String name, String firstTopic, String secondTopic, String out, BinaryOperator<Double> b) {
        n = new Node(name);
        t1 = new Topic(firstTopic);
        t2 = new Topic(secondTopic);
        t3 = new Topic(out);
        t1.subscribe(this);
        t2.subscribe(this);
        t3.subscribe(this);
        this.b = b;
        Message m = n.getMessage();
        if(m.asDouble != Double.NaN){
            t1.publish(m);
            t1.addPublisher(this);
            t2.publish(m);
            t2.addPublisher(this);
        }
    }

    @Override
    public void callback(String topic, Message msg){
        if(topic.equals(t1.name)){
            v1 = msg.asDouble;
        } else if(topic.equals(t2.name)){
            v2 = msg.asDouble;
        } else if(topic.equals(t3.name)){
            return;
        }
        if(v1 != null && v2 != null){
            double res = b.apply(v1, v2);
            t3.publish(new Message(res));
            t3.addPublisher(this);
        }
    }
    @Override
    public void reset(){
       n = new Node("0");
       t1 = new Topic("0");
       t2 = new Topic("0");
       t3 = new Topic("0");
       v1 = null;
       v2 = null;
    }
    @Override
    public String getName(){
        return n.getName();
    }

    @Override
    public void close(){
        t1.unsubscribe(this);
        t2.unsubscribe(this);
        t3.unsubscribe(this);
        t1.removePublisher(this);
        t2.removePublisher(this);
        t3.removePublisher(this);
    }
    
}
