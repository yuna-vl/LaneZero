import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.List;

public abstract class EnemyCar extends Car {
    private int targetLane;

    public EnemyCar(int lane, float startY, int width, int height, float speed) {
        super(getLaneX(lane), startY, width, height);
        setSpeed(speed);
        this.targetLane = lane;
    }

    public void update(float roadSpeed, float slowMoFactor, List<EnemyCar> others) {
        float actualSpeed = getSpeed() * slowMoFactor;
        float actualRoadSpeed = roadSpeed * slowMoFactor;

        // Move relative to road speed (enemy moves down since player moves up)
        setY(getY() + (actualRoadSpeed - actualSpeed));

        // Interpolate x position towards target lane center
        float targetX = getLaneX(targetLane);
        setX(getX() + (targetX - getX()) * 0.08f);
    }

    @Override
    public void draw(Graphics2D g) {
        BufferedImage img = ResourceManager.getEnemyCar(getSpriteIndex());
        if (img != null) {
            g.drawImage(img, (int) getX(), (int) getY(), null);
        }
    }

    protected abstract int getSpriteIndex();

    public static float getLaneX(int lane) {
        // Map 0-3 lanes to exact X coordinates
        // Lane 0: 200, Lane 1: 300, Lane 2: 400, Lane 3: 500
        return 200 + lane * 100 - 18; // Subtract 18 (half of width) to center car in lane
    }

    public int getTargetLane() { return targetLane; }
    public void setTargetLane(int targetLane) { this.targetLane = targetLane; }
}
