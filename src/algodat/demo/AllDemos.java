package algodat.demo;

public class AllDemos {
    private static void banner(String title) {
        System.out.println("\n##############################################");
        System.out.println("# " + title);
        System.out.println("##############################################\n");
    }

    public static void main(String[] args) {
        banner("DEMO 1: LINKED LISTS");
        LinkedListDemo.main(args);

        banner("DEMO 2: SORTING ALGORITHMS");
        SortingDemo.main(args);

        banner("DEMO 3: STACK");
        StackDemo.main(args);

        banner("DEMO 4: QUEUE");
        QueueDemo.main(args);

        banner("DEMO 5: TREE");
        TreeDemo.main(args);

        banner("DEMO 6: GRAPH");
        GraphDemo.main(args);
    }
}
