import java.util.Map;
import java.util.HashMap;

public class DialingCodes {

    Map<Integer, String> dictionary = new HashMap<>();

    //return empty map
    public Map<Integer, String> getCodes() {
        return dictionary;
    }

    //add entires to the map dictionaary
    public void setDialingCode(Integer code, String country) {
        dictionary.put(code, country);
    }

    //lookup fo dialing code country - it takes code as input and expects country as a output 
    public String getCountry(Integer code) {
        return dictionary.get(code);
    }

    //add entries to the map dictionary without allowing duplicates
    public void addNewDialingCode(Integer code, String country) {
        if(!dictionary.containsKey(code) && !dictionary.containsValue(country)) {
            dictionary.put(code, country);
        }
    }

    //find code(key) based on the country(value)
    public Integer findDialingCode(String country) {
        for(Map.Entry<Integer, String> entry : dictionary.entrySet()) {
            if(entry.getValue() == country) {
                return entry.getKey();
            }
        }
        return null;
    }

    //update the code 
    public void updateCountryDialingCode(Integer code, String country) {
    if(dictionary.containsValue(country)) {        
        for(Map.Entry<Integer, String> entry : dictionary.entrySet()) {
                if(entry.getValue() == country) {
                    dictionary.remove(entry.getKey());
                    dictionary.put(code, country);
                }
            }
    }
    
    }
}
