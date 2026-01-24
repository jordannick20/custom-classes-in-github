public class Bicycle {

    // private property variables
    private String ownerName;
    private String model;
    private String phoneNumber;
    private int ticketCount;

    // ----------------------------------------------- constructor method
    public Bicycle(String bikeModel) {
        ownerName = "unassigned";
        model = bikeModel;
        ticketCount = 0;
    }

    // ----------------------------------------------- get / set methods
    public void setOwnerName(String name) {
        ownerName = name;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getModel() {
        return model;
    }

    
    public void setPhoneNumber(String phone) {
        phoneNumber = phone;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    
    public int getTicketCount() {
        return ticketCount;
    }

    // ----------------------------------------------- public methods
    public void violation() {
        ticketCount++;
    }

    public String generateReport() {
        String output;

        if (ownerName != "unassigned") {
            output = "*** Bicycle Report ***\n";
            output = output + ownerName + "\n";
            output = output + "Bike Model: " + model + "\n";
            output = output + "Phone: " + phoneNumber + "\n";
            output = output + "Violations: " + ticketCount + "\n";

            if (ticketCount > 2) {
                output = output + "*** Bicycle scheduled for repossession ***\n";
            }

        } else {
            output = "*** Bicycle Report ***\nError - no owner assigned to bicycle";
        }

        return output;
    }
}
