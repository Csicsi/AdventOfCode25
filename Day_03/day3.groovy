def input = new File("input").readLines()

int partOne = 0

for (line in input) {
    int len = line.length()
    boolean found = false
    for (int i = 9; i >= 1; i--) {
        if (found) break
        int pos = line.indexOf(i.toString())
        if (pos >= 0) {
            def rest = line.substring(pos + 1)
            for (int j = 9; j >= 1; j--) {
                int pos2 = rest.indexOf(j.toString())
                if (pos2 >= 0) {
                    partOne += i * 10 + j
                    found = true
                    break
                }
            }
        }
    }
}
println "Part one: $partOne"

long partTwo = 0

for (line in input) {
    def result = []
    def rest = line
    
    for (int count = 0; count < 12; count++) {
        for (int digit = 9; digit >= 0; digit--) {
            int pos = rest.indexOf(digit.toString())
            if (pos >= 0 && rest.length() - pos >= 12 - count) {
                result.add(digit)
                rest = rest.substring(pos + 1)
                break
            }
        }
    }
    
    String joltage = result.join('')
    partTwo += Long.parseLong(joltage)
}

println "Part two: $partTwo"