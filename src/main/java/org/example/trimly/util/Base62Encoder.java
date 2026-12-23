package org.example.trimly.util;

public class Base62Encoder {

    private static final String CHARACTERS =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private static final int BASE = 62;

    private Base62Encoder() {
        // Prevent object creation
    }

    public static String encode(long id){
        if (id < 0) {
            throw new IllegalArgumentException(
                    "Number cannot be negative"
            );
        }

        if (id == 0) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        while (id > 0){
            int remainder = (int) (id % BASE);
            sb.append(CHARACTERS.charAt(remainder));
            id = id / BASE;

        }

        return sb.reverse().toString();

    }


}
