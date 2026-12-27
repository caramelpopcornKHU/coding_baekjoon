#include <iostream>
using namespace std;

int main()
{
	int n;
	
	cin >> n;
	int* x = new int[n];
	int* y = new int[n];
	for (int i = 0; i < n; i++)
		cin >> x[i] >> y[i];
	for (int i = 0; i < n; i++)
		cout << x[i] + y[i] << endl;
	
}