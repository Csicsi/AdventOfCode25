def inputLines = new File("input").readLines()

def ranges = []
def ids = []
boolean inRange = true

for (lines in inputLines) {
    if (lines == "") {
        inRange = false
        continue
    }
    if (inRange) {
        def limits = lines.split('-')*.toLong()
        ranges.add(limits)
    }
    else {
        ids.add(Long.parseLong(lines))
    }
}

int fresh = 0

for (id in ids) {
    for (range in ranges) {
        if (id >= range[0] && id <= range[1]) {
            fresh++
            break
        }
    }
}

println "Part one: $fresh"

ranges = ranges.sort { a, b -> a[0] <=> b[0] }

def merged = []
def current = ranges[0]

for (int i = 1; i < ranges.size(); i++) {
    def next = ranges[i]
    if (next[0] <= current[1] + 1) {
        current = [current[0], Math.max(current[1], next[1])]
    } else {
        merged.add(current)
        current = next
    }
}
merged.add(current)

long totalFresh = 0
for (range in merged) {
    totalFresh += (range[1] - range[0] + 1)
}

println "Part two: $totalFresh"

