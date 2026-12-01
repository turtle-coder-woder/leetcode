package p150problems;

public class RomanToInteger {
    enum Roman {
        I('I', 1),
        V('V', 5),
        X('X', 10),
        L('L', 50),
        C('C', 100),
        D('D', 500),
        M('M', 1000);

        public char c;
        public int value;

        Roman(char c, int value) {
            this.c = c;
            this.value = value;
        }

        public static Roman getRomanByChar(Character c) {
            for (Roman r : Roman.values()) {
                if (r.c == c) {
                    return r;
                }
            }
            return null;
        }


    }

    public int romanToInt(String s) {
        Roman prevRoman = null;
        int ans=0;
        for(char c:s.toCharArray()){
            Roman currentRoman = Roman.findByChar(c);
            ans+=currentRoman.v;
            if(prevRoman!=null && prevRoman.v<currentRoman.v){
                ans-=(2*prevRoman.v);
            }
            prevRoman=currentRoman;
        }
        return ans;
    }
}
