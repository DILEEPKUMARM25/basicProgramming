package DSA_IP.Graph;

import java.util.ArrayList;

class Node {
	public String value;
	public int no;

	public Node(String value, int no) {
		super();
		this.value = value;
		this.no = no;
	}
	public String getValue() {
		return value;
	}

	public int getNo() {
		return no;
	}
}



class Graph {
	
	
	ArrayList<Node> a1 = new ArrayList<Node>();
	int[][] adjacentMatrix;

	public Graph(ArrayList<Node> a1) {

		this.a1 = a1;
		adjacentMatrix = new int[a1.size()][a1.size()];
	}

	public void addUndirectedGraph(int i, int j) {
		adjacentMatrix[j][i] = adjacentMatrix[i][j] = 1;
	}

	public void print() {
		for (int i = 0; i < a1.size(); i++) {
			System.out.print(" " + a1.get(i).getValue());
		}
		System.out.println();
		for (int i = 0; i < a1.size(); i++) {
			System.out.print(a1.get(i).getValue());
			for (int j : adjacentMatrix[i]) {
				System.out.print(" " + j);
			}
			System.out.println();
		}
	}
	
	public ArrayList<Node> getNeighours(Node node)
	{
		ArrayList<Node> arr=new ArrayList<Node>();
		int row=node.no;
		for (int i = 0; i < adjacentMatrix.length; i++) {
			if(adjacentMatrix[row][i]==1)
				arr.add(a1.get(i));
		}
		return arr; 
	}
	
	
	
	}
public class MainClass {

	public static void main(String[] args) {
		ArrayList<Node> a1 = new ArrayList<Node>();
		a1.add(new Node("A", 0));
		a1.add(new Node("B", 1));
		a1.add(new Node("C", 2));
		a1.add(new Node("D", 3));
		a1.add(new Node("E", 4));
		
		Graph graph = new Graph(a1);
		graph.addUndirectedGraph(0, 1);
		graph.addUndirectedGraph(0, 2);
		graph.addUndirectedGraph(0, 3);
		graph.addUndirectedGraph(1, 3);
		graph.addUndirectedGraph(2, 4);
		graph.addUndirectedGraph(3, 4);
		graph.print();
		
		System.out.println("*****************************************************");
		ArrayList<Node> a2=graph.getNeighours(a1.get(0));
		for(Node n1:a2) {
			System.out.print(n1.value+" ");
		}
		
	}
}





