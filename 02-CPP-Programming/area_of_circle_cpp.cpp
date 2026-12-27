
#include <iostream>
#include <iomanip>

using namespace std;

class Circle
{
private:
    double radius;

public:
    void getData()
    {
        cout << "Enter the radius of the circle: ";
        cin >> radius;
    }

    double area()
    {
        return 3.141592653589793 * radius * radius;
    }

    void display()
    {
        cout << fixed << setprecision(2);
        cout << "Area of the circle = " << area() << endl;
    }
};

int main()
{
    Circle c;

    c.getData();
    c.display();

    return 0;
}
