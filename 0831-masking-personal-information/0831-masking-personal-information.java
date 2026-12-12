class Solution {
    public String maskPII(String s) {
        s = s.trim();
        
        if (s.contains("@")) {
            s = s.toLowerCase();           
            int at = s.indexOf('@');       

            char first = s.charAt(0);      
            char last = s.charAt(at - 1);  
            String domain = s.substring(at);

            return first + "*****" + last + domain;
        }
        StringBuilder digits = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) digits.append(c);
        }

        String d = digits.toString();
        int n = d.length();
        String local = "***-***-" + d.substring(n - 4);
        if (n == 10) return local;
        StringBuilder prefix = new StringBuilder("+");
        for (int i = 0; i < n - 10; i++) prefix.append("*");

        return prefix + "-" + local;
    }
}