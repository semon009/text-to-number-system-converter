package Number_Converter;

public class OctalNumber extends NumberSystem {
    public OctalNumber(String text) {
        super(text);
    }

    @Override
    public String getSystemName() {
        return "octal";
    }
    
    @Override
    public int getBase() {
        return 8;
    }

    @Override
    public String convert() {
        String result = "";
        String text = getText();
        for (int i = 0; i < text.length(); i++) {
            result += Integer.toOctalString(text.charAt(i));
            if (i < text.length() - 1) {
                result += " ";
            }
        }
        return result;
    }
}