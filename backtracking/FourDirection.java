package backtracking;

public class FourDirection {
    static void printPath(int sr,int sc,int er, int ec,String s, boolean[][] isVisited)
    {   if(sr<0||sc<0) return;//preventing the negative index
        if(sr>er||sc>ec) return;//preventing the out of index
        if(isVisited[sr][sc]) return; //if visited then return
        if(sr==er&&sc==ec){
            System.out.println(s);
            return;
        }

        isVisited[sr][sc] = true;
        // go right
        printPath(sr,sc+1,er,ec,s+"R",isVisited);
        //go down
        printPath(sr+1,sc,er,ec,s+"D", isVisited);
        //go left
        printPath(sr-1,sc,er,ec,s+"L",isVisited);
        //go up
        printPath(sr,sc-1,er,ec,s+"U",isVisited);

    }

    static void printPathByBacktracking(int sr,int sc,int er, int ec,String s, boolean[][] isVisited)
    {   if(sr<0||sc<0) return;//preventing the negative index
        if(sr>er||sc>ec) return;//preventing the out of index
        if(isVisited[sr][sc]) return; //if visited then return
        if(sr==er&&sc==ec){
            System.out.println(s);
            return;
        }

        isVisited[sr][sc] = true;
        // go right
        printPathByBacktracking(sr,sc+1,er,ec,s+"R",isVisited);
        //go down
        printPathByBacktracking(sr+1,sc,er,ec,s+"D", isVisited);
        //go left
        printPathByBacktracking(sr-1,sc,er,ec,s+"L",isVisited);
        //go up
        printPathByBacktracking(sr,sc-1,er,ec,s+"U",isVisited);

        isVisited[sr][sc] = false;
    }

    public static void main(String[] args) {
        int row = 3;
        int col = 3;
        boolean[][] isVisited = new boolean[row][col];
        printPath(0,0,row-1,col-1,"",isVisited);
//        System.out.println("by backtracking");
//        System.out.println();
//        printPathByBacktracking(0,0,row-1,col-1,"",isVisited);
    }
}
