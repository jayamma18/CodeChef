class Solution {
    public void add(LinkedHashSet<Integer> s, int x) {
        s.add(x);
    }

    public void remove(LinkedHashSet<Integer> s, int x) {
        s.remove(x);
    }

    public boolean contains(LinkedHashSet<Integer> s, int x) {
        return s.contains(x);
    }

    public int size(LinkedHashSet<Integer> s) {
        return s.size();
    }

    public boolean isEmpty(LinkedHashSet<Integer> s) {
        return s.isEmpty();
    }
}