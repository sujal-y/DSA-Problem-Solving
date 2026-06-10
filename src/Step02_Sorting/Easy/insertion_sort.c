#include<stdio.h>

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