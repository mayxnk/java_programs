class string_methods 
{
    public static void main(String args[])
    {
        String name = "Harry";
        System.out.println(name);

        //Length of String
        System.out.println("Length of string is "+name.length());

        //Convert to lowercase letters
        String lower_string = name.toLowerCase();
        System.out.println("Name string in lowercase :"+lower_string);

        //Convert to uppercase letters
        String name_uppercase = name.toUpperCase();
        System.out.println("Name string in Uppercase : "+name_uppercase);

        //trime space
        String str = "    Mayank    ";
        String newStr = str.trim();
        System.out.println("Non Trimmed String :"+str);
        System.out.println("Trimmed String : "+newStr);

        //Substring method
        System.out.println("Substring of "+name+" is :"+name.substring(3));

        //.substring(int start,int end)->returns a substring from start index to the end index
        //end index is excluded
        System.out.println("Substring : "+name.substring(2,4));

        //Replace Character
        System.out.println("String name after replacing all r characters by p :"+name.replace('r','p'));
        System.out.println(name.replace("r","ier"));

        //Starts with
        System.out.println("String name starts with Ha : "+name.startsWith("Ha"));

        //Ends with
        System.out.println("String Ends with ry :"+name.endsWith("ry"));

        //charAt 
        System.out.println("String name ,character at index 2 is : "+name.charAt(2));

        //index of
        System.out.println("First index of r in name is : "+name.indexOf('r'));
    }
    
}
