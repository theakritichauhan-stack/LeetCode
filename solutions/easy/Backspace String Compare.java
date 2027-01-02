// Title: Backspace String Compare
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/backspace-string-compare/



        }
        for(char a : t.toCharArray()){
            if(a=='#'){
                if(!st2.isEmpty())
                    st2.pop();
            }
            
            else
                st2.push(a);


