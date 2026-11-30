class Solution {
    public String simplifyPath(String path) {
        String[] arr = path.split("/");
        Stack<String> stack = new Stack();
        for(String i : arr){
            if(i.equals("..")&& !stack.empty() ){
                stack.pop();
            }else if(!i.equals("")&&!i.equals(".")&&!i.equals("..")){
                stack.push(i);

            }
           

        }
         StringBuilder sb = new StringBuilder();
            for( String j : stack){
                sb.append("/");
                sb.append(j);
            }
        return sb.length() == 0 ? "/"  : sb.toString();
    }
}