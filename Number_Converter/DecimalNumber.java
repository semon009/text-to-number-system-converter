package Number_Converter;

public class DecimalNumber extends NumberSystem {
    public DecimalNumber(String text) {
        super(text);
    }

    @Override
    public String getSystemName() {
        return "decimal";
    }

    @Override
    public int getBase() {
        return 10;
    }

    @Override
    public String convert() {
        String result = "";
        String text = getText();
        for (int i = 0; i < text.length(); i++) {
            result += (int) text.charAt(i);
            if (i < text.length() - 1) {
                result += " ";
            }
        }
        return result;
    }
}