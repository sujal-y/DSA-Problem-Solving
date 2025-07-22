#include <stdio.h>
//
// Created by Sujal Y on 23/07/2025.
//
int main(){
    int height =5;
    for (int i = 0; i < height; i++) {
        for (int j = 0; j <= i; j++) {
            printf("*");
        }
        printf("\n");
    }
return 0;
}
