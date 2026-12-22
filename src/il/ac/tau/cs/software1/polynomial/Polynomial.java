package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;


/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.

	private double[] Poly;
	private int Degree;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.Poly=new double[1];
		this.Degree=0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		int i=findDegree(coefficients);
		if (i==-1)
		{
			this.Poly=new double[1];
			this.Degree=0;
		}
		else
		{
			this.Poly=Arrays.copyOf(coefficients, i+1);
			this.Degree=i;
		}
	}

	private int findDegree(double[] array){
		int i=array.length-1;
		while(i>-1&&array[i]==0)
		{
			i--;
		}
		return i;
	}

	

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return Degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {

		if (n>Degree)
			return 0.0;
		return this.Poly[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n>Degree)
		{
			if (c==0)
				return;
			double[] newPoly = new double[n+1];
			for (int i=0;i<=Degree;i++)
			{
				newPoly[i]=getCoefficient(i);
			}
			this.Degree=n;
			newPoly[n]=c;
			this.Poly=newPoly;
		}
		else if (n==Degree&&c==0)
		{
			this.Poly[n]=0;
			Degree=Math.max(0, findDegree(this.Poly));
		}
		else
		{
			this.Poly[n]=c;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int i= (this.Degree<=polynomial.Degree) ? polynomial.Degree : this.Degree;
		
		double[] newCoefficients=new double[i+1];
		
		while (i>-1)
		{
			newCoefficients[i]=getCoefficient(i)+polynomial.getCoefficient(i);
			i--;
		}

		return new Polynomial(newCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a==0)
			return new Polynomial();
		int i=getDegree();
		double[] newCoefficients = new double[i+1];
		while (i>-1)
		{
			newCoefficients[i]=getCoefficient(i)*a;
			i--;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		int degree=getDegree();
		double res=0;
		for (int i=0;i<=degree;i++)
		{
			res+= getCoefficient(i)*Math.pow(x, i);
		}
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (Degree == 0)
			return new Polynomial();
		double[] newCoefficients = new double[Degree];
		for (int i=1;i<=Degree;i++)
		{
			newCoefficients[i-1]=getCoefficient(i)*i;
		}
		return new Polynomial(newCoefficients);
	}
	/*
	test failed for some reason */

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = getFirstDerivation();
		Polynomial secondDerivative = firstDerivative.getFirstDerivation();
		return (firstDerivative.computePolynomial(x)==0)&&(secondDerivative.computePolynomial(x)!=0);
	}
}
