class DigitSum1{
public static void main(String[] args){
DigitSum ds=new DigitSum();
int N=2015; 
int res=ds.findDigitSum(); //method call
System.out.println(res);
}
int findDigitSum(){ //method definition
int N=2231472,r=0,dsum=0;
while(N!=0){
r=N%10;
dsum=dsum+r;
N=N/10;
}
return dsum;
}
}