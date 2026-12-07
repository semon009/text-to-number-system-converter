package Number_Converter;
public class BinaryNumber extends NumberSystem {
    public BinaryNumber(String text) {
        super(text);
    }
    @Override
    public String getSystemName() {
        return "binary";
    }
    @Override
    public int getBase() {
        return 2;
    }
    @Override
    public String convert() {
        String result = "";
        String text = getText();
        for (int i = 0; i < text.length(); i++) {
            String bin = Integer.toBinaryString(text.charAt(i));
            while (bin.length() < 8) { 
                bin = "0" + bin;
            }
            result += bin;
            if (i < text.length() - 1) { 
                result += " ";
            }
        }
        return result;
    }
}