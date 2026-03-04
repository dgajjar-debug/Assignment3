package labs;
import java.util.*;

public class TournamentTreeBuild 
{
	    static class Node 
	    {
	        String val;
	        Node left, right;
	        Node(String v) { val = v; }
	    }

	    static int preIndex;

	    public static Node buildTree(String[] preorder, String[] inorder) 
	    {
	        preIndex = 0;

	        // value -> inorder index map for quick splitting
	        Map<String, Integer> inMap = new HashMap<>();
	        for (int i = 0; i < inorder.length; i++) 
	        {
	            inMap.put(inorder[i], i);
	        }

	        return build(preorder, 0, inorder.length - 1, inMap);
	    }

	    private static Node build(String[] preorder, int inL, int inR, Map<String, Integer> inMap) 
	    {
	        if (inL > inR) return null;

	        String rootVal = preorder[preIndex++];
	        Node root = new Node(rootVal);

	        int mid = inMap.get(rootVal);

	        root.left = build(preorder, inL, mid - 1, inMap);
	        root.right = build(preorder, mid + 1, inR, inMap);

	        return root;
	    }

	    // Traversals
	    static void printPreorder(Node root) 
	    {
	        if (root == null) return;
	        System.out.print(root.val + " ");
	        printPreorder(root.left);
	        printPreorder(root.right);
	    }

	    static void printInorder(Node root) 
	    {
	        if (root == null) return;
	        printInorder(root.left);
	        System.out.print(root.val + " ");
	        printInorder(root.right);
	    }

	    static void printPostorder(Node root) 
	    {
	        if (root == null) return;
	        printPostorder(root.left);
	        printPostorder(root.right);
	        System.out.print(root.val + " ");
	    }

	    public static void main(String[] args) 
	    {
	        String[] preorder = {"F","SF1","Q1","T1","T4","Q2","T5","SF2","Q3","T2"};
	        String[] inorder  = {"T1","Q1","T4","SF1","T5","Q2","F","T2","Q3","SF2"};

	        Node root = buildTree(preorder, inorder);

	        System.out.print("Preorder: ");
	        printPreorder(root);
	        System.out.println();

	        System.out.print("Inorder: ");
	        printInorder(root);
	        System.out.println();

	        System.out.print("Postorder: ");
	        printPostorder(root);
	        System.out.println();
	    }
}
