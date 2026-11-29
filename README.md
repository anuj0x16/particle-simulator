## Particle Simulator

Create different types of particles and watch them interact with each other.

![Particle Simulator](./demo.gif)

### Particles

| Particle | Description | Key |
|---|---|:---:|
| Sand | Falls due to gravity. | `s` |
| Water | Falls and flows horizontally. | `w` |
| Barrier | Blocks other particles. | `b` |
| Plant | Grows over time. | `p` |
| Flower | Grows over time. | `z` |
| Fire | Spreads to nearby plants and flowers. | `f` |
| Fountain | Does nothing yet. | `n` |
| Empty | Erases particles. | `.` |

Left-click and drag to draw particles on the screen.

### Run

Make sure you have Java 25 or later installed.

```bash
# compile
javac -cp "lib/*" -d out src/*.java

# run
java -cp "out:lib/*" ParticleSimulator
```
