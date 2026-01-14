package com.rishav.dsa;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("--- Testing MyArrayList ---");
        MyArrayList<String> list = new MyArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");
        System.out.println("Original List: " + list);
        list.remove(1);
        System.out.println("After removing index 1: " + list);

        System.out.println("\n--- Testing MyLinkedList ---");
        MyLinkedList<Integer> linkedList = new MyLinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);
        System.out.println("Linked List: " + linkedList);
        linkedList.remove(20);
        System.out.println("After removing 20: " + linkedList);

        System.out.println("\n--- Testing MyHashMap ---");
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("Rishav", 95);
        map.put("Alice", 88);
        System.out.println("Rishav's Score: " + map.get("Rishav"));
        map.put("Rishav", 99);
        System.out.println("Rishav's New Score: " + map.get("Rishav"));

        System.out.println("\n--- Testing MyBST ---");
        MyBST tree = new MyBST();
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        System.out.print("Sorted Elements (Inorder): ");
        tree.inorder();
    }
}