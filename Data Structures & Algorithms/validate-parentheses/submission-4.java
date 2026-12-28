class Solution {
    public boolean isValid(String s) {
         char [] c = s.toCharArray();
         Map<Character, Character> map = new HashMap<>();
         Stack<Character> stack = new Stack<>();
         map.put(')', '(');
         map.put('}', '{');
         map.put(']', '[');
         for(Character x:c){
            if(x == '(' || x == '{'|| x == '['){
                stack.push(x);
            }else 
            
            if( stack.isEmpty() == true || stack.pop() != map.get(x)){
                return false;
                
            }else{
                
            }

         }

         if(stack.isEmpty()){
            return true;
         }
         return false;
    }
}
