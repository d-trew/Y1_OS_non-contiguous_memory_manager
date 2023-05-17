package com1032.cw;


// TODO: complete this Segment class

public class Segment {
	private int id; // the id of the segment
	private int limit; // the size of the segment
	private int base;
	private int offset; // the offset within the segment
	private boolean validInvalidBit;
	private String permissions;
	/**
	 * default constructor of a Segment
	 */
	public Segment() {
	    this.id = 0;
	    this.limit = 0;
	    this.permissions = "---";
	}
	
	/**
	 * the constructor of Segment
	 * @param segmentID the id of the segment
	 * @param size the size of the segment
	 * @param permissions the permissions associated with the segment
	 */
	public Segment(int segmentID, int size, String permissions) {
	    super();
	    id = segmentID;
	    this.limit = size;
	    if(permissions.isBlank()||permissions.isEmpty()) {
	    	this.permissions = "rwx";
	    }else {
		    this.permissions = permissions;
	    }
	    base=-1;
	    offset=0;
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
		return base;
	}
	public void setOffset(int offset) {
        this.offset = offset;
    }

    public int getOffset() {
        return offset;
    }
	public void setValidInvalid(boolean validInvalidBit) {
		this.validInvalidBit=validInvalidBit;
	}
	
	public boolean getValidInvalid() {
		return validInvalidBit;
	}
	
	public String getPermissions() {
	    return permissions;
	}

	public void setPermissions(String permissions) {
	    this.permissions = permissions;
	}
	
    /**
     * Checks if the segment has the specified permission.
     * 
     * @param permission the permission to check (r, w, x)
     * @return true if the segment has the specified permission, false otherwise
     */
    public boolean hasPermission(char permission) {
        return permissions.indexOf(permission) != -1;
    }
	
	public String toString() {
		if(validInvalidBit == true) {
			return "   " + id + "\t|\t" + base + "\t|\t" + limit+"\t|\t"+ 1 + "\t|\t" + permissions;
		}else {
			return "   " + id + "\t|\t" + base + "\t|\t" + limit+"\t|\t"+ 0 + "\t|\t" + permissions;
		}
	    
	}
}
