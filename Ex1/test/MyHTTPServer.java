package test;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class MyHTTPServer extends Thread implements HTTPServer{
int port;
boolean stop;
HashMap<String, Servlet> getServletUris;
HashMap<String, Servlet> postServletUris;
HashMap<String, Servlet> deleteServletUris;
ExecutorService tp;
public MyHTTPServer(int port,int nThreads)
{
this.port = port;
this.stop = false;
this.deleteServletUris = new HashMap<>();
this.getServletUris = new HashMap<>();
this.postServletUris = new HashMap<>();
tp = Executors.newFixedThreadPool(nThreads);
}
public void addServlet(String httpCommanmd, String uri, Servlet s)
{
if(httpCommanmd.equals("GET")){
getServletUris.put(uri,s);
}
if(httpCommanmd.equals("POST")){
postServletUris.put(uri,s);
}
if(httpCommanmd.equals("DELETE")){
deleteServletUris.put(uri,s);
}
}
public void removeServlet(String httpCommanmd, String uri)
{
if(httpCommanmd.equals("GET")){
getServletUris.remove(uri);
}
if(httpCommanmd.equals("POST")){
postServletUris.remove(uri);
}
if(httpCommanmd.equals("DELETE")){
deleteServletUris.remove(uri);
}
}
private void myrun() {
try (ServerSocket server = new ServerSocket(port)) {
server.setSoTimeout(1000);
while (!stop) {
try {
Socket client = server.accept();
tp.execute(() -> handleClient(client));
} catch (SocketTimeoutException ste) {
continue;
}
}
} catch (Exception ignored) {
}
}

@Override
public void start(){
    new Thread(()->myrun()).start();
}
private void handleClient(Socket client) {
try (BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
OutputStream out = client.getOutputStream()) {
RequestParser.RequestInfo ri = RequestParser.parseRequest(in);
String command = ri.getHttpCommand();
String uri = ri.getUri();
Servlet s = getServlet(command, uri);
if (s != null) {
ByteArrayOutputStream responseStream = new ByteArrayOutputStream();
s.handle(ri, responseStream);
// Construct proper HTTP response
String responseBody = responseStream.toString();
String response = "HTTP/1.1 200 OK\r\n" +
"Content-Type: text/html\r\n" +
"Content-Length: " + responseBody.length() + "\r\n" +
"\r\n" +
responseBody;
out.write(response.getBytes());
} else {
String notFoundResponse = "HTTP/1.1 404 Not Found\r\n" +
"Content-Type: text/html\r\n" +
"Content-Length: 13\r\n" +
"\r\n" +
"404 Not Found";
out.write(notFoundResponse.getBytes());
}
} catch (IOException ignored) {
}
}
public void close()
{
stop = true;
tp.shutdown();
}
private Servlet getServlet(String httpCommand, String uri)
{
/*
if command is delete/post/get
go to the correct hashmap
build key here
return hashmap.get(uri)
*/
// if(httpCommand.equals("GET")){
// return getServletUris.get(uri);
// }
// if(httpCommand.equals("POST")){
// return postServletUris.get(uri);
// }
// if(httpCommand.equals("DELETE")){
// return deleteServletUris.get(uri);
// }
// else
// {
// return null;
// }
int questionMarkIndex = uri.indexOf('?');
if (questionMarkIndex != -1) {
uri = uri.substring(0, questionMarkIndex);
}
if (httpCommand.equals("GET")) {
return getServletUris.get(uri);
}
if (httpCommand.equals("POST")) {
return postServletUris.get(uri);
}
if (httpCommand.equals("DELETE")) {
return deleteServletUris.get(uri);
}
return null;
}}