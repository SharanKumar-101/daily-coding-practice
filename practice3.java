/*Given three integers a, b, and c, print the greatest number among them followed by a newline character.

Examples:

Input: a = 10, b = 3, c = 2
Output: 10
Explanation: 10 is greatest among the three 
Input: a = -4, b = -3, c = -2
Output: -2
Explanation: -2 is greatest among the three
Constraints:

-109 ≤ a, b, c ≤ 109*/

#include <stdio.h>

int main() {
    int a, b, c;
    scanf("%d %d %d", &a, &b, &c);

    // code here
    if(a>b && a>c){
        printf("%d\n",a);
    }else if(b>c){
        printf("%d\n",b);
    }else{
        printf("%d\n",c);
    }

    return 0;
}
