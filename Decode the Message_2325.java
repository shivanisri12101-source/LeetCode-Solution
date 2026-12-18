class Solution {
    public String decodeMessage(String key, String message) {
        HashMap<Character,Character>map=new HashMap<>();
        char ch='a';
        for(int i=0;i<key.length();i++){
            char c=key.charAt(i);
            if(c!=' '){
        if(!map.containsKey(c)){
            map.put(c,ch);
            ch++;
        }
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<message.length();i++){
            char c=message.charAt(i);
            if(c==' '){
                sb.append(' ');
            }
            else{
            sb.append(map.get(c));
            }
            }
             return sb.toString();
        }
    }
