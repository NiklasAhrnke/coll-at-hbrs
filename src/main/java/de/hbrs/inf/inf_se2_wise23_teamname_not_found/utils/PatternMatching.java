package de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils;

import java.util.regex.Pattern;

public class PatternMatching {
    public static boolean checkPattern(String regex, String string) {
        Pattern pattern = Pattern.compile(regex);
        if(!pattern.matcher(string).matches()) {
            return false;
        }
        return true;
    }
}
