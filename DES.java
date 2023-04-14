import java.util.regex.Matcher;
import java.util.regex.Pattern;

import utilities.HelperMethods;

public class DES implements Permutable{
    private KeyGenerator key = new KeyGenerator();
	private int len;
    private int IP[][] = {{58,50,42,34,26,18,10,2},
                        {60,52,44,36,28,20,12,4},
                        {62,54,46,38,30,22,14,6},
                        {64,56,48,40,32,24,16,8},
                        {57,49,41,33,25,17,9,1},
                        {59,51,43,35,27,19,11,3},
                        {61,53,45,37,29,21,13,5},
                        {63,55,47,39,31,23,15,7}};
	private int eBit[][] = {{32,1,2,3,4,5},
                        {4,5,6,7,8,9},
                        {8,9,10,11,12,13},
                        {12,13,14,15,16,17},
                        {16,17,18,19,20,21},
                        {20,21,22,23,24,25},
                        {24,25,26,27,28,29},
                        {28,29,30,31,32,1}};
	private int sBox[][][] = {{{14,4,13,1,2,15,11,8,3,10,6,12,5,9,0,7},
                            {0,15,7,4,14,2,13,1,10,6,12,11,9,5,3,8},
                            {4,1,14,8,13,6,2,11,15,12,9,7,3,10,5,0},
                            {15,12,8,2,4,9,1,7,5,11,3,14,10,0,6,13}},
                        {{15,1,8,14,6,11,3,4,9,7,2,13,12,0,5,10},
                            {3,13,4,7,15,2,8,14,12,0,1,10,6,9,11,5},
                            {0,14,7,11,10,4,13,1,5,8,12,6,9,3,2,15},
                            {13,8,10,1,3,15,4,2,11,6,7,12,0,5,14,9}},
                        {{10,0,9,14,6,3,15,5,1,13,12,7,11,4,2,8},
                            {13,7,0,9,3,4,6,10,2,8,5,14,12,11,15,1},
                            {13,6,4,9,8,15,3,0,11,1,2,12,5,10,14,7},
                            {1,10,13,0,6,9,8,7,4,15,14,3,11,5,2,12}},
                        {{7,13,14,3,0,6,9,10,1,2,8,5,11,12,4,15},
                            {13,8,11,5,6,15,0,3,4,7,2,12,1,10,14,9},
                            {10,6,9,0,12,11,7,13,15,1,3,14,5,2,8,4},
                            {3,15,0,6,10,1,13,8,9,4,5,11,12,7,2,14}},
                        {{2,12,4,1,7,10,11,6,8,5,3,15,13,0,14,9},
                            {14,11,2,12,4,7,13,1,5,0,15,10,3,9,8,6},
                            {4,2,1,11,10,13,7,8,15,9,12,5,6,3,0,14},
                            {11,8,12,7,1,14,2,13,6,15,0,9,10,4,5,3}},
                        {{12,1,10,15,9,2,6,8,0,13,3,4,14,7,5,11},
                            {10,15,4,2,7,12,9,5,6,1,13,14,0,11,3,8},
                            {9,14,15,5,2,8,12,13,7,0,4,10,1,13,11,6},
                            {4,3,2,12,9,5,15,10,11,14,1,7,6,0,8,13}},
                        {{4,11,2,14,15,0,8,13,3,12,9,7,5,10,6,1},
                            {13,0,11,7,4,9,1,10,14,3,5,12,2,15,8,6},
                            {1,4,11,13,12,3,7,14,10,15,6,8,0,5,9,2},
                            {6,11,13,8,1,4,10,7,9,5,0,15,14,2,3,12}},
                        {{13,2,8,4,6,15,11,1,10,9,3,14,5,0,12,7},
                            {1,15,13,8,10,3,7,4,12,5,6,11,0,14,9,2},
                            {7,11,4,1,9,12,14,2,0,6,10,13,15,3,5,8},
                            {2,1,14,7,4,10,8,13,15,12,9,0,3,5,6,11}}};
	private int P[][] = {{16,7,20,21},
                        {29,12,28,17},
                        {1,15,23,26},
                        {5,18,31,10},
                        {2,8,24,14},
                        {32,27,3,9},
                        {19,13,30,6},
                        {22,11,4,25}};
	private int IPInverse[][] = {{40,8,48,16,56,24,64,32},
                                {39,7,47,15,55,23,63,31},
                                {38,6,46,14,54,22,62,30},
                                {37,5,45,13,53,21,61,29},
                                {36,4,44,12,52,20,60,28},
                                {35,3,43,11,51,19,59,27},
                                {34,2,42,10,50,18,58,26},
                                {33,1,41,9,49,17,57,25}};

    @Override
    public StringBuffer permute(StringBuffer s, int matrix[][]){
        StringBuffer permutedString = new StringBuffer();
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix[0].length;j++)
                permutedString.append(s.charAt(matrix[i][j]-1));
        }
        return permutedString;
    }

    private String encode(String text)
	{
		StringBuffer M;
		StringBuffer L,R,temp;
        /**
         * The first permutation of the 64 bit block of data and then dividing the permutated message into 2 parts i.e. left and rights
         */
		M = permute(HelperMethods.hexToBinary(text),IP);
		L = new StringBuffer(M.substring(0,32));
		R = new StringBuffer(M.substring(32));
		temp = L;
        /**
         * According to the algorithm Ln = Rn-1 and Rn = Ln-1 exor f(Rn-1,Kn)
         * for example i = 2 hai toh R mein mera R1 hoga toh Left will be R1 and then R = f(R, k[i])
         *                                                                                  ^
         *                                                                                  |
         *                                                                          isme mera r1 stored
         * then we will perform exor on the result of fFunction with the previous L i.e. stored in temp(L1)
         * 
         */
		for(int i=0;i<16;i++)
		{
			L = R;
			R = fFunction(R,key.K[i]);
			R = HelperMethods.exOr(R,temp);
			temp = L;
		}
		M = permute(R.append(L),IPInverse);
		text = HelperMethods.binaryToHex(M);
		
		return (text.toString());
	}
    /**
     * @param R - this argument is right part of our message
     * @param K - key
     * @return - final right part after calculation
     * According to our algorithm to calculate R part first we are supposed to perform permutation with EBit table then exOr with appropriate key and the perform s box permutation and then perform permutation on the output which we got from the permutation of 8 s-boxes and thats it our right part is ready
     */
    private StringBuffer fFunction(StringBuffer R,StringBuffer K)
	{
		R = permute(R,eBit);
		R = HelperMethods.exOr(R,K);
		R = sBoxPermute(R);
		R = permute(R,P);
		return R;
	}

    private StringBuffer sBoxPermute(StringBuffer s)
	{
		StringBuffer temp = new StringBuffer();
		for(int i=0,j=0;i<8;i++,j+=6){
            int row = Integer.parseInt(HelperMethods.binaryToHex(new StringBuffer(HelperMethods.leftPad(s.charAt(j) + "" + s.charAt(j+5), 2))));
            int col = Integer.parseInt(s.substring(j+1,j+5),2);
            
            temp.append(HelperMethods.decimalToBinary(sBox[i][row][col]));
        }
		return temp;
	}

    public String verifyAndEncryptMessage(String message)
	{
		StringBuffer text = new StringBuffer(message);
		text = HelperMethods.asciiToHex(text);
		len = text.length();
        /**
         * As according to the algo the length of hexadecimal digits should be multiple of 16
         * If it is not multiple of 16 then rightpad the required no of bits by 0's
         */
		if(text.length()%16 != 0){
            int validMultipleOf16 = 16*(int)Math.ceil((double)text.length()/16);
            int noOfDigitsToBePadded = validMultipleOf16-text.length();
            text = HelperMethods.rightPad(text, noOfDigitsToBePadded);
        }
		Matcher matcher = Pattern.compile(".{16}").matcher(text);
        /**
         * Now we are supposed to encode the 64 bit block of data thats why we are extracting 16 hexadecimal digits from the above stringbuffer(text)
         */
		while(matcher.find()){
            text.replace(matcher.start(),matcher.end(),encode(text.substring(matcher.start(),matcher.end())));
        }
        return HelperMethods.hexToAscii(text).toString();
	}

    private String decode(String cipherText)
	{
		StringBuffer L,R,M,temp;
		M = HelperMethods.hexToBinary(cipherText);
		M = repermute(M,IPInverse);
		L = new StringBuffer(M.substring(32));
		R = new StringBuffer(M.substring(0,32));
		temp = R;
		for(int i=15;i>=0;i--)
		{
			R = L;
			L = fFunction(L,key.K[i]);
			L = HelperMethods.exOr(L,temp);
			temp = R;
		}
		M = L.append(R);
		M = repermute(M,IP);
		cipherText = HelperMethods.binaryToHex(M);
		
		return (cipherText.toString());
	}

    private StringBuffer repermute(StringBuffer s,int matrix[][])
	{
		StringBuffer repermutedString = new StringBuffer();
		for(int i=0;i<matrix.length*matrix[0].length;i++)
			repermutedString.append(0);
		for(int i=0,k=0;i<matrix.length;i++)
		{
			for(int j=0;j<matrix[0].length;j++,k++)
				repermutedString.setCharAt(matrix[i][j]-1,s.charAt(k));
		}
		return repermutedString;
	}

    public String decrypt(String t)
	{
		StringBuffer text = new StringBuffer(t);
		text = HelperMethods.asciiToHex(text);
		Matcher get16 = Pattern.compile(".{16}").matcher(text);
		while(get16.find())
			text.replace(get16.start(),get16.end(),decode(text.substring(get16.start(),get16.end())));
		text.setLength(len);
		text = HelperMethods.hexToAscii(text);
		
		return text.toString();
	}
}
