package util;

import exception.SystemException;

/**
 *
 * @author Nguyen Van
 */
public class Validation {

    private Validation() {
    }

    // Kiểm tra số nguyên trong chuỗi, ném ngoại lệ nếu không hợp lệ
    public static int checkInputInt(String input, int min, int max) throws SystemException {
        try {
            int value = Integer.parseInt(input.trim());
            if (value < min || value > max) {
                throw new SystemException("mm");
            } else {
                return value;
            }
        } catch (NumberFormatException e) {
            throw new SystemException("aa");
        }
    }

    // Kiểm tra chuỗi có rỗng không, ném ngoại lệ nếu rỗng
    public static String checkInputString(String input) throws SystemException {
        if (input == null || input.trim().isEmpty()) {
            throw new SystemException("cc");
        }
        return input;
    }
    // Kiểm tra chuỗi có rỗng không, ném ngoại lệ nếu rỗng

    public static double checkArea(String input) throws SystemException {
        try {
            double result = Double.parseDouble(input.trim());
            if (result <= 0) {
                throw new SystemException("sai");
            }
            return result;
        } catch (Exception e) {
            throw new SystemException("sai111");
        }

    }

}
