package hashmap;

import java.util.*;

public class basic {
    static void hashMapMethod(){
        //syntax
        Map<String,Integer> mp=new HashMap<>();      //ham ne Map ka object ni banaya qki woh ek interface hai aur object only class ka banta hai
        // adding element
        mp.put("amzad",20);
        mp.put("sajid",21);
        mp.put("danish",19);
        mp.put("azam",21);
        mp.put("siraj",21);
        // gettimg value of key using the hashmap;

//        System.out.println(mp.get("amzad"));          //return 20
//        System.out.println(mp.get("Honey Singh"));//return null if not presnt
        //  uodating element of this key value pair

        mp.put("amzad",34);
//        System.out.println(mp.get("amzad"));

//        System.out.println(mp.remove("amzad"));            //return also a existing value
//        System.out.println(mp.containsKey("sajid"));           // key mein ye value present hai ya nhi
//        System.out.println(mp.containsValue(210));             // if value presnt in then return true
        mp.putIfAbsent("sajid",27);
        System.out.println(mp.get("sajid"));                  //return 21 hi karega qki abhi sajid presnt hai nhi hota toh toh 27 return karta
        System.out.println(mp.entrySet());
        System.out.println(mp.keySet());
        System.out.println(mp.values());
    }
    public static void main(String[] args) {
        hashMapMethod();
    }
}
