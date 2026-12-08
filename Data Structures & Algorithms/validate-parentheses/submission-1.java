class Solution {
    public boolean isValid(String s) {
        HashMap<Character, Character> legend = new HashMap<Character,Character>();
        legend.put('(',')');
        legend.put('{','}');
        legend.put('[',']');

        Stack<Character> stack1 = new Stack();
        Stack<Character> stack2 = new Stack();
        for(int i = 0; i < s.length(); i++){
            stack1.push(s.charAt(i));
        }

        while(!stack1.isEmpty()){
            char c = stack1.pop();
            if(c == '(' || c == '{' || c == '['){
                //pop stack 2
                if(stack2.isEmpty()) return false;
                if(legend.get(c) != stack2.pop()) return false;
            }
            else{
                //push into stack2
                stack2.push(c);
            }
        }
        if(!stack2.isEmpty())return false;
        return true;
    }
}
