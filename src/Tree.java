import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Tree {
	public TreeNode root;
	
	public TreeNode addChild(TreeNode parent, int value) {
	    if (parent == null) {
	        throw new IllegalArgumentException("Parent node cannot be null");
	    }

	    TreeNode child = new TreeNode(value);
	    parent.children.add(child);
	    return child;
	}
	public void DFS (TreeNode node) {
	
		    if (node == null) return;

		    for (int i = 0; i < node.children.size(); i++) {
		        DFS (node.children.get(i));
		    }

		    System.out.print(node.value + " ");
	}
	
	public TreeNode find(int target) {
	
	    if (root == null) return null;
	    Stack<TreeNode> stack = new Stack<>();
	    stack.push(root); 

	    while (!stack.isEmpty()) {
	  
	        TreeNode current = stack.pop();

	       
	        if (current.value == target) {
	            return current; 
	        }

	        for (int i = current.children.size() - 1; i >= 0; i--) {
	            stack.push(current.children.get(i));
	        }
	    }
	    return null;
	}
	
	public void BFS() {
	    if (root == null) return;

	    Queue<TreeNode> queue = new LinkedList<>();
	    queue.add(root);

	    while (!queue.isEmpty()) {
	        TreeNode current = queue.poll();

	        System.out.print(current.value + " ");

	        for (int i = 0; i < current.children.size(); i++) {
	            queue.add(current.children.get(i));
	        }
	    }
	}

	
	
}


