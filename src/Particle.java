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
        } else if (flavor == ParticleFlavor.SAND) {
            return Color.YELLOW;
        } else if (flavor == ParticleFlavor.WATER) {
            return Color.BLUE;
        } else if (flavor == ParticleFlavor.FOUNTAIN) {
            return Color.CYAN;
        } else if (flavor == ParticleFlavor.PLANT) {
            return new Color(0, 255, 0);
        } else if (flavor == ParticleFlavor.FIRE) {
            return new Color(255, 0, 0);
        } else if (flavor == ParticleFlavor.FLOWER) {
            return new Color(255, 141, 161);
        } else {
            return Color.GRAY;
        }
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
    }
}
