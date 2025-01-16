package test;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
public class RequestParser {

    public static RequestInfo parseRequest(BufferedReader reader) throws IOException {        
		try {
            String[] line = reader.readLine().split(" ");
            String httpCommand = line[0];
            String uri = line[1];

            String[] uriSegementsHelper = uri.split("/");
            String[] uriSegments = new String[2];

            String[] helpParams = uriSegementsHelper[2].split("\\?");
            
            uriSegments[0] = uriSegementsHelper[1];
            uriSegments[1] = helpParams[0];
            Map<String, String> parameters = new HashMap<>();
            String[] helpParams2 = helpParams[1].split(" ");
            parameters.put(helpParams2[0].split("&")[0].split("=")[0], helpParams2[0].split("&")[0].split("=")[1]);
            parameters.put(helpParams2[0].split("&")[1].split("=")[0], helpParams2[0].split("&")[1].split("=")[1]);

            String l = null;
            for(int i = 0; i < 4; ++i){
                l = reader.readLine();
            }

            parameters.put(l.split("=")[0], l.split("=")[1]);

            for(int i = 0;i < 2; ++i){
                l = reader.readLine();
            }
            StringBuilder sb = new StringBuilder(l);
            sb.append('\n');
            byte[] content = sb.toString().getBytes();
            
            return new RequestInfo(httpCommand, uri, uriSegments, parameters, content);
        } catch (IOException e) {
        }
        
        return null;
    }
	
	// RequestInfo given internal class
    public static class RequestInfo {
        private final String httpCommand;
        private final String uri;
        private final String[] uriSegments;
        private final Map<String, String> parameters;
        private final byte[] content;

        public RequestInfo(String httpCommand, String uri, String[] uriSegments, Map<String, String> parameters, byte[] content) {
            this.httpCommand = httpCommand;
            this.uri = uri;
            this.uriSegments = uriSegments;
            this.parameters = parameters;
            this.content = content;
        }

        public String getHttpCommand() {
            return httpCommand;
        }

        public String getUri() {
            return uri;
        }

        public String[] getUriSegments() {
            return uriSegments;
        }

        public Map<String, String> getParameters() {
            return parameters;
        }

        public byte[] getContent() {
            return content;
        }
    }
}
