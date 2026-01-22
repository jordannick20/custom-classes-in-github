public class Bicycle {

    //public String ownerName;
    
    private String ownerName;
    private String model;

    // -------------------------------- // constructor method
    public Bicycle(String bikemodel) {
        // initilization
        ownerName = "unassigned";
        model = bikeModel;


    }

    //------------------------- get / st methonds
    public void setOwnerName(String name) {
        ownerName = name;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getModel() {
        return model;
    }
    

    //-------------------------------------- public method
    public String generateReport() {
        String output;

        if (ownerName != "unassigned") {
            output = "*** Bicycle Report ***\nThis bike belongs to " + ownerName + "\nModel: " + model;
        } else {
            output = "*** Bicycle Report ***\nError - no owner assigned to bicycle";
        }
        return output;
    }
}
