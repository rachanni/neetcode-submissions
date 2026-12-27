class Solution {
    public int calPoints(String[] operations) {
        int length = operations.length;
        Stack<Integer> stack = new Stack<>();
        for(String x:operations){
            try{
                int temp = Integer.parseInt(x);
                stack.push(temp);
            }catch(Exception e){
                if(x.equals("+")){
                    // add last two element
                    // so first read it
                    int size = stack.size();
                    int sum = stack.get(size - 1) + stack.get(size - 2);
                    stack.push(sum);

                }
                if(x.equals("C")){
                    stack.pop();
                }
                if(x.equals("D")){
                    int temp = stack.peek();
                    stack.push(2*temp);
                }
            }
        }
        int sum = 0;
        for(int i = 0; i < stack.size(); i++){
            sum = sum + stack.get(i);
        }
        return sum;
    }
}