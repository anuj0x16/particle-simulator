import edu.princeton.cs.algs4.StdRandom;

import java.awt.Color;
import java.util.Map;

public class Particle {
    public static final int PLANT_LIFESPAN = 150;
    public static final int FLOWER_LIFESPAN = 75;
    public static final int FIRE_LIFESPAN = 10;
    public static final Map<ParticleFlavor, Integer> LIFESPANS =
            Map.of(ParticleFlavor.FLOWER, FLOWER_LIFESPAN,
                    ParticleFlavor.PLANT, PLANT_LIFESPAN,
                    ParticleFlavor.FIRE, FIRE_LIFESPAN);

    ParticleFlavor flavor;
    int lifespan;

    public Particle(ParticleFlavor f) {
        flavor = f;
        lifespan = LIFESPANS.getOrDefault(flavor, -1);
    }

    public Color color() {
        if (flavor == ParticleFlavor.EMPTY) {
            return Color.BLACK;
        }
        if (flavor == ParticleFlavor.SAND) {
            return Color.YELLOW;
        }
        if (flavor == ParticleFlavor.WATER) {
            return Color.BLUE;
        }
        if (flavor == ParticleFlavor.FOUNTAIN) {
            return Color.CYAN;
        }
        if (flavor == ParticleFlavor.PLANT) {
            double ratio = (double) Math.max(0, Math.min(lifespan, PLANT_LIFESPAN)) / PLANT_LIFESPAN;
            int g = 120 + (int) Math.round((255 - 120) * ratio);
            return new Color(0, g, 0);
        }
        if (flavor == ParticleFlavor.FIRE) {
            double ratio = (double) Math.max(0, Math.min(lifespan, FIRE_LIFESPAN)) / FIRE_LIFESPAN;
            int r = (int) Math.round(255 * ratio);
            return new Color(r, 0, 0);
        }
        if (flavor == ParticleFlavor.FLOWER) {
            double ratio = (double) Math.max(0, Math.min(lifespan, FLOWER_LIFESPAN)) / FLOWER_LIFESPAN;
            int r = 120 + (int) Math.round((255 - 120) * ratio);
            int g = 70 + (int) Math.round((141 - 70) * ratio);
            int b = 80 + (int) Math.round((161 - 80) * ratio);
            return new Color(r, g, b);
        }
        return Color.GRAY;
    }

    void moveInto(Particle other) {
        other.flavor = flavor;
        other.lifespan = lifespan;

        flavor = ParticleFlavor.EMPTY;
        lifespan = -1;
    }

    public void fall(Map<Direction, Particle> neighbors) {
        Particle downNeighbor = neighbors.get(Direction.DOWN);
        if (downNeighbor.flavor == ParticleFlavor.EMPTY) {
            moveInto(downNeighbor);
        }
    }

    public void flow(Map<Direction, Particle> neighbors) {
        int chance = StdRandom.uniformInt(3);
        Particle leftNeighbor = neighbors.get(Direction.LEFT);
        Particle rightNeighbor = neighbors.get(Direction.RIGHT);
        if (chance == 1 && leftNeighbor.flavor == ParticleFlavor.EMPTY) {
            moveInto(leftNeighbor);
        } else if (chance == 2 && rightNeighbor.flavor == ParticleFlavor.EMPTY) {
            moveInto(rightNeighbor);
        }
    }

    public void grow(Map<Direction, Particle> neighbors) {
        int chance = StdRandom.uniformInt(10);
        Particle upNeighbor = neighbors.get(Direction.UP);
        Particle leftNeighbor = neighbors.get(Direction.LEFT);
        Particle rightNeighbor = neighbors.get(Direction.RIGHT);
        if (chance == 0 && upNeighbor.flavor == ParticleFlavor.EMPTY) {
            upNeighbor.flavor = flavor;
            upNeighbor.lifespan = LIFESPANS.get(flavor);
        } else if (chance == 1 && leftNeighbor.flavor == ParticleFlavor.EMPTY) {
            leftNeighbor.flavor = flavor;
            leftNeighbor.lifespan = LIFESPANS.get(flavor);
        } else if (chance == 2 && rightNeighbor.flavor == ParticleFlavor.EMPTY) {
            rightNeighbor.flavor = flavor;
            rightNeighbor.lifespan = LIFESPANS.get(flavor);
        }
    }

    private void setOnFire(Particle p) {
        int chance = StdRandom.uniformInt(10);
        if (p.flavor == ParticleFlavor.PLANT || p.flavor == ParticleFlavor.FLOWER) {
            if (chance >= 0 && chance < 4) {
                p.flavor = ParticleFlavor.FIRE;
                p.lifespan = FIRE_LIFESPAN;
            }
        }
    }

    public void burn(Map<Direction, Particle> neighbors) {
        Particle upNeighbor = neighbors.get(Direction.UP);
        Particle downNeighbor = neighbors.get(Direction.DOWN);
        Particle leftNeighbor = neighbors.get(Direction.LEFT);
        Particle rightNeighbor = neighbors.get(Direction.RIGHT);
        setOnFire(upNeighbor);
        setOnFire(downNeighbor);
        setOnFire(leftNeighbor);
        setOnFire(rightNeighbor);
    }

    public void decrementLifespan() {
        if (lifespan > 0) {
            lifespan--;
        }
        if (lifespan == 0) {
            flavor = ParticleFlavor.EMPTY;
            lifespan = -1;
        }
    }

    public void action(Map<Direction, Particle> neighbors) {
        if (flavor == ParticleFlavor.EMPTY) {
            return;
        }
        if (flavor != ParticleFlavor.BARRIER) {
            fall(neighbors);
        }
        if (flavor == ParticleFlavor.WATER) {
            flow(neighbors);
        }
        if (flavor == ParticleFlavor.PLANT || flavor == ParticleFlavor.FLOWER) {
            grow(neighbors);
        }
        if (flavor == ParticleFlavor.FIRE) {
            burn(neighbors);
        }
    }
}
