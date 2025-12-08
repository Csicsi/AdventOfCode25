def inputLines = new File("input").readLines()
def input = inputLines.collect { it.toCharArray() }

int rows = input.size()
int cols = input[0].length

int adjacentPapers(int r, int c, def input, int rows, int cols) {
    int count = 0
    for (int i = -1; i <= 1; i++) {
        for (int j = -1; j <= 1; j++) {
            if (i == 0 && j == 0) continue
            int nr = r + i
            int nc = c + j
            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                if (input[nr][nc] == '@') {
                    count++
                }
            }
        }
    }
    return count
}

long accesable = 0

for (int r = 0; r < rows; r++) {
    for (int c = 0; c < cols; c++) {
        if (input[r][c] == '@') {
            if (adjacentPapers(r, c, input, rows, cols) < 4) {
                accesable++
            }
        }
    }
}

println "Part one: $accesable"

accesable = 0

while (1) {
    int count = 0
    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            if (input[r][c] == '@') {
                if (adjacentPapers(r, c, input, rows, cols) < 4) {
                    input[r][c] = '.'
                    count++
                }
            }
        }
    }
    if (count == 0) {
        break
    }
    accesable += count
}

println "Part two: $accesable"