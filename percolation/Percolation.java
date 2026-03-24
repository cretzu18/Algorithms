package percolation;

public class Percolation {
    private int n;
    private boolean[][] grid;
    private int[] id;
    private int[] sz;

    // creates a n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException();
        }

        this.n = n;
        this.grid = new boolean[n+2][n]; // add two virtual sites

        this.id = new int[(n + 2) * n];
        for (int i = 0; i < id.length; i++) {
            id[i] = i;
        }

        this.sz = new int[(n + 2) * n];
        for (int i = 0; i < sz.length; i++) {
            sz[i] = 1;
        }

        // connect virtual top and bottom sites to the first and last rows
        for (int col = 1; col <= n; col++) {
            union(0, col);
            union(id.length - 1, (n - 1) * n + col);
        }        
    }

    // returns the root of the component corresponding to index i
    private int root(int i) {
        while (i != id[i]) {
            id[i] = id[id[i]];
            i = id[i];
        }

        return i;
    }

    // checks if the sites corresponding to indices p and q are in the same component
    private boolean connected(int p, int q) {
        return root(p) == root(q);
    }

    // connects the components corresponding to indices p and q
    private void union(int p, int q) {
        int i = root(p);
        int j = root(q);
        if (i == j) {
            return;
        }
        if (sz[i] < sz[j]) {
            id[i] = j;
            sz[j] += sz[i];
        } else {
            id[j] = i;
            sz[i] += sz[j];
        }
    }

    // checks if (row, col) is a valid site
    private void validate(int row, int col) {
        if (row < 1 || row > n || col < 1 || col > n) {
            throw new IllegalArgumentException();
        }
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        validate(row, col);

        if (!isOpen(row, col)) {
            grid[row - 1][col - 1] = true;
        } else {
            return;
        }

        int current = (row - 1) * n + col;
        int top = (row - 2) * n + col;
        int bottom = row * n + col;
        int left = (row - 1) * n + col - 1;
        int right = (row - 1) * n + col + 1;

        if (row - 1 >= 1 && isOpen(row - 1, col)) {
            union(current, top);
        }

        if (row + 1 <= n && isOpen(row + 1, col)) {
            union(current, bottom);
        }

        if (col - 1 >= 1 && isOpen(row, col - 1)) {
            union(current, left);
        }

        if (col + 1 <= n && isOpen(row, col + 1)) {
            union(current, right);
        }
    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        validate(row, col);

        return grid[row - 1][col - 1];
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        validate(row, col);

        return !isOpen(row, col);
    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j]) {
                    count++;
                }
            }
        }

        return count;
    }

    // does the system percolate?
    public boolean percolates() {
        return connected(0, id.length - 1);
    }

    public static void main(String[] args) {
        
    }
}