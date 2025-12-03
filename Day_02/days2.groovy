def input = new File("input").readLines()

def limits = input[0].split(',')

long partOne = 0;
long partTwo = 0;

for (limit in limits) {
    def bounds = limit.split('-')*.toLong() 
    long min = bounds[0]
    long max = bounds[1]
    for (long i = min; i <= max; i++) {
        def str = i.toString()
        int len = str.length()
        if (len % 2 == 0 && (str[0..(len / 2) - 1] == str[(len / 2)..-1])) {
            partOne += i
        }
        for (int j = 1; j <= len / 2; j++) {
            if (len % j != 0) continue
            def pattern = str[0..j-1]
            if (pattern * (len / j) == str) {
                partTwo += i
                break
            }
        }
    }
}

println "Part 1: $partOne"
println "Part 2: $partTwo"
