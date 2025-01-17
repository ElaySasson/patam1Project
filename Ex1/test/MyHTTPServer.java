package test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import test.RequestParser.RequestInfo;



public class MyHTTPServer extends Thread implements HTTPServer{
    
    private final int port;
    private Map<String[], Servlet> servs;
    private boolean stop;
    private ExecutorService threadPool;

    public MyHTTPServer(int port,int nThreads){
        this.port = port;
        servs = new HashMap<>();
        stop = false;
        threadPool = Executors.newFixedThreadPool(nThreads);
    }

    @Override
    public void addServlet(String httpCommanmd, String uri, Servlet s){
        String[] strings = {httpCommanmd, uri};
        if(!servs.containsKey(strings)){
            servs.put(strings, s);
        }

    }

    @Override
    public void removeServlet(String httpCommanmd, String uri){
        String[] strings = {httpCommanmd, uri};
        if(servs.containsKey(strings)){
            servs.remove(strings);
        }
    }

    @Override
    public void run(){
        try{
            ServerSocket theServer = new ServerSocket(port);
            theServer.setSoTimeout(1000);

            while(!stop){
                Socket client = theServer.accept();

                threadPool.submit(this);
                
                RequestInfo req = RequestParser.parseRequest(new BufferedReader(new InputStreamReader(client.getInputStream())));

                String[] strings = {req.getHttpCommand(), req.getUri()};
                Servlet s = servs.get(strings);
                s.handle(req, client.getOutputStream());
                s.close();
            }

        } catch (IOException e){} finally{threadPool.shutdown();}
    }

    @Override
    public void close(){
        stop = true;
    }

    @Override
    public void start(){
        new Thread(()->run()).start();
    }

}
