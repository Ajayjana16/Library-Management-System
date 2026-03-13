package util;

public class ISBNValidator {

    public static boolean isValidISBN(String isbn){

        if(isbn == null)
            return false;

        isbn = isbn.replace("-", "").replace(" ", "");

        if(isbn.length() == 10)
            return isValidISBN10(isbn);

        if(isbn.length() == 13)
            return isValidISBN13(isbn);

        return false;
    }

    private static boolean isValidISBN10(String isbn){

        int sum = 0;

        for(int i = 0; i < 9; i++){

            char c = isbn.charAt(i);

            if(!Character.isDigit(c))
                return false;

            sum += (c - '0') * (10 - i);
        }

        char last = isbn.charAt(9);

        if(last == 'X')
            sum += 10;

        else if(Character.isDigit(last))
            sum += last - '0';

        else
            return false;

        return sum % 11 == 0;
    }

    private static boolean isValidISBN13(String isbn){

        int sum = 0;

        for(int i = 0; i < 12; i++){

            char c = isbn.charAt(i);

            if(!Character.isDigit(c))
                return false;

            int digit = c - '0';

            if(i % 2 == 0)
                sum += digit;
            else
                sum += digit * 3;
        }

        int check = (10 - (sum % 10)) % 10;

        return check == (isbn.charAt(12) - '0');
    }
}