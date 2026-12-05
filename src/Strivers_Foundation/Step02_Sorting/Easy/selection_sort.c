#include<stdio.h>
/**
 * Problem: selection sort
 * Tracker: https://app.notion.com/p/Patterns-37b8d63dcb4580aa9fbbc41ab8fce19e?v=37a8d63dcb45807e9412000cc44b8c9d&source=copy_link
 * Time: $O(n^2)$
 * Space: $O(1)$
 */

void swap(int *x ,int*y){
    int temp = *x;
    *x = *y;
    *y=temp;
}

//selection sort: puts smallest elements in order in the first
void selection_sort(int array[],int size){
    int min_element_index = 0;

    for (int i = 0; i < size; i++) {
        min_element_index =i;
        for (int j = i+1; j < size; j++) {
            if(array[j]<array[min_element_index]){
                min_element_index = j;
            }
        }
        swap(&array[i], &array[min_element_index]);
    }
}
void display(int array[],int size){
    printf("------The array ----\n");
    for (int i = 0; i < size; i++) {
        printf("%d  ",array[i]);
    }
    printf("\n------   END   ----\n");
}
int main(){
    int array[5] = {1, 5, 6, 3, 4};
    int size = 5;
    selection_sort(array, size);
    display(array, size);
    return  0;
}