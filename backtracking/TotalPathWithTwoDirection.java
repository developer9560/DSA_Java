package backtracking;

public class TotalPathWithTwoDirection {

    static  int maze (int firstRow, int firstColumn, int lastRow,int lastColumn){
        if(firstRow>lastRow ||  firstColumn>lastColumn) return 0;
        if(firstRow ==lastRow || firstColumn==lastColumn)return 1;
        int rightWays = maze(firstRow,firstColumn+1,lastRow,lastColumn);
        int downWays = maze(firstRow+1,firstColumn,lastRow,lastColumn);
        int total = rightWays+downWays;
        return total;
    }
    static void printPath(int fR,int fC,int lR,int lC, String s){
        if(fR>lR || fC>lC) return;
        if(fR==lR && fC == lC){
            System.out.println(s);
            return;
        }
        //go right;
        printPath(fR,fC+1,lR,lC,s+"R");
        //go down
        printPath(fR+1,fC,lR,lC,s+"D");
    }
    public static void main(String[] args) {
        int row = 5;
        int col = 5;
        printPath(1,1,row,col,"");
        System.out.println("Total ways to rach desitantion "+ maze(1,1,row,col));
    }

}
