package house;

// 방 4개 평은 정할 수 있음
public class PenthouseSuite extends Apartment {
    public PenthouseSuite() {
        this.numberOfBedrooms = 4;
    }

    public void setSquareFootage(int sqft) {
        this.squareFootage = sqft;
    }

    @Override
    void upgradeNumberOfBedrooms() {
        this.numberOfBedrooms += 1;
    }

}