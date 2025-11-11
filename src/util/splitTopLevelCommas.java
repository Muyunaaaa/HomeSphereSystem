package util;

import java.util.ArrayList;
import java.util.List;

public class splitTopLevelCommas {
    public static List<String> splitTopLevelCommas(String input) {
        List<String> result = new ArrayList<>();
        int braceLevel = 0;
        int start = 0;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == '{' || c == '[') braceLevel++;
            else if (c == '}' || c == ']') braceLevel--;
            else if (c == ',' && braceLevel == 0) {
                result.add(input.substring(start, i).trim());
                start = i + 1;
            }
        }
        result.add(input.substring(start).trim());
        return result;
    }
}
