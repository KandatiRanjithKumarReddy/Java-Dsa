// stack = last-in-first-out.
public class customstack {
    private int maxsize;
    private int[] Stackarray;
    private int top;

    public customstack(int size){
        this.maxsize = size;
        this.Stackarray = new int[maxsize];
        this.top = -1;
    }

    public void push(int element){
        if(isFull()){
            System.out.println("stack is full cant push :"+element);
            return;
        }
        else{
            top++;
            Stackarray[top] = element; 
            System.out.println("element pushed : ="+element);
        }
        
    }
    public int pop(){
        if(isEmpty()){
            System.out.println("stackis empty cant pop:");
            return -1;

        }
        int popelement = Stackarray[top];
        top--;
        System.out.println("poped element:"+popelement);
        return popelement;
    }
    public boolean isFull(){
        return top == maxsize-1;
    }
    public boolean isEmpty(){
        return top == -1;
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("the stack is empty.cant' show top.");
            return -1;
        }
        else{
            return Stackarray[top];
        }
    }

    public void printstack (){
        if(isEmpty()){
            System.out.println("the stack is empty");
            return;
        }
        else{
            System.out.println("stack:");
            for(int i = top;i >=0;i--){
                System.out.print(Stackarray[i]+" ");

            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        customstack ranjith = new customstack(5);
        ranjith.push(2);
        ranjith.push(3);
        ranjith.push(4);
        ranjith.push(5);
        ranjith.push(6);
        
        ranjith.pop();
        ranjith.printstack();
    }
}



    

