import java.lang.Character;

class SqueakyClean {
    static String clean(String identifier) {
        // String cleanCode;
        // cleanCode = identifier.replace(' ', '_');
        // return cleanCode;
        
        StringBuilder builder = new StringBuilder();
        char[] identifierArray = identifier.toCharArray();
        boolean isAfterDash = false;
        
        for(char c: identifierArray) {
            
            c = Character.isWhitespace(c) ? '_' : c ;
            
            if (c == '-') {
                isAfterDash = true;
            }

            if(isAfterDash && c != '-') {
                c = Character.toUpperCase(c);
                isAfterDash = false;   
            }

            if(Character.isDigit(c)) {
                switch(c) {
                  case '4':
                    c = 'a';
                    break;
                  case '3':
                    c = 'e';
                    break;
                  case '0':
                    c = 'o';
                    break;
                  case '1':
                    c = 'l';
                    break;
                  case '7':
                    c = 't';
                    break;
                }
            }

            if(Character.isLetter(c) || (c == '_')) {
             builder.append(c);
            }
        
        }
        return builder.toString();
    }
}
