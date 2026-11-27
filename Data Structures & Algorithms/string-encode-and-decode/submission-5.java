class Solution {

    public String encode(List<String> strs) {
        StringBuilder toRet = new StringBuilder();

        for (String s: strs){
            String word = "#" + s.length() + "#" + s;
            toRet.append(word);
        }

        return toRet.toString();
    }

    public List<String> decode(String str) {    
        List<String> list = new ArrayList<String>();

        while (str.length() > 0){
            str = str.substring(1);
            int ind = str.indexOf("#");
            String s = str.substring(0, ind);
            int len = Integer.parseInt(s);

            str = str.substring(ind + 1);
            list.add(str.substring(0, len));
            str = str.substring(len);
        }
        

        return list; 
    }
}
