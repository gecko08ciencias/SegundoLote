83.Remove Duplicates from Sorted List
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode actual = head;
        
        while(actual != null && actual.next != null){
            if(actual.val != actual.next.val){
               actual = actual.next;
               

            }else{actual.next= actual.next.next;}
        }
        return head;
    }
}
