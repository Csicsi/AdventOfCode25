def inputLines = new File("input").readLines()

def numbers = []
def operations = []

for (int i = 0; i <= 3; i++) {
    def line = inputLines[i].split(/\s+/)*.toLong()
    numbers.add(line)
}

operations = inputLines[4].split(/\s+/)

int size = numbers[0].size()
long partOne = 0

for (int i = 0; i < size; i++) {
    long res = 0
    if (operations[i] == '+') {
        res = numbers[0][i] + numbers[1][i] + numbers[2][i] + numbers[3][i]
    } else if (operations[i] == '*') {
        res = numbers[0][i] * numbers[1][i] * numbers[2][i] * numbers[3][i]
    }
    partOne += res
}

println "Part one: $partOne"
