package in.codedecode.demo;

public class Test {
	
	static void doIT(int x,int y,int m) {
		
		if(x==5) {
			m=y;
		}else {
			m=x;
		}
	}

	public static void main(String[] args) {
		int i=6,j=4,k=9;
		Test.doIT(i, j, k);
		System.out.println(k);
	}

}
