package array;

import java.util.Iterator;

public class largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []a= {657,89,95794,949};
		int b =a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i]>b) {
				b=a[i];
			}
				
			
		}

	System.out.println(b);
	}
}
