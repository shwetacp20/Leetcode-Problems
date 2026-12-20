class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String w : words) {
            sb.append(w);

            if (sb.length() == s.length() && sb.toString().equals(s)) {
                return true;
            }
            if (sb.length() > s.length()) {
                break;
            }
        }

        return false;
    }
}