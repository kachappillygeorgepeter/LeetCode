/*class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result=new ArrayList<>();
        
        if(numRows==1) {
            result.add(Arrays.asList(1));
            return result;
        }
        else if(numRows==2) {
            result.add(Arrays.asList(1));
            result.add(Arrays.asList(1,1));
            return result;
        }
        else {
            result.add(Arrays.asList(1));
            result.add(Arrays.asList(1,1));

        }
    }
}*/


class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> result=new ArrayList<>();

        for (int i=0; i<numRows; i++) {
            List<Integer> row=new ArrayList<>();
            for (int j=0; j<=i; j++) {
                if (j==0 || j==i)
                    row.add(1);
                else
                    row.add(result.get(i-1).get(j-1)+result.get(i-1).get(j));
            }
            result.add(row);
        }
        
        return result;
    }
}