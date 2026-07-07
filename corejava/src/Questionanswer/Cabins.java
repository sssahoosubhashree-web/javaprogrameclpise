package Questionanswer;

class Cabins {
    public static void main(String[] args) {

        // First Building
        int building1Floors = 3;
        int building1CabinsPerFloor = 4;

        System.out.println("First Building:");
        for (int i = 1; i <= building1Floors; i++) {
            System.out.println("Floor " + i + " has " + building1CabinsPerFloor + " cabins.");
        }

        // Second Building
        int building2Floors = 4;
        int building2CabinsPerFloor = 3;

        System.out.println("\nSecond Building:");
        for (int i = 1; i <= building2Floors; i++) {
            System.out.println("Floor " + i + " has " + building2CabinsPerFloor + " cabins.");
        }

        // Total Cabins Calculation
        int totalCabins = (building1Floors * building1CabinsPerFloor)
                        + (building2Floors * building2CabinsPerFloor);

        System.out.println("\nTotal Cabins in both buildings: " + totalCabins);
    }
}