import java.util.List;

public class Ambulance extends EnemyCar {
    private int laneChangeCooldown = 0;

    public Ambulance(int lane, float startY, float roadSpeed) {
        super(lane, startY, 36, 62, roadSpeed * 0.8f + (float) Math.random() * 1.5f);
    }

    @Override
    public void update(float roadSpeed, float slowMoFactor, List<EnemyCar> others) {
        if (laneChangeCooldown > 0) {
            laneChangeCooldown--;
        } else {
            boolean carAhead = false;
            for (EnemyCar other : others) {
                if (other != this && other.getTargetLane() == getTargetLane()
                        && other.getY() > getY() && (other.getY() - getY()) < 120) {
                    carAhead = true;
                    break;
                }
            }
            if (carAhead) {
                int dir = Math.random() > 0.5 ? 1 : -1;
                int newLane = Math.max(0, Math.min(3, getTargetLane() + dir));
                if (newLane != getTargetLane()) {
                    boolean laneClear = true;
                    float newX = getLaneX(newLane);
                    for (EnemyCar other : others) {
                        if (other != this && Math.abs(other.getX() - newX) < 30
                                && Math.abs(other.getY() - getY()) < 100) {
                            laneClear = false;
                            break;
                        }
                    }
                    if (laneClear) {
                        setTargetLane(newLane);
                        laneChangeCooldown = 120;
                    }
                }
            }
        }

        super.update(roadSpeed, slowMoFactor, others);
    }

    @Override
    protected int getSpriteIndex() {
        return 3;
    }
}
