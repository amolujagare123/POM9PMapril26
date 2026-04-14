package util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;

public class Conversion {

    public static String getCountry(String shortCountry)
    {
        LinkedHashMap<String, String> lhm = new LinkedHashMap<>();

        lhm.put("IN", "India");
        lhm.put("US", "United States");
        lhm.put("UK", "United Kingdom");
        lhm.put("CA", "Canada");
        lhm.put("AU", "Australia");
        lhm.put("DE", "Germany");
        lhm.put("FR", "France");
        lhm.put("ES", "Spain");
        lhm.put("IT", "Italy");
        lhm.put("CN", "China");
        lhm.put("JP", "Japan");
        lhm.put("KR", "South Korea");
        lhm.put("BR", "Brazil");
        lhm.put("RU", "Russia");
        lhm.put("ZA", "South Africa");
        lhm.put("MX", "Mexico");
        lhm.put("SG", "Singapore");
        lhm.put("AE", "United Arab Emirates");
        lhm.put("SA", "Saudi Arabia");
        lhm.put("NG", "Nigeria");

        return lhm.get(shortCountry);
    }

    public static String getGender(String genderID)
    {
        LinkedHashMap<String, String> lhm = new LinkedHashMap<>();
        lhm.put("0","Male");
        lhm.put("1","Female");
        lhm.put("2","Other");

        return lhm.get(genderID);
    }

    // expected /excel date format : dd-MMM-yyyy
    public static String dateConversion(String dbDate) throws ParseException // yyyy-MM-dd
    {
        Date date = new SimpleDateFormat("yyyy-MM-dd").parse(dbDate);

        return  new SimpleDateFormat("dd-MMM-yyyy").format(date);
    }
}
