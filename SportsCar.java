public class SportsCar extends EnemyCar {
    public SportsCar(int lane, float startY, float roadSpeed) {
        super(lane, startY, 36, 57, roadSpeed * 0.9f + (float) Math.random() * 2.0f);
    }

    @Override
    protected int getSpriteIndex() {
        return 0;
    }
}
