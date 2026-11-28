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
}
