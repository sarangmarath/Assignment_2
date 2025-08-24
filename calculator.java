import java.util.*;

class calculator {
    static boolean isValid(String exp){
        for(int i=0;i<exp.length();i++){
            char c = exp.charAt(i);
            if(!(Character.isDigit(c) || "+-*/() ".indexOf(c)!=-1)) return false;
        }
        return true;
    }

    static ArrayList<Integer> parseNumbers(String exp){
        ArrayList<Integer> nums = new ArrayList<>();
        StringBuilder num = new StringBuilder();
        for(int i=0;i<exp.length();i++){
            char c = exp.charAt(i);
            if(Character.isDigit(c)) num.append(c);
            else{
                if(num.length()>0){ nums.add(Integer.parseInt(num.toString())); num.setLength(0); }
            }
        }
        if(num.length()>0) nums.add(Integer.parseInt(num.toString()));
        return nums;
    }

    static ArrayList<Character> parseOps(String exp){
        ArrayList<Character> ops = new ArrayList<>();
        for(int i=0;i<exp.length();i++){
            char c = exp.charAt(i);
            if("+-*/".indexOf(c)!=-1) ops.add(c);
        }
        return ops;
    }

    static int eval(String exp){
        ArrayList<Integer> nums = parseNumbers(exp);
        ArrayList<Character> ops = parseOps(exp);

        for(int i=0;i<ops.size();i++){
            char op = ops.get(i);
            if(op=='*' || op=='/'){
                int a = nums.get(i);
                int b = nums.get(i+1);
                int res = (op=='*')? a*b : a/b;
                nums.set(i,res);
                nums.remove(i+1);
                ops.remove(i);
                i--;
            }
        }

        int result = nums.get(0);
        for(int i=0;i<ops.size();i++){
            char op = ops.get(i);
            int b = nums.get(i+1);
            if(op=='+') result+=b;
            else result-=b;
        }
        return result;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter expression: ");
        String exp = sc.nextLine();

        if(!isValid(exp)){
            System.out.println("Invalid expression!");
            return;
        }

        int res = eval(exp);
        System.out.println("Result: "+res);
    }
}
