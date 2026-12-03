/*class Solution {
    public int longestValidParentheses(String s) {
   // Stack<Integer> st=new Stack<>();
    for(int i=0; i<s.length(); i++){
        for(int j=i; j<s.length(); j++){
            String sub=s.substring(i,j+1);
            System.out.println(sub);

        }
    }
    return 0;
    }
}
*/
import java.util.*;

class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> st = new Stack<>();
        st.push(-1);

        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                st.push(i);
            } else {
                st.pop();

                if (st.empty()) {
                    st.push(i);
                } else {
                    max = Math.max(max, i - st.peek());
                }
            }
        }

        return max;
    }
}