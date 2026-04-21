package sunbeam;

import java.util.Stack;

public class A3Q1 {
	public static int calculate(int op1, char opr, int op2) {
		switch(opr) {
		case '+': return op1 + op2;
		case '-': return op1 - op2;
		case '*': return op1 * op2;
		case '/': return op1 / op2;
		case '%': return op1 % op2;
		case '$': return (int)Math.pow(op1, op2);
		}
		return 0;
	}
	
	public static int postfixEvaluate(String postfix) {
		String[] tokens = postfix.split(" ");
		
		//0. create stack to push operands
		Stack<Integer> st = new Stack<Integer>();
		
		//1. process expression from left to right
		for(int i = 0 ; i < tokens.length ; i++) {
			//2. extract element of ith index
//			char element = tokens[i].charAt(0);
//			char element = (char) Integer.parseInt(tokens[i]);
			//3. if element is operand, push it on stack
			if(Character.isDigit(tokens[i].charAt(0)))
				st.push(Integer.parseInt(tokens[i])); //element - '0'); //to convert char into int
			//4. if element if operator
			else {
				//5. pop two elements from stack
				int op2 = st.pop();
				int op1 = st.pop();
				//6. perform current operation between op1 and op2
				int res = calculate(op1, tokens[i].charAt(0), op2);
				//7. push result on stack
				st.push(res);
			}
		}
		//8. pop result from stack and return it
		return st.pop();
	}
	
	public static int prefixEvaluate(String prefix) {		
		String[] tokens = prefix.split(" ");
		//0. create stack to push operands
		Stack<Integer> st = new Stack<Integer>();
		
		//1. process expression from left to right
		for(int i = tokens.length-1 ; i >= 0 ; i--) {
			//2. extract element of ith index
//			char element = (char) Integer.parseInt(tokens[i]);
			//3. if element is operand, push it on stack
			if(Character.isDigit(tokens[i].charAt(0)))
				st.push(Integer.parseInt(tokens[i])); //element - '0'); //to convert char into int
//				st.push(element - '0'); //to convert char into int
			//4. if element if operator
			else {
				//5. pop two elements from stack
				int op1 = st.pop();
				int op2 = st.pop();
				//6. perform current operation between op1 and op2
				int res = calculate(op1, tokens[i].charAt(0), op2);
				//7. push result on stack
				st.push(res);
			}
		}
		//8. pop result from stack and return it
		return st.pop();
	}

	public static void main(String[] args) {
		String postfix = "4 5 6 * 3 / + 9 + 10 -";
		
		System.out.println("Postfix = " + postfix);
		int result = postfixEvaluate(postfix);
		System.out.println("Result = " + result);
		
		String prefix = "- + + 4 / * 5 6 3 9 10";
		System.out.println("Prefix = " + prefix);
		result = prefixEvaluate(prefix);
		System.out.println("Result = " + result);
	}
}






