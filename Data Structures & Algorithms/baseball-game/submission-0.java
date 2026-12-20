class Solution {
    public int calPoints(String[] operations) {
        int total = 0;
        Stack<Integer> stack = new Stack<>();

        for(int i = 0 ; i < operations.length;i++){
            if (operations[i].equals("+")){
                int first = stack.peek();
                int second = stack.get(stack.size() - 2);
                stack.push(first + second);
            } else if (operations[i].equals("C")){
                stack.pop();
            }else if (operations[i].equals("D")){
                stack.push(stack.peek()*2);
            }else{
                stack.push(Integer.parseInt(operations[i]));
            }
        }
        for(int i = 0 ; i < stack.size();i++){
            total += stack.get(i);
        }
        return total;

    }
}
