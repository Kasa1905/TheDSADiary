class Solution {
    List<Integer> result;

    public void traverse(List<Integer> current, String S, int prevIndex, int index) {
        if (index == S.length() && current.size() > 2)
            result = new ArrayList<Integer>(current);
        else {
            for (int i = index; i < S.length(); i++) {
                if (S.charAt(prevIndex) == '0' && i + 1 - prevIndex > 1)
                    break;

                long longValue = Long.parseLong(S.substring(prevIndex, i + 1));
                if (longValue > Integer.MAX_VALUE)
                    break;
                int size = current.size();
                if (current.size() < 2) {
                    current.add((int) longValue);
                    traverse(current, S, i + 1, i + 1);
                    if (result != null)
                        break;
                    current.remove(current.size() - 1);
                } else {
                    long sum = (long) current.get(size - 1) + (long) current.get(size - 2);
                    if (longValue > sum)
                        break;
                    else if (longValue < sum)
                        continue;
                    else {
                        current.add((int) longValue);
                        traverse(current, S, i + 1, i + 1);
                        if (result != null)
                            break;
                        current.remove(current.size() - 1);
                    }
                }
            }
        }
    }

    public List<Integer> splitIntoFibonacci(String S) {
        List<Integer> current = new ArrayList<Integer>();
        traverse(current, S, 0, 0);
        return result != null ? result : new ArrayList<Integer>();
    }
}