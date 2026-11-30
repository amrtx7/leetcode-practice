class Solution {
public:
    string concat(int a,int b){
        return to_string(a) + to_string(b);
    }
    string largestNumber(vector<int>& nums) {
        for(int i=0;i<nums.size();i++){
            for(int j=0;j<nums.size()-i-1;j++){
                if(concat(nums[j],nums[j+1]) < concat(nums[j+1],nums[j])) swap(nums[j],nums[j+1]);
            }
        }
        string res = "";
        for(auto x:nums){
            res+=to_string(x);
        }

if(res[0] == '0')
    return "0";
        return res;
    }
};