package test;

import java.util.Date;

public class Message {
    public final byte[] data;
    public final String asText;
    public final double asDouble;
    public final Date date;

    public Message(byte[] odata){
        data = odata;
        asText = new String(odata);

        if(canConvertToDouble(asText)){
            asDouble = Double.parseDouble(asText);
        } else {
            asDouble = Double.NaN;
        }

        date = new Date();
    }

    public Message(String otext){
        this(otext.getBytes());
    }

    public Message(double oval){
        this(Double.toString(oval));
    }

    private boolean canConvertToDouble(String str) {
        try {
            Double.parseDouble(str);
            return true; // Conversion successful
        } catch (NumberFormatException e) {
            return false; // Conversion failed
        }
    }


}
