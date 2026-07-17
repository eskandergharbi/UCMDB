package com.nettom.ace.ucmdb.domain.model.network.fourg;


public enum ENodeBPieceType {
	X2("X2"),
	S1_UP("S1-UP"),
	S1_CP("S1-CP");
	
	private final String name;       

	    private ENodeBPieceType(String s) {
	        name = s;
	    }

	    public boolean equalsName(String otherName){
	        return (otherName == null)? false:name.equals(otherName);
	    }

	    public String toString(){
	       return name;
	    }
	    
	    public static ENodeBPieceType getValueFromString(String value){
	    	if(X2.toString().equals(value))
	    		return X2;
	    	else if(S1_UP.toString().equals(value))
	    		return S1_UP;
	    	else if(S1_CP.toString().equals(value))
	    		return S1_CP;
	    	else return null;
	    }
	
}


