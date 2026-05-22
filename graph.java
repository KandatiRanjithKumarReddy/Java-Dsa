// import java.util.*;
// public class graph {
//     public static void main(String[] args) {
//         graphs p = new graphs(3);
//         p.addNode(new Node('A'));
//         p.addNode(new Node('B'));
//         p.addNode(new Node('C'));
        
//         p.addEdge(0,1);
//         p.addEdge(1,2);
//         p.addEdge(2,0);
        
//         p.print();        
//     }
//     public static class graphs{
//         ArrayList<Node> nodes;
//         int matrix [][];
//         graphs(int n){
//             matrix = new int[n][n];
//             nodes = new ArrayList<>();
//         }
//         public void addNode(Node node){
//             nodes.add(node);
//         }
//         public void addEdge(int src,int dest){
//             matrix[src][dest] = 1;
//         }
//         public Boolean checkEdge(int src,int dest){
//             if(matrix[src][dest] == 1){
//                 return true;
//             }
//             else{
//                 return false;
//             }
//         }
//         public void print(){
//             System.out.print("  ");
//             for(Node node : nodes){
//                 System.out.print(node.data+" ");
//             }
//             System.out.println();
//             for(int i=0;i<matrix.length;i++){
//                 System.out.print(nodes.get(i).data+" ");
//                 for(int j=0;j<matrix[i].length;j++){
//                     System.out.print(matrix[i][j]+" ");
//                 }
//                 System.out.println();
//             }
//         }
//     }
//     public static class Node{
//         char data;
//         Node(char data){
//             this.data= data;
//         }
//     } 
// }
import java.util.*;
public class graph{
    public static void main(String[] args) {
        graphs p = new graphs();

        p.addNode(new Node('A'));
        p.addNode(new Node('B'));
        p.addNode(new Node('C'));
       
        p.addEdge(0, 1);
        p.addEdge(1, 2);
        p.addEdge(2, 1);
        p.print();
    }
    public static class graphs {
        ArrayList<LinkedList<Node>> adjList;
        graphs(){
            adjList = new ArrayList<>();

        }
        public void addNode(Node node){
            LinkedList<Node> list = new LinkedList<>();
            list.add(node);
            adjList.add(list);

        }
        public void addEdge(int src,int dest){
            LinkedList<Node> list = adjList.get(src);
            Node destNode = adjList.get(dest).get(0);
            list.add(destNode);
        }
        public Boolean checkEdge(int src,int dest){
            LinkedList<Node> list = adjList.get(src);
            Node destNode = adjList.get(dest).get(0);

            for(Node node : list){
                if(node == destNode){
                    return true;

                }
            }
            return false;
        }
        public  void print(){
            for(LinkedList<Node> currentList : adjList) {
                for(Node node : currentList) {
                    System.out.print(node.data + " -> ");
                }
                System.out.println("null");
            }

        }
    }
    public static class Node{
        char data;
        Node(char data){
            this.data = data;
        }
    }
}
