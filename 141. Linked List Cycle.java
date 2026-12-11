//141. Linked List Cycle
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode tortuga = head;
        ListNode liebre = head;

        while (liebre != null && liebre.next != null) {

            tortuga = tortuga.next;
            liebre = liebre.next.next;
          
            if(tortuga == liebre){
                return true;
            }
        }
        return false;
    }
}
