public class TruckCar extends EnemyCar {
    public TruckCar(int lane, float startY, float roadSpeed) {
        super(lane, startY, 38, 75, roadSpeed * 0.4f + (float) Math.random() * 1.0f);
    }

    @Override
    protected int getSpriteIndex() {
        return 2;
    }
}
