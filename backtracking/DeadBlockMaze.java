package backtracking;

public class DeadBlockMaze {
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
    // with two direction , forward and downward
    static private void print(int sr,int sc,int er,int ec,String path, int[][] maze){
        if(sr>er||sc>ec) return;
        if(sr==er && sc==ec){
            System.out.println(path);
            return;
        }
        if(maze[sr][sc]==0) return;
        //right
        print(sr,sc+1,er,ec,path+"R",maze);
        //down
        print(sr+1,sc,er,ec,path+"D",maze);
    }
}
