// Custom exception class
public class BinaryFormatException extends Exception {
    public BinaryFormatException(String message) {
        super(message);
    }
}

// Method that converts binary string to decimal
public static int bin2Dec(String binaryString) throws BinaryFormatException {
    // Validate input
    for (int i = 0; i < binaryString.length(); i++) {
        char ch = binaryString.charAt(i);
        if (ch != '0' && ch != '1') {
            throw new BinaryFormatException("Invalid binary string: " + binaryString);
        }
    }

    // Convert to decimal
    int decimalValue = 0;
    for (int i = 0; i < binaryString.length(); i++) {
        decimalValue = decimalValue * 2 + (binaryString.charAt(i) - '0');
    }
    return decimalValue;
}

