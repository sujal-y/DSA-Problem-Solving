#include<stdio.h>
/**
 * Problem: Insertion sort
 * Tracker: https://app.notion.com/p/Patterns-37b8d63dcb4580aa9fbbc41ab8fce19e?v=37a8d63dcb45807e9412000cc44b8c9d&source=copy_link
 * Time: $O(n^2)$
 * Space: $O(1)$
 */

//swaps the positions of the 2 elements using pointers
void swap(int* a , int*b){
    int temp = *a;
    *a = *b;
    *b=temp;
}
//insertion sort: elements before current will be sorted
void insertion_sort(int array[],int size){

    for (int i = 0; i < size; ++i) {
        int j = i;
        while (j > 0 && array[j - 1] > array[j]) {
            swap(&array[j-1],&array[j]);
            j--;
        }
    }
}
//displays the array
void display(int array[],int size){
    printf("------The array ----\n");
    for (int i = 0; i < size; i++) {
        printf("%d  ",array[i]);
    }
    printf("\n------   END   ----\n");
}
int main(){
    int array[5] = {1, 5, 0, 3, 4};
    int size = 5;
    insertion_sort(array, size);
    display(array, size);
    return  0;
}