package utilities;
public class HelperMethods {
    public static String leftShift(String s,int noOfTimes)
    {
        for(int i=0;i<noOfTimes;i++){
            s = s.substring(1,s.length()) + s.charAt(0);
        }
            
        return s;
    }
    public static StringBuffer exOr(StringBuffer s, StringBuffer t)
    {
        StringBuffer temp = new StringBuffer();
        for(int i=0;i<s.length();i++)
            temp.append((Integer.parseInt(s.charAt(i) + "") ^ Integer.parseInt(t.charAt(i) + "")));
        return temp;
    }
    public static StringBuffer exNor(StringBuffer s,StringBuffer t)
    {
        StringBuffer temp = new StringBuffer();
        for(int i=0;i<s.length();i++)
            temp.append(((Integer.parseInt(s.charAt(i) + "") ^ (Integer.parseInt(t.charAt(i) + ""))) == 1)?0:1);
        return temp;
    }
    public static StringBuffer rightPad(StringBuffer s,int noOfTimes)
    {
        for(int i=0;i<noOfTimes;i++)
            s.append("0");
        return s;
    }
    public static String leftPad(String s,int noOfTimes)
    {
        StringBuffer temp = new StringBuffer(s);
        for(int i=0;i<noOfTimes;i++){
            temp.insert(0,'0');
        }
        return temp.toString();
    }
    public static StringBuffer hexToBinary(String temp)
    {
        StringBuffer s = new StringBuffer(temp.toUpperCase());
        String table[] = {"0000","0001","0010","0011","0100","0101","0110","0111","1000","1001","1010","1011","1100","1101","1110","1111"};
        StringBuffer binary = new StringBuffer();
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i) >= 65)
                binary.append(table[s.charAt(i) - 55]);
            else
                binary.append(table[s.charAt(i) - 48]);
        }
        return binary;
    } 
    public static String binaryToHex(StringBuffer s)
    {
        StringBuffer hex = new StringBuffer();
        for(int i=0;i<s.length();i+=4)
        {
            if(s.substring(i,i+4).equals("0000"))
                hex.append(0);
            else if(s.substring(i,i+4).equals("0001"))
                hex.append(1);
            else if(s.substring(i,i+4).equals("0010"))
                hex.append(2);
            else if(s.substring(i,i+4).equals("0011"))
                hex.append(3);
            else if(s.substring(i,i+4).equals("0100"))
                hex.append(4);
            else if(s.substring(i,i+4).equals("0101"))
                hex.append(5);
            else if(s.substring(i,i+4).equals("0110"))
                hex.append(6);
            else if(s.substring(i,i+4).equals("0111"))
                hex.append(7);
            else if(s.substring(i,i+4).equals("1000"))
                hex.append(8);
            else if(s.substring(i,i+4).equals("1001"))
                hex.append(9);
            else if(s.substring(i,i+4).equals("1010"))
                hex.append('A');
            else if(s.substring(i,i+4).equals("1011"))
                hex.append('B');
            else if(s.substring(i,i+4).equals("1100"))
                hex.append('C');
            else if(s.substring(i,i+4).equals("1101"))
                hex.append('D');
            else if(s.substring(i,i+4).equals("1110"))
                hex.append('E');
            else if(s.substring(i,i+4).equals("1111"))
                hex.append('F');
        }
        return hex.toString();
    }   
    public static String decimalToBinary(int n)
    {
        String table[] = {"0000","0001","0010","0011","0100","0101","0110","0111","1000","1001","1010","1011","1100","1101","1110","1111"};
        return table[n];
    }
    public static StringBuffer asciiToHex(StringBuffer s)
    {
        StringBuffer temp = new StringBuffer();
        for(int i=0;i<s.length();i++){
            String temp1 = "";
            if(Integer.toString((int)s.charAt(i),16).length() == 1){
                temp1 = "0"+Integer.toString((int)s.charAt(i),16);
            }else{
                temp1 = Integer.toString((int)s.charAt(i),16);
            }
            temp.append(temp1);
        }
            
        return temp;
    }
    public static StringBuffer hexToAscii(StringBuffer s)
    {
        StringBuffer temp = new StringBuffer();
        for(int i=0;i<s.length()-1;i+=2)
                temp.append((char)Integer.parseInt(s.substring(i,i+2),16));
        return temp;
    }
    public static int[][] matrix16x4(int [] input){
		int[][] ans = new int[4][16];
		int temp =0;
		for(int i = 0 ; i< 4; i++){
			for(int j=0;j<16;j++){
				ans[i][j] = input[temp];
				temp++;
			}
		}
		return ans;
	}
}
