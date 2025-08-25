package javacourse;

public class arrayusingmethhod {


public static void main(String[] args) {
	int arr[]= {1,2,3,4,5,6,7};

	for(int i:arr) {
		System.out.print(i+" ");

	}

	System.out.println();
	arr=deleteAtBegin(arr);
	display(arr);
	arr=deleteAtEnd(arr);
	display(arr);
	int pos=2;
	arr=deleteAtPos(arr,pos);
	display(arr);

 }

static void display(int arr[]) {

	for(int i:arr) {

		System.out.print(i+" ");

	}

	System.out.println();

}

static int[] deleteAtBegin(int arr[]) {

    int newarr[]=new int[arr.length-1];

    for(int i=1;i<arr.length;i++) {

    	newarr[i-1]=arr[i];

    }

    return newarr;

}

static int[] deleteAtEnd(int arr[]) {

   int newarr[]=new int[arr.length-1];

   for(int i=0;i<arr.length-1;i++) {

	   newarr[i]=arr[i];

   }

   return newarr;

}

static int[] deleteAtPos(int arr[],int pos)  {

   int newarr[]=new int[arr.length-1];

   if(pos<0 || pos>arr.length) {

	   System.out.println("enter valid number");

   }

   for(int i=0;i<pos;i++) {

	   newarr[i]=arr[i];

   }

   for(int i=pos+1;i<arr.length;i++) {

	   newarr[i-1]=arr[i];

   }




   return newarr;

}

}


