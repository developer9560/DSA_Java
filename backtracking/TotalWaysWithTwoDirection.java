package backtracking;



public class TotalWaysWithTwoDirection {
    static  int maze(int sr,int sc,int er,int ec){
        if(sr>er|| sc>ec) return  0;
        if(sr==er && sc==ec) return 1;
        int dowsyWays = maze(sr+1,sc,er,ec);
        int rightWasy = maze(sr,sc+1,er,ec);
        int total = dowsyWays+rightWasy;
        return total;
    }
    static void printWays(int sr, int sc, int er, int ec,String path){
        if(sr>er|| sc>ec) return  ;
        if(sr==er && sc==ec) {
            System.out.println(path);
            return;
        };
        printWays(sr+1,sc,er,ec,path+"D");//down
        printWays(sr,sc+1,er,ec,path+"R");

    }

    public static void main(String[] args) {
        int rows = 3;
        int col = 3;
        int count = maze(1,1,rows,col);
        System.out.println(count);
        printWays(1,1,rows,col,"");

    }
}
