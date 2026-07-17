package com.nettom.ace.ucmdb.domain.model.utils;

import java.io.Serializable;

public class Pair<A, B> implements Serializable{

	private static final long serialVersionUID = -5601915000418400726L;
	
	public A fst;
    public B snd;

    public Pair(){    	
    }
    
    public Pair(A first, B second) {
        super();
        this.fst = first;
        this.snd = second;
    }

    public int hashCode() {
        int hashFirst = fst != null ? fst.hashCode() : 0;
        int hashSecond = snd != null ? snd.hashCode() : 0;

        return (hashFirst + hashSecond) * hashSecond + hashFirst;
    }

    public boolean equals(Object other) {
        if (other instanceof Pair) {
                Pair<A, B> otherPair = (Pair<A,B>) other;
                return 
                ((  this.fst == otherPair.fst ||
                        ( this.fst != null && otherPair.fst != null &&
                          this.fst.equals(otherPair.fst))) &&
                 (      this.snd == otherPair.snd ||
                        ( this.snd != null && otherPair.snd != null &&
                          this.snd.equals(otherPair.snd))) );
        }

        return false;
    }

    public boolean isFirstEqualSecond() {
    	if(fst == null)
    		return snd == null;
    	
    	if(fst instanceof String && snd instanceof String){
    		return fst.toString().equals(snd.toString());
    	}
    	
    	return fst.equals(snd);
    }
    
    public String toString()
    { 
           return "(" + fst + ", " + snd + ")"; 
    }

	public A getFst() {
		return fst;
	}

	public B getSnd() {
		return snd;
	}

    
}

