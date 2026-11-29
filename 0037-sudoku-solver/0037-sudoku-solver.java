class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }
    public boolean solve(char[][] arr)
    {
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                if(arr[i][j]=='.')
                {
                    for(char ch='1';ch<='9';ch++)
                    {
                        boolean safe=true;
                        for(int k=0;k<9;k++)
                        {
                            if(arr[i][k]==ch || arr[k][j]==ch)
                            {
                                safe=false;
                                break;
                            }
                        }
                        int r=(i/3)*3;
                        int c=(j/3)*3;
                        for(int a=r;a<r+3;a++)
                        {
                            for(int b=c;b<c+3;b++)
                            {
                                if(arr[a][b]==ch)
                                {
                                    safe=false;
                                }
                            }
                        }
                        if(safe)
                        {
                            arr[i][j]=ch;
                            if(solve(arr))
                            {
                                return true;
                            }
                            arr[i][j]='.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}