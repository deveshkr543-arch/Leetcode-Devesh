package leetcode;
import java.util.*;
public class leet3 {
	public static void main(String[] args) {
		int nums[]= {1,2,1,2,3};
		 int n=nums.length;
	       int l=0;
	       int r=0;
	       int count=0;
	       int k=2;
	       HashMap<Integer,Integer>mpp=new HashMap<>();
	       while(r<n){
	       mpp.put(nums[r],mpp.getOrDefault(nums[r],0)+1);
	        while(mpp.size()>k){
	            mpp.put(nums[l],mpp.get(nums[l])-1);
	           if(mpp.get(nums[l])==0){
	            mpp.remove(nums[l]);
	           }
	           l++;
	        }
	        if(mpp.size()==k){
	            count++;
	        }
	        r++;

	       } 
	       System.out.println(count);
	}

}
