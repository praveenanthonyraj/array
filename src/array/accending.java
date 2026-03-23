package array;

import java.util.Arrays;

public class accending {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//accending
//int temp;
//int []a= {34,2,4,98,0,4};
//	for(int i=0;i<a.length;i++) {
//		for(int j=i+1;j<a.length;j++)
//	if(a[i]>a[j]) {
//		temp=a[i];
//		a[i]=a[j];
//		a[j]=temp;
//	}
//	}
//		System.out.println(Arrays.toString(a));
//
		int[]arr= {1,2,3,4,5};
		int a=0;
		int temp;
		int b=arr.length-1;
		while (a<b) {
			temp=arr[a];
			arr[a]=arr[b];
			arr[b]=temp;
			a++;
			b--;
			
		}
		System.out.println(Arrays.toString(arr));
		}
}
