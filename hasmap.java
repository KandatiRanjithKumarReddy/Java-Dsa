import java.util.HashMap;
public class hasmap{
    public static void main(String[] args) {
        // HashMap<Integer,Integer> map = new HashMap<>();
        // int arr [] = {1,5,8,0,1,8,1,5,1};
        // for(int i=0;i<arr.length;i++){
        //     int n = arr[i];
        //     if(map.containsKey(n)){
        //         int temp = map.get(n);
        //         map.put(n,temp+1);
        //     }
        //     else{
        //         map.put(n,1);
        //     }
        // }
        // for(int numbers : map.keySet()){
        //     System.out.println(numbers+"->"+map.get(numbers));
        // }
        HashMap<String,Integer> list = new HashMap<>();
        String arr[] = {"hello","bob","hello","bob","code"};
        for(int i=0;i<arr.length;i++){
            String var = arr[i];
            if(list.containsKey(var)){
                int  temp = list.get(var);
                list.put(var,temp+1);
            }
            else{
                list.put(var, 1);
            }
            list.put(var,list.getOrDefault(var,0)+1);  //simplify the if,else condition
        }
        for(String count : list.keySet()){
            System.out.println(count+" "+"->"+" "+list.get(count));
        }
    }
}
// number of good pairs in O(n) time complexity.
// class Solution {
//     public int numIdenticalPairs(int[] nums) {
//         int ans =0;
//         HashMap<Integer,Integer> hm = new HashMap<>();
//         for(int i=0;i<nums.length;i++){
//             if(hm.containsKey(nums[i])){
//                 ans = ans + hm.get(nums[i]);
//                 hm.put(nums[i],hm.get(nums[i])+1);
//             }
//             else{
//                 hm.put(nums[i],1);
//             }
//         }
//         return ans;
//     }
// }








//  class Solution {
//     public int numJewelsInStones(String jewels, String stones) {
//         int count =0;
//         for(int i = 0;i<stones.length();i++){
//             for(int j = 0;j<jewels.length();j++){
//                 if(stones.charAt(i)== jewels.charAt(j)){
//                     count++;
//                 }
//             }
//         }
//         return count;
//     }
// }



// class Solution {
//     public int numJewelsInStones(String jewels, String stones) {
//         HashMap<Character,Integer> hm = new HashMap<>();
//         for(int i=0;i<stones.length();i++){
//             char ch = stones.charAt(i);
//             hm.put(ch,hm.getOrDefault(ch,0)+1);
//         }
//         int ans =0;
//         for(int j=0;j<jewels.length();j++){
//             char ch = jewels.charAt(j);
//             if(hm.containsKey(ch)){
//                 ans += hm.get(ch);
//             }
//         }
//         return ans;
//     }
// }