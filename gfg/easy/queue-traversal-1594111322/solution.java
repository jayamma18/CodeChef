class Solution {
    public ArrayList<Integer> queueTraversal(Queue<Integer> q) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int x : q) {
            result.add(x);
        }

        return result;
    }
}