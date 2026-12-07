package Number_Converter;

public class HexNumber extends NumberSystem {
    public HexNumber(String text) {
        super(text);
    }

    @Override
    public String getSystemName() {
        return "hexadecimal";
    }

    @Override
    public int getBase() {
        return 16;
    }

    @Override
    public String convert() {
        String result = "";
        String text = getText();
        for (int i = 0; i < text.length(); i++) {
            result += Integer.toHexString(text.charAt(i)).toUpperCase();
            if (i < text.length() - 1) {
                result += " ";
            }
        }
        return result;
    }
}