#include<stdio.h>

void main()
{
   char ch;
   start:printf("This is example for goto\n");
         printf("Do you want to print once again[y/n]\n");
         scanf(" %c",&ch);
         if(ch=='y')
		      goto start;
         printf("The world has begun thousands of years ago\n");
}