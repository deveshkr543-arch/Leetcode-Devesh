package leetcode;
import java.util.*;
public class leet1 {
	public static void main(String[] args) {
		int[] nums= {2,2,2,1,2,2,1,2,2,2};
		int goal=2;
		int a=fun1(nums,goal);
		int b=fun2(nums,(goal-1));
		System.out.println(a-b);
	}
	public static int fun1(int[] nums,int goal){
        int l=0;
        int r=0;
        int count=0;
        int sum=0;
        while(r<nums.length){
            sum+=nums[r]%2;
            while(sum>goal){
                sum-=nums[l]%2;
                l++;
            }
            count=count+(r-l+1);
            r++;
        }
        return count;
    }
    public static int fun2(int[] nums,int goal){
        int l=0;
        int r=0;
        int count=0;
        int sum=0;
        while(r<nums.length){
            sum+=nums[r]%2;
            while(sum>goal){
                sum=sum-nums[l]%2;
                l++;
            }
            count=count+(r-l+1);
            r++;
        }
          return count;
    }


}
