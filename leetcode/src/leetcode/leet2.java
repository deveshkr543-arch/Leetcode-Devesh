package leetcode;
import java.util.*;
public class leet2 {
	public static void main(String[] args) {
		int[] cardPoints= {1,2,3,4,5,6,1};
		  int n=cardPoints.length;
		    int k=3;
	        int l=0;
	        int r=0;
	        int sum=0;
	        int maxi=0;
	        while(r<n){
	            sum+=cardPoints[r];
	            
//	            if((r-l+1)==k){
//	                maxi=Math.max(maxi,sum);
//	            }
	            while((r-l+1)==k){
	            	maxi=Math.max(maxi,sum);
	                sum-=cardPoints[l];
	                l++;
	            }
	            r++;

	        }
	        System.out.println(maxi);
	        
	}

}
