#include <stdio.h>
#include <stdlib.h>
#include <math.h>

//2. Add Two Numbers
//You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order,
//and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.
//You may assume the two numbers do not contain any leading zero, except the number 0 itself.

// Definition for singly-linked list.
struct ListNode {
    int val;
    struct ListNode *next;
};
// Helper function to create a linked list from an array
struct ListNode* createList(int* arr, int size) {
    if (size == 0) return NULL;
    struct ListNode* head = (struct ListNode*)malloc(sizeof(struct ListNode));
    head->val = arr[0];
    head->next = NULL;
    struct ListNode* curr = head;
    for (int i = 1; i < size; i++) {
        curr->next = (struct ListNode*)malloc(sizeof(struct ListNode));
        curr = curr->next;
        curr->val = arr[i];
        curr->next = NULL;
    }
    return head;
}

// // --- Hits overflow WRONG ---
// struct ListNode* addTwoNumbers(struct ListNode* l1, struct ListNode* l2) {
//     int Aarray[100];
//     int Barray[100];
//
//     int numA =0;
//     int numB =0;
//
//     struct ListNode* temp = l1;
//
//     int i =0;
//     while (temp -> next != NULL){
//         Aarray[i] = temp->val;
//         i++;
//         temp = temp->next;
//     }
//     Aarray[i] = temp->val;
//
//     for (int k = i; k >=0 ; k--) {
//         numA += Aarray[k] * pow(10, k);
//     }
//
//     struct ListNode* temp2 = l2;
//
//     int j =0;
//     while (temp2 -> next != NULL){
//         Barray[j] = temp2->val;
//         j++;
//         temp2 = temp2->next;
//     }
//     Barray[j] = temp2->val;
//
//     for (int k = j; k >=0 ; k--) {
//         numB += Barray[k] * pow(10, k);
//     }
//
//     int sum = numA+numB;
//
//     int finalArray[100];
//     int k =0;
//     while (sum > 0) {
//         finalArray[k] = sum %10;
//         k++;
//         sum /= 10;
//
//     }
//     if (k == 0) {
//         struct ListNode* head = (struct ListNode*)malloc(sizeof(struct ListNode));
//         head->val = 0;
//         head->next = NULL;
//         return head;
//     }
//     struct ListNode* head = (struct ListNode*)malloc(sizeof(struct ListNode));
//     head->val = finalArray[0];
//     head->next = NULL;
//     struct ListNode* curr = head;
//     for (int i = 1; i < k; i++) {
//         curr->next = (struct ListNode*)malloc(sizeof(struct ListNode));
//         curr = curr->next;
//         curr->val = finalArray[i];
//         curr->next = NULL;
//     }
//     return head;
// }

// --- fUNCTION ---
struct ListNode* addTwoNumbers(struct ListNode* l1, struct ListNode* l2) {

    struct ListNode head ;
    head.next = NULL;

    struct ListNode* temp = &head;

    int carry=0;
    int int_sum =0;

    while (l1 != NULL || l2 != NULL  || carry != 0) {

        if (l1 != NULL && l2 != NULL) {
            int_sum = l1 ->val +l2->val +carry;

        }
        else if (l1 != NULL && l2 == NULL) {
            int_sum = l1 ->val +carry;
        }
        else if (l1 == NULL && l2 != NULL){
            int_sum = l2->val +carry;
        }
        else {
            int_sum = carry;
        }
        carry =0;
        if (int_sum >= 10) {
            carry = 1;
            int_sum -=10;
        }

        struct ListNode* newNode = (struct ListNode*)malloc(sizeof(struct ListNode));
        newNode->val = int_sum;
        newNode->next = NULL;

        temp->next = newNode;
        temp = temp->next;

        if (l1 != NULL) l1 = l1->next;
        if (l2 != NULL) l2 = l2->next;
    }
    return head.next;
}



// Helper function to print the linked list
void printList(struct ListNode* node) {
    while (node != NULL) {
        printf("%d", node->val);
        if (node->next != NULL) printf(" -> ");
        node = node->next;
    }
    printf("\n");
}

int main() {
    // Example: 342 + 465
    // Represented as (2 -> 4 -> 3) + (5 -> 6 -> 4)
    int arr1[] = {9};
    int arr2[] = {1,9,9,9,9,9,9,9,9,9};

    struct ListNode* l1 = createList(arr1, 1);
    struct ListNode* l2 = createList(arr2, 10);

    printf("List 1: ");
    printList(l1);
    printf("List 2: ");
    printList(l2);

    struct ListNode* result = addTwoNumbers(l1, l2);

    printf("Result: ");
    printList(result);

    return 0;
}