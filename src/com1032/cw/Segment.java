package com1032.cw;


// TODO: complete this Segment class

public class Segment {
	private int id; // the id of the segment
	private int limit; // the size of the segment
	private int base;
	private boolean validInvalidBit;
	/**
	 * default constructor of a Segment
	 */
	public Segment() {
	    this.id = 0;
	    this.limit = 0;
	    
	}
	
	/**
	 * the constructor of Segment
	 * @param segmentID the id of the segment
	 * @param size the size of the segment
	 */
	public Segment(int segmentID, int size) {
	    super();
	    id = segmentID;
	    this.limit = size;
	    base=-1;
	}
	public int getId() {
		return id;
	}

	public int getLimit() {
		return limit;
	}
	public void setLimit(int size) {
		this.limit=size;
	}
	public void setBase(int base) {
		this.base=base;
	}
	public int getBase() {
		// TODO Auto-generated method stub
		return base;
	}
	public void setValidInvalid(boolean validInvalidBit) {
		this.validInvalidBit=validInvalidBit;
	}
	public boolean getValidInvalid() {
		return validInvalidBit;
	}
	public String toString() {
		if(validInvalidBit == true) {
			return "   " + id + "\t|\t" + base + "\t|\t" + limit+"\t|\t"+ 1;
		}else {
			return "   " + id + "\t|\t" + base + "\t|\t" + limit+"\t|\t"+ 0;
		}
	    
	}
}
