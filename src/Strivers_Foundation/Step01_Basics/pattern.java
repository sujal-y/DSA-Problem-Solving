package Strivers_Foundation.Step01_Basics;
/**
 * Problem: patterns
 * Tracker: https://app.notion.com/p/Patterns-37b8d63dcb4580aa9fbbc41ab8fce19e?v=37a8d63dcb45807e9412000cc44b8c9d&source=copy_link
 * Time: $O(-)$
 * Space: $O(-)$
 */
public class pattern {
    public static void box(int height,int width){
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void left_triangle(int height){
        for (int i = 0; i < height; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();

        }
    }
    public static void left_triangle_with_number(int height){
        int n =1;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(n);
            }
            n++;
            System.out.println();

        }
    }
    public static void left_triangle_with_progressing_number(int height){
        int n = 1 ;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(n);
                n++;
            }
            n = 1;
            System.out.println();

        }
    }
    public static void reverse_left_triangle(int height){
        for (int i = 0; i < height; i++) {
            for (int j = height; j > i; j--) {
                System.out.print("*");
            }
            System.out.println();

        }
    }

    public static void reverse_left_triangle_with_number(int height){
        int n=1;
        for (int i = 0; i < height; i++) {
            for (int j = height; j > i; j--) {
                System.out.print(n);
                n++;
            }
            n=1;
            System.out.println();
        }

    }

    public static void centered_pyramid(int height){
        int local_height = height;
        int local_stars =1;
        for (int i = 0; i < height; i++) {

            for (int j = 1; j < local_height; j++) {
                System.out.print(" ");
            }
            local_height--;
            for (int j = 0; j < local_stars; j++) {
                System.out.print("*");
            }
            local_stars +=2;
            System.out.println();

        }

    }
    public static void reversed_centered_pyramid(int height){
        int highest_star_count = height + (height-1);


        int local_height = 0;
        for (int i = 0; i < height; i++) {

            for (int j = 0; j < local_height; j++) {
                System.out.print(" ");
            }
            local_height++;
            for (int j = 0; j < highest_star_count; j++) {
                System.out.print("*");
            }
            highest_star_count -=2;
            System.out.println();

        }

    }
    public static void diamond(int height) {
    centered_pyramid(height);
    reversed_centered_pyramid(height);
    }

    public static void base_left_triangle(int height) {
        left_triangle(height);
        reverse_left_triangle(height-1);
    }

    public static void left_triangle_with_0_and_1s(int height){
        int n = 1 ;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(n);
                if(n == 0){
                n++;}
                else{n--;}
            }
            if (i%2 == 0){
                n = 0;
            }
            else{
                n=1;
            }
            System.out.println();

        }
    }

    public static void double_tower(int height) {
        int gap = 2*(height-1);

        int n =1;
        for (int i = 0; i < height; i++) {
            //left triangle
            for (int j = 0; j <= i; j++) {
                System.out.print(n++);
            }
            //gap
            for (int j = 0; j <gap ; j++) {
                System.out.print(" ");
            }
            gap -=2;
            //right triangle
            for (int j = 0; j <= i; j++) {
                System.out.printf(String.valueOf(--n));
            }
            n=1;
            System.out.println();

        }

    }
    public static void pyramid_with_increasing_number_count(int height) {
        int num =1;
        for (int i = 0; i <= height; i++) {
            for (int j = 0; j < i; j++) {
                System.out.printf("%d ".formatted(num));
                num++;
            }
            System.out.println();

        }
    }






    public static void main(String[] args){
        box(3,4);
        left_triangle(5);
        left_triangle_with_number(5);
        left_triangle_with_progressing_number(5);
        reverse_left_triangle(5);
        reverse_left_triangle_with_number(5);
        centered_pyramid(5);
        reversed_centered_pyramid(5);
        diamond(5);
        base_left_triangle(5);
        left_triangle_with_0_and_1s(5);
        double_tower(4);
        pyramid_with_increasing_number_count(5);



       
    }
}
