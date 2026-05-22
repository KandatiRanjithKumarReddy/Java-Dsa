// public class swandtp{
//     public static void main(String[] args){
//         int arr [] = {5,9,1,8,7};
//         for(int startindex = 0;startindex<arr.length;startindex++){
//             for(int endindex = startindex;endindex<arr.length;endindex++){
//                 int sum =0;
//                 for(int k=startindex;k<=endindex;k++){
//                     System.out.print(arr[k]+" ");
//                     sum = sum + arr[k];
//                 }
//                 System.out.println(":-sum  "+sum);
//                 System.out.println();
//             }

//         }

        // String arr = "Java";
        // for(int startindex = 0;startindex<arr.length();startindex++){
        //     for(int endindex = startindex;endindex<arr.length();endindex++){
        //         System.out.println(arr.substring(startindex,endindex+1)+"   ");
        //     }

        // }

        //sum of elements in array: 
        // int sum =0;
        // for(int num = 0;num<arr.length;num++){
        //     sum = sum + arr[num];
        // }
        // System.out.println(sum);

        // reverse the array :
        // int arr [] = {1,2,3,4,5};
        // int i=0;
        // int j=arr.length - 1; 
        // while(i<j){
        //     int temp = arr[i];
        //     arr[i] = arr[j];
        //     arr[j] = temp;
        //     i++;
        //     j--;
        // }
        // for(int k=0;k<arr.length;k++){
        //     System.out.print(arr[k]+" ");
        // }

//     }
// }

// ******diffcult + logic important (max subarray -> sum(brute force approach)) *****

// for array :-

// public class swandtp {
// 	public static void main(String args[]) {
// 		// Your code goes here
// 		int [] arr = {5,9,1,8,7};
// 		int n = arr.length; 
// 		int sb = 3;
// 		int ans =0;
// 		for(int i=0;i<n-sb+1;i++){
// 			int j = i+sb-1;
// 			int temp = 0;
// 			for(int k=i;k<=j;k++){
// 				temp = temp + arr[k];
				
// 			}
// 			ans = Math.max(ans,temp);
// 		}
// 		System.out.println(ans);
// 	}
// } ------------------->****optimal approach in interview bit(snippets)*****

//  for string to ascii valies sum ****:

// public class swandtp {  
//     public static void main(String[] args) {
//         String name = "java";
//         int n = name.length();
//         int sl = 3;
//         int max = 0;
//         for(int i=0;i<n-sl+1;i++){
//             int ans = 0;
//             for(int j=i;j<sl-i;j++){
//                 int a = name.charAt(j);
//                 ans += a;
//             }
//             max = Math.max(ans,max);
//         }
//         System.out.println(max);
//     }
// }

// public class swandtp{
//     public static void main(String[] args) {
//         int arr [] = {1,2,3,4,5,6};
//         for(int i = arr.length-1;i>=0;i--){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }
