#include <stdio.h>

#define PI 3.141592653589793

/* Function declaration */
double area(double radius);

int main(void)
{
    double r, res;

    printf("Enter the radius of the circle: ");
    scanf("%lf", &r);

    /* Function call */
    res = area(r);

    printf("Area of the circle = %.2f\n", res);

    return 0;
}

/* Function definition */
double area(double radius)
{
    return PI * radius * radius;
}
