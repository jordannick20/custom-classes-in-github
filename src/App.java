public class App {
    public static void main(String[] args) throws Exception {

        Bicycle bike1, bike2;

        bike1 = new Bicycle("Trek Precaliber 20");
        bike1.setOwnerName("Owner: Joe Carter");
        bike1.setPhoneNumber("902-456-7894");

        bike2 = new Bicycle("Giant Propel Advanced SL");
        bike2.setOwnerName("Owner: Suzanne McDougal");
        bike2.setPhoneNumber("902-787-8845");
        // bike2.setOwnerName("Ben Jones");
        
        bike1.violation(); 

        bike2.violation();
        bike2.violation();
        bike2.violation();
        bike2.violation(); 

        System.out.println(bike1.generateReport());
        System.out.println(bike2.generateReport());
    }
}







   
