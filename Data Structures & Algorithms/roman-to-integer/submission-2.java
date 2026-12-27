
class Solution {
    public int romanToInt(String s) {

        HashMap<Character, Integer> hash = new HashMap<>();

        hash.put('I', 1);
        hash.put('V', 5);
        hash.put('X', 10);
        hash.put('L', 50);
        hash.put('C', 100);
        hash.put('D', 500);
        hash.put('M', 1000);

        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            if (i < s.length() - 1 &&
                hash.get(s.charAt(i)) < hash.get(s.charAt(i + 1))) {

                count += hash.get(s.charAt(i + 1))
                       - hash.get(s.charAt(i));

                i++;
            }
            else {
                count += hash.get(s.charAt(i));
            }
        }

        return count;
    }
}