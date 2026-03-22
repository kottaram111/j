public class GarbageCollection {

    protected void finalize() {
        System.out.println("Garbage Collected");
    }

    public static void main(String[] args) {
        GarbageCollection obj = new GarbageCollection();
        obj = null;
        System.gc();
    }
}
