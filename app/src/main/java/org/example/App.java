package org.example;

//driver program


public class App {
    public static void main(String[] args) {
        todoList list = new todoList();

        list.add("Buy milk");
        list.add("Buy eggs");
        list.add("Prepare a lesson for CSC 122");
        list.add("Sow beet seeds");

        System.out.println();
        list.complete("Buy eggs");

        System.out.println();
        list.all();

        System.out.println();
        list.complete();

        System.out.println();
        list.incomplete();

        System.out.println();
        //for invalid input demos
        list.add(null);
        list.add("   ");
        list.complete(null);
        list.complete("nonexistent task");
        list.complete("Buy eggs"); // already completed

        System.out.println();
        list.clear();

        System.out.println();
        list.all(); // should say empty
    }
}
