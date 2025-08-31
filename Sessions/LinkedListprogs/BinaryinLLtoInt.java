package Sessions.LinkedListprogs;
  class ListNode {
      int val;
     ListNode next;
     ListNode() {}
     ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 }
 
public class BinaryinLLtoInt {
    public int getDecimalValue(ListNode head) {
        int result = head.val;
        while (head.next != null) {
            result = result * 2 + head.next.val;
            head = head.next;
        }
        return result;
    }
    public static void main(String[] args) {
    // Example: Linked list for binary 1011 (which is 11 in decimal)
    ListNode head = new ListNode(1,
                        new ListNode(0,
                            new ListNode(1,
                                new ListNode(1))));

    BinaryinLLtoInt obj = new BinaryinLLtoInt();
    int decimalValue = obj.getDecimalValue(head);
    System.out.println("Decimal value: " + decimalValue); // Output: 11
}
}