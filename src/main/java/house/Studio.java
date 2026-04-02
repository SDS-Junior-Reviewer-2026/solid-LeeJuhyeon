package house;

// 방 없음
// 평도 고를 수 있음
public class Studio extends Apartment {
    public Studio() {
        this.numberOfBedrooms = 0;
    }

    public void setSquareFootage(int sqft) {
        this.squareFootage = sqft;
    }

    @Override
    void upgradeNumberOfBedrooms() {
    }

}