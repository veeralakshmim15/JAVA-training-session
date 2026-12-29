package college
public class student{
int r;
String name;
double a;
public student (int roll,String name,double avg)
{
r=roll;
n=name;
a=avg;
}
System.out.println("Student Rollno: "+r);
System.out.println("Student Name: "+n);
System.out.println("Student avg: "+a);
}
}

import college.*;
class Stud
{
public static void main (String arg[]){
Student s1=new Student(101,"Sabari",95.5);
s1.print;
}
}
}


CHAT 

SERVER



import java.net.*;
import java.io.*;
class chatServer
{
public static void main (String args[]) throws Exception
{
ServerSocket ss ;
DataInputStream uin ;
DataInputStream din ;
PrintStream p ;
Socket s ;
try
{
ss = new ServerSocket (1711) ;
s = ss.accept();
din = new DataInputStream (s.getInputStream() ) ;
uin = new DataInputStream (System.in) ;
p = new PrintStream (s.getOutputStream() ) ;
String str ;
String str1 ;
while(true)
{
str = din.readLine() ;
while ( !(str.equalsIgnoreCase("end") ) )
{
System.out.println ("Message from Client : " + str ) ;
System.out.print ("Enter the message : " ) ;
str1 = uin.readLine();
p.println(str1);
str = din.readLine();
}
}
}
catch(IOException e)
{
}
}
}



CLIENT
import java.net.*;
import java.io.*;
class chatClient
{
public static void main (String args[]) throws Exception
{
Socket s ;
DataInputStream dis;
PrintStream p;
InetAddress i = InetAddress.getLocalHost();
String msg ;
s = new Socket (i,1711) ;
dis = new DataInputStream(s.getInputStream());
p = new PrintStream(s.getOutputStream());
DataInputStream uin = new DataInputStream (System.in) ;
String str;
System.out.print( "Enter the message : " ) ;
str = uin.readLine();
while(!(str.equalsIgnoreCase("end")))
{
p.println(str);
msg=dis.readLine();
System.out.println( "Message from Server : " + msg ) ;
System.out.print( "Enter the message : " ) ;
str = uin.readLine() ;
}
}
}


import java.util.*;
class Main{
public static void main (String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int arr[]=new int[n];
for(int i=0;i<n;i++)
arr[i]=sc.nextInt();
int key=sc.nextInt();
for(int i=0;i<n;i++)
{
if(key==arr[i])
{
System.out.println("found :"+(i+1));
System.exit(0);
}

op:

6
3 4 5 6 7 8
4
found :2

tc:
o(n)


}
System.out.println("not found");
}
