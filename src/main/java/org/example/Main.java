package org.example;


public class Main {
    static class Node {
        int Value;
        Node Left,Rigth;
        Node(int value) {this.Value = value;}

    }
    static void preOrder(Node n){
        if (n == null) return;
        System.out.println(n.Value + "");
        preOrder(n.Left);
        preOrder(n.Rigth);
    }

    static void InOrder (Node n){
        if (n == null) return;
        InOrder(n.Left);
        System.out.println(n.Value + "");
        InOrder(n.Rigth);
    }

    static void PosOrder(Node n){
        if(n == null) return;
        PosOrder(n.Left);
        PosOrder(n.Rigth);
        System.out.println(n.Value + "");

    }

    public static void main(String[] args){
        Node root = new Node(10);
        root.Left = new Node(5);
        root.Rigth = new Node(15);
        root.Left.Left = new Node(2);
        root.Left.Rigth = new Node(7);
        root.Rigth.Rigth = new Node(20);

        System.out.println("PreOrder: ");
        preOrder(root);
        System.out.println();

        System.out.println("inOrder: ");
        InOrder(root);
        System.out.println();

        System.out.println("PosOrder: ");
        PosOrder(root);
        System.out.println();
    }

}