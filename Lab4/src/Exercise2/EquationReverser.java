package Exercise2;

/**
 * EquationReverser.java
 * Your Name:        Hanife Büşra Oğuz
 * Your Student ID:  240444012
 * Your Date:        26.11.2026
 */

public class EquationReverser {

    public static String reverseEquation(String equation) { // why the method is static?
        // create the object of the TokenStack class
        TokenStack token1 = new TokenStack();

        int i = 0;
        //Traverse the equation from left to right.
        while(i<equation.length()) {
            char curr=equation.charAt(i);
            // Push numbers and operators onto the stack.
            // If the current character is a digit,
            if(Character.isDigit(curr)){
                int start=i;//Remember the beginning of the number
                 // Move forward until the number ends.
                while(i<equation.length() && Character.isDigit(equation.charAt(i))){
                    i++;
                }
                // Push the whole number as one item.
                String number=equation.substring(start,i);
                token1.push(number);

            } else{
                //Otherwise, push the operator.
                token1.push(String.valueOf(curr));
                i++;
            }
        }
        //String Builder= new StringBuilder() creates an empty builder.
        StringBuilder result = new StringBuilder();
        while(!token1.isEmpty()){
            //Each append() adds a character to it.
            result.append(token1.pop());//Pop all items from the stack and append
            //them to a StringBuilder. (Pop items to construct the reversed equation.)
        }
        return result.toString();
    }
}