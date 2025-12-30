package pattern;

public class Pyramid {
	public static void main(String[] args) {
		int n=5;
		for(int row=1;row<=n;row++)
		{
			for(int col=n;col>=1;col--)
			{
				if(row<=col)
				System.out.print(" "+row);
				else
					System.out.print(" ");	
			}
			System.out.println();
		}
	}
}
