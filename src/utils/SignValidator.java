package utils;

import java.util.ArrayDeque;

public class SignValidator {
    
    public boolean isValid(String s){
        ArrayDeque<Character> pila = new ArrayDeque<>();

        for(char sig : s.toCharArray()){

            if(sig == '('){
                pila.push(sig);
            }else if(sig == '{'){
                pila.push(sig);
            }else if(sig == '['){
                pila.push(sig);
            }else if(sig == ')'){
                if(pila.isEmpty()){
                    return false;
                }
                if(pila.pop() != '('){
                    return false;
                }
            }else if(sig  == '}'){
                if(pila.isEmpty()){
                    return false;
                }
                if(pila.pop() != '{'){
                    return false;
                }
            }else if(sig  == ']'){
                if(pila.isEmpty()){
                    return false;
                }
                if(pila.pop() != '['){
                    return false;
                }
            }
            
        }

        if(pila.isEmpty()){
            return true;
        }else{
            return false;
        }

    }
}
