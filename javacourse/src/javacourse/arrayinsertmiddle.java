package javacourse;

public class arrayinsertmiddle {
 public static void main(String[] args) {
   
  int arr[]= {1,2,3,4,5};
  int pos=2;
  int val=10;
  int newarr[]=new int[arr.length+1];
  for(int i=0;i<pos;i++)
   newarr[i]=arr[i];
 
 newarr[pos]=val;
 for(int i=pos;i<arr.length;i++) {
  newarr[i+1]=arr[i];
  
 }
 for(int i=0;i<newarr.length;i++) {
  System.out.println(newarr[i]+" ");
 }

 }
}