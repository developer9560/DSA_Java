package backtracking;

public class DeadBlockWithFourDirections {
    public static void main(String[] args) {
        int rows = 4;
        int cols = 6;
        int[][] maze = {
                {1,0,1,1,1,1},
                {1,1,1,1,0,1},
                {0,1,1,1,1,1},
                {0,0,1,0,1,1}
        };
        print(0,0,rows-1,cols-1,"", maze);
    }
    // with four direction ,using backtracking
    static private void print(int sr,int sc,int er,int ec,String path, int[][] maze){
        if(sr<0 || sc<0) return;
        if(sr>er||sc>ec) return;
        if(sr==er && sc==ec){
            System.out.println(path);
            return;
        }
        if(maze[sr][sc]==0) return;
        if(maze[sr][sc]==-1) return;// already visited
        maze[sr][sc]=-1;
        //right
        print(sr+1,sc,er,ec,path+"R",maze);
        //down
        print(sr,sc+1,er,ec,path+"D",maze);
        print(sr-1,sc,er,ec,path+"L",maze);
        print(sr,sc-1,er,ec,path+"U",maze);
        maze[sr][sc]=1;
    }
}
