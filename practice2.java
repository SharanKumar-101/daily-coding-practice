/*Given the first term a, the common difference d and an integer n of an arithmetic progression, find the sum of its first n terms.

Examples :

Input: n = 5, a = 1, d = 3
Output: 35
Explanation: the first 5 terms are 1, 4, 7, 10, 13, so the sum is 35.
Input: n = 3, a = 1, d = 2
Output: 9
Explanation: the first 3 terms are 1, 3, 5, so the sum is 9.
Constraints:

1 ≤ n ≤ 500
0 ≤ a, d ≤ 500*/

class Solution {
    public int sumOfAP(int n, int a, int d) {
        // code here
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=a;
            a+=d;
        }
        return sum;
    }
}
