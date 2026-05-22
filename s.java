public class s {
    public String reverseString(String str){
    
       if(str.isEmpty()){
          return str;
       } else {
          return reverseString(str.substring(1))+str.charAt(0);
       }
    }
    public static void main(String[] args) {
       s obj = new s();
       String result = obj.reverseString("Tutorialspoint");
       System.out.println(result);
    }
 }
 