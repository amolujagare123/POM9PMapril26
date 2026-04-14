package util;

import org.openqa.selenium.WebElement;

public class UIUtil {


    public static boolean checkVisibility(WebElement element)
    {

        boolean result = false;
        try {
            result = element.isDisplayed(); // true
        }
        catch (Exception e)
        {

        }

        return  result;
    }


    public static boolean checkEnability(WebElement element)
    {

        boolean result = false;
        try {
            result = element.isEnabled(); // true
        }
        catch (Exception e)
        {

        }

        return  result;
    }

    public static String  checkSpelling(WebElement element)
    {

        String result = "";
        try {
            result = element.getText(); // true
        }
        catch (Exception e)
        {

        }

        return  result;
    }

    public static String  checkWatermark(WebElement element)
    {

        String result = "";
        try {
            result = element.getAttribute("placeholder"); // true
        }
        catch (Exception e)
        {

        }

        return  result;
    }

    public static String  checkStyle(WebElement element,String style)
    {

        String result = "";
        try {
            result = element.getCssValue(style); // true
        }
        catch (Exception e)
        {

        }

        return  result;
    }


}
