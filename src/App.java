public class App {
    public static void main(String[] args) throws Exception {
        
        Bicycle bike1, bike2;
        String owner1, owner2;

        bike1 = new Bicycle("Trek 7000");
        bike1.setOwnerName("Adam Smith");
        bike2 = new Bicycle("Giant 1845");
        // bike2.setOwnerName("Ben Jones");


        owner1 = bike1.getOwnerName();
        owner2 = bike2.getOwnerName();
        System.out.println(bike1.getOwnerName() + " owns a bicycle " + bike1.getModel());
        System.out.println(owner2 + " also owns a bicycle " + bike2.getModel());

        System.out.println(bike1.generateReport());
        System.out.println(bike2.generateReport());







    }
}
