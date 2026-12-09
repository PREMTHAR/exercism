import java.lang.Character;

class SqueakyClean {
    static String clean(String identifier) {
        StringBuilder builder = new StringBuilder();
        char[] identifierArray = identifier.toCharArray();
        boolean isAfterDash = false;
        
        for(char c: identifierArray) {
            
            if (c == '-') {
                isAfterDash = true;
            }

            c = switch(c) {
                case ' ' -> '_';
                case '4' -> 'a';
                case '3' -> 'e';
                case '0' -> 'o';
                case '1' -> 'l';
                case '7' -> 't';
                default -> c;
            };

            if(isAfterDash && c != '-') {
                c = Character.toUpperCase(c);
                isAfterDash = false;   
            }

            if(Character.isLetter(c) || (c == '_')) {
             builder.append(c);
            }
        
        }
        return builder.toString();
    }
}
