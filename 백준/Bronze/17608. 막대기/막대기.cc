#include <iostream>
using namespace std;

int main()
{
	int n,p,ct=1;
	cin >> n;
	int* arr = new int[n];
	for (int i = 0; i < n; i++)
		cin >> arr[i];
	p = arr[n - 1];

	for (int i = n - 2; i > -1; i--)
	{
		if (arr[i] > p)
		{
			p = arr[i];
			ct++;
		}
	}
	cout << ct;
}