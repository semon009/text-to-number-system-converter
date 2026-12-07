package Number_Converter;

public abstract class NumberSystem {
    private String text;

    public NumberSystem(String text) {
        setText(text);
    }

    public void setText(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("text is empty");
        }
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public int getTotalBits() {
        return text.length() * 8;
    }

    public int getTotalBytes() {
        return text.length();
    }

    public int getDigitCount() {
        String result = convert();
        int digits = 0;
        for (int i = 0; i < result.length(); i++) {
            if (result.charAt(i) != ' ') {
                digits++;
            }
        }
        return digits;
    }

    public void displayCompact() {
        System.out.println(getSystemName() + " (base " + getBase() + ") | " + getDigitCount() + " digits -> " + convert());
    }

    public String getFormattedLine() {
        return "text: " + text + " (" + getTotalBits() + " bits | " + getTotalBytes() + " bytes) | " + getSystemName() + " (base " + getBase() + ") | " + getDigitCount() + " digits -> " + convert();
    }

    public abstract String getSystemName();
    public abstract int getBase();
    public abstract String convert();
}