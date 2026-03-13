package service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class BookAPIService {

    public static String[] getBookDetails(String isbn) {

        try {

            String api =
            "https://openlibrary.org/api/books?bibkeys=ISBN:" +
            isbn + "&format=json&jscmd=data";

            URL url = new URL(api);
            URLConnection conn = url.openConnection();

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(conn.getInputStream(),"UTF-8")
                    );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            String json = response.toString();

            if(!json.contains("title"))
                return null;

            String title = "Unknown";
            String author = "Unknown";

            try {
                String[] t = json.split("\"title\":");
                if(t.length > 1)
                    title = decodeUnicode(t[1].split("\"")[1]);
            } catch(Exception ignored){}

            try {
                String[] a = json.split("\"name\":");
                if(a.length > 1)
                    author = decodeUnicode(a[1].split("\"")[1]);
            } catch(Exception ignored){}

            return new String[]{title, author};

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    
    private static String decodeUnicode(String text) {

        StringBuilder out = new StringBuilder();

        for (int i = 0; i < text.length(); ) {

            if (text.charAt(i) == '\\' && i + 5 < text.length() && text.charAt(i+1) == 'u') {

                String hex = text.substring(i+2, i+6);
                out.append((char) Integer.parseInt(hex, 16));
                i += 6;

            } else {

                out.append(text.charAt(i));
                i++;
            }
        }

        return out.toString();
    }
}