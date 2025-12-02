
public class Main {
	public static void main(String[] args) {
		Tree tree = new Tree();
		tree.root = new TreeNode(1);
		TreeNode node2=tree.addChild(tree.root, 2);
		TreeNode node3=tree.addChild(tree.root, 3);
		TreeNode node4=tree.addChild(tree.root, 4);
		
		TreeNode node5=tree.addChild(node2, 5);
		TreeNode node6=tree.addChild(node2, 6);
		tree.addChild(node2, 7);


		tree.addChild(node5, 11);
		TreeNode node12=tree.addChild(node5, 12);
		tree.addChild(node6, 15);
		tree.addChild(node12, 13);
		
		tree.addChild(node3, 8);
		tree.addChild(node4, 9);
		tree.addChild(node4, 10);
		
		tree.DFS(tree.root);
		System.out.println("");
		TreeNode found=tree.find(10);
		if (found != null) {
		    System.out.println("Found: " + found.value);
		} else {
		    System.out.println("Not found");
		}
		System.out.println("");
		tree.BFS();
		

	}

}
