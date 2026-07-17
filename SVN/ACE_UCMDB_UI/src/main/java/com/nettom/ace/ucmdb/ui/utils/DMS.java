package com.nettom.ace.ucmdb.ui.utils;

public class DMS {
	int degree = 0;
	int min = 0;
	double sec = 0;

	public DMS(int _degree, int _min, double _sec) {
		this.degree = _degree;
		this.min = _min;
		this.sec = _sec;
	}

	public int getDegree() {
		return degree;
	}

	public int getMin() {
		return min;
	}

	public double getSec() {
		return sec;
	}
}
