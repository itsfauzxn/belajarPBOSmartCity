public class Building {

    private String name;
    private String address;
    private int numberOfFloors;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }

    public void addBuilding(String name, String address, int numberOfFloors) {
        this.name = name;
        this.address = address;
        this.numberOfFloors = numberOfFloors;
        System.out.println("Building added successfully!");
    }

    public void displayBuildingInfo(){
        System.out.println("\n--- Building Information ---");
        System.out.println("Building Name\t\t: " + name);
        System.out.println("Building Address\t: " + address);
        System.out.println("Number of Floors: " + numberOfFloors);
    }
}
