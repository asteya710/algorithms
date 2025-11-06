package com.priyanshu.disjointsetunion;

public class UnionFind {
    private int[] parent;

    public UnionFind(int size) {
        parent = new int[size];
        //why are we doing this? because initially every element is in their own set, disjoint and they are there representative
        for(int i=0; i<size; i++)
            parent[i] = i;
    }

    //find the representative element of the set that includes i
    public int find(int i){
        if(parent[i] == i)
            return i;

        return find(parent[i]);
    }

    //merge the subset that has element i and subset that has element j
    public void union(int i, int j){
        int representative1 = find(i);
        int representative2 = find(j);

        parent[representative2] = representative1;
    }

    public static void main(String[] args) {
        int size = 5;
        UnionFind uf = new UnionFind(size);

        uf.union(0,3);

        //are 0 and 2 in same set?
        System.out.println("Are 0 and 2 in same set? "+ (uf.find(0)== uf.find(2)));
        //are 0 and 3 in same set?
        System.out.println("Are 0 and 3 in same set? "+ (uf.find(0)== uf.find(3)));
    }
}
