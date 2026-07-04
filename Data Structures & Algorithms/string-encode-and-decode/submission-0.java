class Solution {
    // Encodes a list of strings to a single string
    public String encode(List<String> strs) {

        if(strs.isEmpty()) return "";

        StringBuilder encoded = new StringBuilder();
        for (String str : strs) {
            // Append length + delimiter + the actual string
            encoded.append(str.length()).append("#").append(str);
        }
        return encoded.toString();
    }

    // Decodes a single string back to a list of strings
    public List<String> decode(String str) {
        
        List<String> decoded = new ArrayList<>();
        int i = 0;
        
        while (i < str.length()) {
            // 1. Find the delimiter to know where the length ends
            int hashIdx = str.indexOf('#',i);
            
            // 2. Extract the length and convert to integer
            int length = Integer.parseInt(str.substring(i, hashIdx));
            
            // 3. Move the pointer to the start of the actual string
            i = hashIdx + 1;
            
            // 4. Capture the string using the length
            decoded.add(str.substring(i, i + length));
            
            // 5. Move the pointer to the start of the next length prefix
            i += length;
        }
        
        return decoded;
    }
}