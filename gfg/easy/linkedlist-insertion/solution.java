import java.util.LinkedList;

class Solution {
    public static LinkedList<Integer> insertion(int arr[]) {
        LinkedList<Integer> list = new LinkedList<>();
        for (int val : arr) {
            list.add(val);
        }
        return list;
    }
}