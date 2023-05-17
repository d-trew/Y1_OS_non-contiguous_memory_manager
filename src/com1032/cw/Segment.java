package com1032.cw;



public class Segment {
	private int id; // the id of the segment
	private int limit; // the size of the segment
	private int base; // the address in memory of where the segment starts
	private int offset; // the offset within the segment
	private boolean validInvalidBit; // a bit to show if the segment
	//is allocated in memory
	private String permissions; // the permissions of the segment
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

	/**
	 * Retrieves the ID of the segment.
	 * 
	 * @return The ID of the segment.
	 */
	public int getId() {
	    return id;
	}

	/**
	 * Retrieves the limit (size) of the segment.
	 * 
	 * @return The limit (size) of the segment.
	 */
	public int getLimit() {
	    return limit;
	}

	/**
	 * Sets the limit (size) of the segment.
	 * 
	 * @param size The new limit (size) of the segment.
	 */
	public void setLimit(int size) {
	    this.limit = size;
	}

	/**
	 * Sets the base address of the segment.
	 * 
	 * @param base The base address of the segment.
	 */
	public void setBase(int base) {
	    this.base = base;
	}

	/**
	 * Retrieves the base address of the segment.
	 * 
	 * @return The base address of the segment.
	 */
	public int getBase() {
	    return base;
	}

	/**
	 * Sets the offset of the segment.
	 * 
	 * @param offset The offset of the segment.
	 */
	public void setOffset(int offset) {
	    this.offset = offset;
	}

	/**
	 * Retrieves the offset of the segment.
	 * 
	 * @return The offset of the segment.
	 */
	public int getOffset() {
	    return offset;
	}

	/**
	 * Sets the valid/invalid bit of the segment.
	 * 
	 * @param validInvalidBit The valid/invalid bit of the segment.
	 */
	public void setValidInvalid(boolean validInvalidBit) {
	    this.validInvalidBit = validInvalidBit;
	}

	/**
	 * Retrieves the valid/invalid bit of the segment.
	 * 
	 * @return The valid/invalid bit of the segment.
	 */
	public boolean getValidInvalid() {
	    return validInvalidBit;
	}

	/**
	 * Retrieves the permissions of the segment.
	 * 
	 * @return The permissions of the segment.
	 */
	public String getPermissions() {
	    return permissions;
	}

	/**
	 * Sets the permissions of the segment.
	 * 
	 * @param permissions The permissions of the segment.
	 */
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
	
    /**
     * Returns a string representation of the segment.
     * The string includes the segment's ID, base address, limit, validity/invalidity flag,
     * and permissions.
     *
     * @return A string representation of the segment.
     */
	public String toString() {
		if(validInvalidBit == true) {
			return "   " + id + "\t|\t" + base + "\t|\t" + limit+"\t|\t"+ 1 + "\t|\t" + permissions;
		}else {
			return "   " + id + "\t|\t" + base + "\t|\t" + limit+"\t|\t"+ 0 + "\t|\t" + permissions;
		}
	    
	}
}
