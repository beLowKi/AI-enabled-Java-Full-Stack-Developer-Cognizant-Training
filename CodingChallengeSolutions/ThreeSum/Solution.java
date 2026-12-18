package ThreeSum;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Arrays;
import java.util.Set;
import java.util.Map;

class Solution {

    // Returns all unique pairs in an array that add to the given value
    public Set<List<Integer>> twoSums( int[] nums, int target ) {
        
        Set<List<Integer>> tuples = new HashSet<>();
        Map<Integer, Integer> numMap = new HashMap<>();

        for ( int i = 0; i < nums.length; i++ ) {
            int complement = target - nums[i];
            if ( numMap.containsKey(complement) ) {
                List<Integer> tuple = new ArrayList<>(List.of(
                    complement, 
                    nums[i]
                ));
                
                Collections.sort(tuple);

                tuples.add(tuple);
                continue;
            }

            numMap.put(nums[i], i);
        }

        return tuples;

    }

    public List<List<Integer>> threeSum(int[] nums)   {
        
        // Unique 3-sum tuples
        Set<List<Integer>> tuples = new HashSet<>();

        for ( int i = 0; i < nums.length; i++ ) {

            final int value = nums[i];

            // Gets all unique pairs whose sum with this number is 0
            Set<List<Integer>> twoSumPairs = twoSums(
                Arrays.copyOfRange(nums, i + 1, nums.length),
                -value
            );

            if ( twoSumPairs.size() <= 0 ) {
                continue;
            }

            // Adding number and sorting
            // so "tuples" set filters out duplicates
            twoSumPairs.forEach(p -> {
                p.add(0, value);
                Collections.sort(p);
            });

            tuples.addAll(twoSumPairs);

        }

        return tuples.stream().toList();

    }
}