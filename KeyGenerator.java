import utilities.HelperMethods;

public class KeyGenerator implements Permutable{
    public StringBuffer key = new StringBuffer("133457799BBCDFF1");
    public StringBuffer K[] = new StringBuffer[16];
    int PC1[][] = {{57,49,41,33,25,17,9},
                    {1,58,50,42,34,26,18},
                    {10,2,59,51,43,35,27},
                    {19,11,3,60,52,44,36},
                    {63,55,47,39,31,23,15},
                    {7,62,54,46,38,30,22},
                    {14,6,61,53,45,37,29},
                    {21,13,5,28,20,12,4}};

    int PC2[][] = {{14,17,11,24,1,5},
                    {3,28,15,6,21,10},
                    {23,19,12,4,26,8},
                    {16,7,27,20,13,2},
                    {41,52,31,37,47,55},
                    {30,40,51,45,33,48},
                    {44,49,39,56,34,53},
                    {46,42,50,36,29,32}};

    int leftShifts[] = {1, 1, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 1}; 

    public KeyGenerator(){
        generateKey();
        System.out.println(K[15]);
    }

    public KeyGenerator(String key){
        this.key = new StringBuffer(key);
        generateKey();
    }

    public void generateKey()
    {
        String C,D;
        key = HelperMethods.hexToBinary(key.toString());
        key = permute(key,PC1);

        C = key.substring(0,28);
        D = key.substring(28);

        for(int i=0; i<16; i++)
        {
            C = HelperMethods.leftShift(C,leftShifts[i]);
            D = HelperMethods.leftShift(D,leftShifts[i]);
            K[i] = permute(new StringBuffer(C + D),PC2);
            // System.out.println((i+1) + " " + C);
            // System.out.println((i+1) + " " + D);
        }
    }

    @Override
    public StringBuffer permute(StringBuffer s, int matrix[][])
    {
        StringBuffer permutedString = new StringBuffer();
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                permutedString.append(s.charAt(matrix[i][j]-1));
            }
        }
        return permutedString;
    }
}
