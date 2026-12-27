#include <iostream>
using namespace std;

int main()
{
	int x,y;
	int f, s, t;
	cin >> x;
	cin >> y;

	f = y % 10;
	s = (y % 100) - f;
	t = y - (y % 100);
	cout << x * f << endl;
	cout << (x * s)/10 << endl;
	cout << (x * t)/100 << endl;
	cout << x * y << endl;
	
}