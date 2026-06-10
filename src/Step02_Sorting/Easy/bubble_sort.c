#include<stdio.h>

//swaps the positions of the 2 elements using pointers
void swap(int* a , int*b){
    int temp = *a;
    *a = *b;
    *b=temp;
}
//bubble sort: largest element is pushed to the end
void bubble_sort(int array[],int size){
    int largest_index;
    for (int i = 0; i < size; ++i) {
        for (int j = 0; j < size-i-1; ++j) {
            if(array[j]>array[j+1]){
                swap(&array[j],&array[j+1]);
            }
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
    int array[5] = {1, 5, 6, 3, 4};
    int size = 5;
    bubble_sort(array, size);
    display(array, size);
    return  0;
}