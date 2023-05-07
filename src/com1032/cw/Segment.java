package com1032.cw;


// TODO: complete this Segment class

public class Segment {
	private int id; // the id of the segment
	private int size; // the size of the segment
	private int base;
	private boolean allocated;
	/**
	 * default constructor of a Segment
	 */
	public Segment() {
	    this.id = 0;
	    this.size = 0;
	    
	}
	
	/**
	 * the constructor of Segment
	 * @param segmentID the id of the segment
	 * @param size the size of the segment
	 */
	public Segment(int segmentID, int size) {
	    super();
	    id = segmentID;
	    this.size = size;
	    base=-1;
	}
	public int getId() {
		return id;
	}

	public int getSize() {
		return size;
	}
	public void setSize(int size) {
		this.size=size;
	}
	public void setBase(int base) {
		this.base=base;
	}
	public int getBase() {
		// TODO Auto-generated method stub
		return base;
	}
	public void setAllocated(boolean allocated) {
		this.allocated=allocated;
	}
	public boolean getAllocated() {
		return allocated;
	}
	public String toString() {
	    return "Segment ID: " + id + ", Size: " + size+", Allocated: "+ allocated;
	}
}
