public class strings_01
{
    public static void main(String[] args) 
    {
        String s1 = "Vikas ";
        String s2;
        String s3 = new String("Singh");
        String s4 = new String(s1);
        System.out.println("equals result - "+s1.equals(s4)); //-> true - content is same
        System.out.println("== result - "+s1 == s4);//-> false - because memory location is different,content is same
        s2 = s1 + s3;
        System.out.println(s2);

        //StringBuffer -> It is mutable
        StringBuffer s = new StringBuffer("GeeksforGeeks");
        s.append("S");
        System.out.println(s);
        System.out.println("Size - "+s.length());

        String a1 = "TAT";
        String a2 = "TAT";
        String a3 = new String("TAT");
        String a4 = new String("TAT");
        String a5;
        a5 = a4;
        System.out.println(a1==a2);
        System.out.println(a1.equals(a3));
        System.out.println(a3==a4);
        System.out.println(a5 == a4);
    }
}

// import java.util.*;
// class BOOK{
//     int id;
//     String name;
//     BOOK(int id,String name){
//         this.id=id;
//         this.name=name;
//     }
// }

// /**
//  * strings_01
//  */
// public class strings_01 {

//     public static void main(String[] args) 
//     {
//         BOOK obj1=new BOOK(89,"what the hel.");
//         BOOK obj2=new BOOK(589,"what the hell.");

//         HashMap<Integer,BOOK> bookset= new HashMap<Integer, BOOK>();

//         bookset.put(78, obj1);
//         bookset.put(77, obj2);

//         for(Map.Entry<Integer, BOOK> entry:bookset.entrySet())
//         {
//             int key = entry.getKey();
//             // System.out.println(entry.getValue().id+" "+key);
//             BOOK value= entry.getValue();
//             System.out.println(key+ " "+ value.id);
//         }

//     }
// }