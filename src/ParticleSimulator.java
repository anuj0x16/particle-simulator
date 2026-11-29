import edu.princeton.cs.algs4.StdDraw;
import jakarta.servlet.http.Part;

import java.util.HashMap;
import java.util.Map;

public class ParticleSimulator {
    public static final Map<Character, ParticleFlavor> LETTER_TO_PARTICLE = Map.of(
            's', ParticleFlavor.SAND,
            'b', ParticleFlavor.BARRIER,
            'w', ParticleFlavor.WATER,
            'p', ParticleFlavor.PLANT,
            'f', ParticleFlavor.FIRE,
            '.', ParticleFlavor.EMPTY,
            'n', ParticleFlavor.FOUNTAIN,
            'z', ParticleFlavor.FLOWER
    );

    public Particle[][] particles;
    public int width;
    public int height;

    public ParticleSimulator(int w, int h) {
        width = w;
        height = h;
        particles = new Particle[width][height];

        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                particles[i][j] = new Particle(ParticleFlavor.EMPTY);
            }
        }
    }

    public void drawParticles() {
        for (int x = 0; x < width; x += 1) {
            for (int y = 0; y < height; y += 1) {
                StdDraw.setPenColor(particles[x][y].color());
                StdDraw.filledSquare(x + 0.5, y + 0.5, 0.5);
            }
        }
    }

    public boolean validIndex(int x, int y) {
        return (x >= 0 && x < width) && (y >= 0 && y < height);
    }

    private Particle getParticleOrBarrier(int x, int y) {
        if (validIndex(x, y)) {
            return particles[x][y];
        }
        return new Particle(ParticleFlavor.BARRIER);
    }

    public Map<Direction, Particle> getNeighbors(int x, int y) {
        Map<Direction, Particle> neighbors = new HashMap<>();
        neighbors.put(Direction.UP, getParticleOrBarrier(x, y + 1));
        neighbors.put(Direction.DOWN, getParticleOrBarrier(x, y - 1));
        neighbors.put(Direction.LEFT, getParticleOrBarrier(x - 1, y));
        neighbors.put(Direction.RIGHT, getParticleOrBarrier(x + 1, y));
        return neighbors;
    }

    static void main() {
        ParticleSimulator particleSimulator = new ParticleSimulator(150, 150);
        StdDraw.setXscale(0, particleSimulator.width);
        StdDraw.setYscale(0, particleSimulator.height);
        StdDraw.enableDoubleBuffering();
        StdDraw.clear(StdDraw.BLACK);
        ParticleFlavor nextParticleFlavor = ParticleFlavor.SAND;

        while (true) {
            if (StdDraw.isMousePressed()) {
                int x = (int) StdDraw.mouseX();
                int y = (int) StdDraw.mouseY();
                particleSimulator.particles[x][y] = new Particle(nextParticleFlavor);
            }

            if (StdDraw.hasNextKeyTyped()) {
                char k = StdDraw.nextKeyTyped();
                nextParticleFlavor = LETTER_TO_PARTICLE.getOrDefault(k, ParticleFlavor.EMPTY);
            }

            particleSimulator.drawParticles();
            StdDraw.show();
            StdDraw.pause(5);
        }
    }
}
