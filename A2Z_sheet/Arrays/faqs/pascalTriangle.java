package java.A2Z_sheet.Arrays.faqs;
import java.util.ArrayList;
import java.util.List;

public class pascalTriangle {
    

// for extreme brute force solution, factrial is used, not prefered
    // long factorial(int n){

    //     long fact = 1;
    //     for(int i = 2; i<=n; i++){
    //         fact *= i;
    //     }
    //     return fact;
    // }

    int combination(int n, int r){
        // using the fact that in combination, several portions of numr and denr get cancelled out
        // it can be calculated with significantly less no. of loops

        int res = 1;
        for(int i = 0; i<r; i++){
            res *= (n-i);
            res /= i+1;
        }

        return res;
    }

    /// list of all rows
    public List<List<Integer>> pascalTriangle_I(int numRows) {
        
        List<List<Integer>> ans = new ArrayList<>();
        for(int i =0; i< numRows; i++){
            List<Integer> list = new ArrayList<>();
            for(int j = 0; j<=i; j++){
                list.add(combination(i,j));
            }
            ans.add(list);
        }
        return ans;
    }



    // just the given row
    
    public List<Integer> pascalTriangle_II(int rowIndex) {
        
        List<Integer> ans = new ArrayList<>();
        for(int i =0; i<=rowIndex; i++){
            ans.add(combination(rowIndex,i));
        }

        return ans;
    }
}
