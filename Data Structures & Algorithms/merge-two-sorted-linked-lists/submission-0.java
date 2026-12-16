/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        List<Integer> dynamicArray = new ArrayList<>();
        ListNode curr = list1;

        while(curr != null){
            dynamicArray.add(curr.val);
            curr = curr.next;
        }
        curr = list2;
        while(curr != null){
            dynamicArray.add(curr.val);
            curr = curr.next;
        }
        curr = dummy;
        Collections.sort(dynamicArray);
        for(int val : dynamicArray){
            curr.next = new ListNode(val);
            curr = curr.next;
        }
        return dummy.next;
    }
}