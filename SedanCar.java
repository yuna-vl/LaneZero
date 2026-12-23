public class SedanCar extends EnemyCar {
    public SedanCar(int lane, float startY, float roadSpeed) {
        super(lane, startY, 36, 57, roadSpeed * 0.6f + (float) Math.random() * 1.2f);
    }

    @Override
    protected int getSpriteIndex() {
        return 5;
    }
}
