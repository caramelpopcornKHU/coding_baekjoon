#include <iostream>
using namespace std;

int main()
{
	int a, b;
	
	cin >> a >> b;
	if (b - 45 < 0)
	{
		b = 15+b;
		if (a == 0)
		{
			a = 23;
		}
		else
			--a;
		cout << a << ' ' << b;
	}
	else
	{
		b = b - 45;
		cout << a << ' ' << b;
	}
}