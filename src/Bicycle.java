public class Bicycle {

    // private property variables
    private String ownerName;
    private String model;
    

    // ----------------------------------------------- constructor method
    public Bicycle(String bikeModel) {
        // initialization
        ownerName = "unassigned";
        model = bikeModel;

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

    // ------------------------------------------------ public methods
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