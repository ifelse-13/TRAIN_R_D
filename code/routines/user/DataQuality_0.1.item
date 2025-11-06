package routines;

/*
 * user specification: the function's comment should contain keys as follows: 1. write about the function's comment.but
 * it must be before the "{talendTypes}" key.
 * 
 * 2. {talendTypes} 's value must be talend Type, it is required . its value should be one of: String, char | Character,
 * long | Long, int | Integer, boolean | Boolean, byte | Byte, Date, double | Double, float | Float, Object, short |
 * Short
 * 
 * 3. {Category} define a category for the Function. it is required. its value is user-defined .
 * 
 * 4. {param} 's format is: {param} <type>[(<default value or closed list values>)] <name>[ : <comment>]
 * 
 * <type> 's value should be one of: string, int, list, double, object, boolean, long, char, date. <name>'s value is the
 * Function's parameter name. the {param} is optional. so if you the Function without the parameters. the {param} don't
 * added. you can have many parameters for the Function.
 * 
 * 5. {example} gives a example for the Function. it is optional.
 */
public class DataQuality {

    /**
     * replaceSpecialCaracters: 
     *      Enlève les blancs, mets en minuscule et 
     *      remplace tous les caractères spéciaux d'une chaine par un _
     *       
     * {talendTypes} String
     * 
     * {Category} NextDataQuality
     * 
     * {param} string("AéE") input: La chaine de caractères à traiter.
     * 
     * {example} replaceSpecialCaracters("AéE") # A_E.
     */
    public static String replaceSpecialCaracters(String stringToTreat) {
    	String treatedString = null;
    	
        if (stringToTreat != null) {
        	String regex = "[^A-Za-z0-9]";
            treatedString = stringToTreat.trim().toLowerCase();
			treatedString = treatedString.replaceAll(regex, "_");
        }
        return treatedString;
    }
}
