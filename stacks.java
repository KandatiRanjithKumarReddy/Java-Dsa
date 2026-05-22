import java.util.Stack;
public class stacks {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1100);
        stack.push(4);
        stack.push(9);
        stack.push(10);
        stack.push(9);

        

        for(int i=0;i<stack.size();i++){
            System.out.println(stack.get(i));
        }
        int max = Integer.MIN_VALUE;
        for(int num : stack){
            if(num  > max){
                max = num;
            }
        }
        System.out.println("max ="+max);

        int min = Integer.MAX_VALUE;
        for(int nun : stack){
            if(nun < min){
                min = nun;
            }
        }
        System.out.println("min = "+min);
    }
}