package com.basics;

public class TwoDimensionalArray {
    /* Two Dimensional Array [x & Y]
    Syntax: Non literal
    datatype[][] variableName = new datatype[rowSize][colSize]; 3 X 3
    or
    datatype variableName[][] = new datatype[rowSize][colSize];
r/c   1         2        3
1     10[0,0]  20[0,1]  30 [0,2]
2     40[1,0]  50[1,1]  60 [1,2]
3     70[2,0]  80[2,1]  90 [2,2]
     */
    public void nonLiteralForm(){
        int map[][] = new int[3][3];
        map[0][0] = 10;
        map[0][1] = 20;
        map[0][2] = 30;

            map[1][0] = 40;
            map[1][1] = 50;
            map[1][2] = 60;

                map[2][0] = 70;
                map[2][1] = 80;
                map[2][2] = 90;

        System.out.println(map[1][1]);   //50

        System.out.println("Total number of rows: "+map.length);
        System.out.println("Total number of col: "+map[0].length);

        for(int r =0; r <map.length;r++){//r = 0,1,2,3
            for(int c = 0;c < map[r].length;c++){ //c =0,1,2
                System.out.print(map[r][c]+"    ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        TwoDimensionalArray tdA = new TwoDimensionalArray();
        tdA.literalForm();
    }


    public void literalForm(){
        int map[][] = {{10,20,30,40,50},{60,70,80,90},{70,80,90}};
        System.out.println(map[2][1]); //80
        System.out.println("Total number of rows: "+map.length);
        System.out.println("Total number of col: "+map[0].length);

        for(int r =0; r <map.length;r++){//r = 0,1,2,3
            for(int c = 0;c < map[r].length;c++){ //c =0,1,2
                System.out.print(map[r][c]+"    ");
            }
            System.out.println();
        }
    }
}
