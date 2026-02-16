import java.util.HashMap;
import java.util.Map;
class Solution2 {
public boolean containsNearbyDuplicate(int[] nums, int k) {
Map<Integer, Integer> map = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
if (map.containsKey(nums[i])) {
int diff = i - map.get(nums[i]);
if (diff <= k) {
return true;
}
}
// Always update the latest index
map.put(nums[i], i);
}
return false;
}
// Optional: main method for testing locally
public static void main(String[] args) {
Solution2 s = new Solution2();
int[] nums = {1, 2, 3, 1};
int k = 3;
System.out.println(s.containsNearbyDuplicate(nums, k)); // true
}
}