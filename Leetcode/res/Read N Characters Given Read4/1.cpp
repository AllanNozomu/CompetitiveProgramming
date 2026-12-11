// Problem: Leetcode 157. Read N Characters Given Read4 (read-n-characters-given-read4)
// https://leetcode.com/problems/read-n-characters-given-read4
// Forward declaration of the read4 API.
int read4(char *buf);

class Solution {
public:
    /**
     * @param buf Destination buffer
     * @param n   Number of characters to read
     * @return    The number of actual characters read
     */
    int read(char *buf, int n) {
        int ret = 0;
        
        while(n > 0){
            int char_read = min(read4(buf), n);
            
            buf += char_read;
            ret += char_read;
            n -= char_read;
            
            if (char_read < 4) break;
        }
        
        return ret;
    }
};