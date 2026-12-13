class Solution {
    public String freqAlphabets(String s) {

        if (s.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; ) {

            int num;

            if (s.charAt(i) == '#') {

                num = Integer.parseInt(s.substring(i - 2, i));

                i -= 3;

            } else {

                num = s.charAt(i) - '0';

                i--;

            }

            char ch = (char) ('a' + num - 1);

            sb.append(ch);
        }

        return sb.reverse().toString();
    }
}