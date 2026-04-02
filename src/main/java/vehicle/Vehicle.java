package vehicle;

public class Vehicle {

    private final int maxFuel;
    private int remainingFuel;

    public Vehicle(final int maxFuel) {
        this.maxFuel = maxFuel;
        remainingFuel = maxFuel;
    }

    // this is not a car's responsibility.
//    // 연료 리필
//    public void reFuel() {
//        remainingFuel = maxFuel;
//    }

    // 연료 max량 확인
    public int getMaxFuel() {
        return maxFuel;
    }

    // 남은 연료 확인
    public int getRemainingFuel() {
        return remainingFuel;
    }

    // 연료 채우기
    public void setRemainingFuel(final int remainingFuel) {
        this.remainingFuel = remainingFuel;
    }

    // 가속
    public void accelerate(){
        remainingFuel--;
    }
}

class Station {
    // 연료 리필
    public void reFuel(Vehicle vehicle) {
        vehicle.setRemainingFuel(vehicle.getMaxFuel());
    }
}
