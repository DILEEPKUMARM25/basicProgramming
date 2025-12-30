package Number;

public class Num2 {

	 


static void natural(int N)
{
int sum=0;
sum=sum+(N*(N+1))/2;
System.out.println("sum of natural number "+sum);
}


static void natural1(int N)
{
int sum=0;
for (int i=N;i>=1;i--)
{
sum+=i;
}
System.out.println("sum of natural number "+sum);
}
 

static void nsum(int N)
{
int sum;
sum=N*(N+1)*(2*N+1)/6;
System.out.println("sum of natural number square "+sum);
}



static void naturalsum1(int N)
{
int sum=0;

for (int i=N;i>=1;i--)
{
sum=sum+(i*i);
}System.out.println("sum of natural number square "+sum);
}


static void ncub(int N)
{
int sum;
int a=(N*(N+1))/2;
sum=a*a;
System.out.println("sum of natural number cube "+sum);
}



static void cub(int N)
{
int sum=0;

for (int i=N;i>=1;i--)
{
sum=sum+(i*i*i);
}
System.out.println("sum of natural number cubes "+sum);
}


static void evenodd(int N)
{
int sum=0;
int sum1=0;
for (int i=N;i>=1;i--)
{ 
if(i%2==0)
sum=sum+i;
else
sum1=sum+i;
}
System.out.println("even n sum "+sum);
System.out.println("odd n sum  "+sum1);
}



static void digitsum(int a)
{
int sum=0;
while(a!=0)
{
int rem=a%10;
sum =sum+rem;
a=a/10;
}
System.out.println("all digit sum  "+sum);

if((sum%3==0)&&(sum%5==0))
System.out.println("given digit sum is div by 3 or 5   "+sum);
else 
System.out.println("given digit sum is not div by 3 or 5   "+sum);
}

static void simpint(int p,int r,int t)
{
 int i=(p*t*r)/100;
System.out.println("Simple interest is "+i);
}


static void table(int a)
{
for(int i=1;i<=10;i++)
{
System.out.println(a+"*"+i+"="+(a*i));
}
}

static void fact(int a)
{
int sum=1;
for(int i=a;i>1;i--)
{
sum=sum*i;
}
System.out.println(sum);
}

static void nmul(int N)
{
int mul=1;
int mul1=1;
for (int i=N;i>=1;i--)
{ 
if(i%2==0)
mul=mul*i;
else
mul1=mul1*i;
}
System.out.println("even n mul "+mul);
System.out.println("odd n mul  "+mul1);


// all digit
int mul2=1;
for(int i=N;i>1;i--)
{
mul2=mul2+i;
}

System.out.println("product of all digit "+mul2);

if((mul2%3==0)&&(mul2%5==0))
System.out.println("prodect of digit is div by 3 and 5 "+mul2);
else 
System.out.println("prodect of digit is not div by 3 and 5 "+mul2);
}

 static void distance(int x1,int x2,int y1, int y2)
{
int a=(x2-x1) ,b=(y2 -y1);
int c =((a*a)+(b*b))^(1/2);
System.out.println("distance is "+c);
}

 

static void arthamatic(int n, int a, int d)
{
int s=(n/2)*(2*a+(n-1)*d);
System.out.println("arthamatic progression is"+s);
}


static void numdiv(int a)
{
int mul=1;
int mul1=1;

for(int i=a;i>=1;i--)
{
if(i%4==0)
mul=mul*i;
if((i%3==0)&&(i%5==0))
mul1=mul1*i;

}

System.out.println("only div by 4 only is  "+mul);
System.out.println("only div by 3 and 5 only is  "+mul1);

}



static void root()
{
int a=2^2;
System.out.println(a);
}

public static void main(String[] args)
{
natural(6);
natural1(6);
nsum(26);
naturalsum1(26);
ncub(24);
cub(24);
evenodd(10);
digitsum(25833);
table(2);
fact(5);
nmul(7);
arthamatic(2,5,4);
numdiv(8);
distance(1,3,2,4);
root();

}


}
