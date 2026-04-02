package house;

// 평이랑 방 개수 바꿔줌
// 둘다 40평 업그래이드
// 펜트하우스는 방 개수 증가하지만 
// 스튜디오는 방 개수 증가하지 않음
public class UnitUpgrader {
    public void upgrade(Apartment apartment) {
        apartment.setSquareFootage(apartment.squareFootage + 40);
        apartment.upgradeNumberOfBedrooms();
//        apartment.squareFootage += 40;
//
//        if (apartment.getClass() != Studio.class)
//            apartment.numberOfBedrooms += 1;
    }
}