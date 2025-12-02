def rotations = new File("input").readLines()

def pos = 50

int part1 = 0
int part2 = 0

for (line in rotations) {
    def dir = line[0]
    def dist = line[1..-1] as int

    int step = (dir == 'L' ? -1 : 1)

    for (int i = 1; i <= dist; i++) {
        pos = (pos + step) % 100
        if (pos < 0) pos += 100
        if (pos == 0) part2++
    }

    if (pos == 0) part1++
}

println "Part 1: $part1"
println "Part 2: $part2"
