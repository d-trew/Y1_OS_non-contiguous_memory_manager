package com1032.cw;


import java.util.ArrayList;


/**
 * This class defines the Segment Table of a Process.
 * TODO: this class is incomplete
 */

public class SegmentTable {
	private ArrayList<Segment> segments;

	/*
	 * Constructor of SegmentTable
	 */
	public SegmentTable(ArrayList<Segment> seg) {
		this.segments = seg;
		
	}

	/**
	 * Get a specific segment from the table based on its ID
	 * @param id the ID of the segment to get
	 * @return the segment with the specified ID, or null if not found
	 */
	public Segment getSegment(int id) {
		for (Segment seg : segments) {
			if (seg.getId() == id) {
				return seg;
			}
		}
		return null;
	}

	/*
	 * Display the details of all of the segments in the table
	 */
	public String toString() {
		String output = "Segment table details:\n  Sid\t|      Base\t|     Limit\t| valid-invalid\t| rwx permission\n";
		for (Segment seg : segments) {
			output += seg.toString() + "\n";
		}
		return output;
	}
	
	/**
	 * Sets the list of segments in the segment table.
	 * 
	 * @param segments The list of segments to set.
	 */
	public void setSegmentList(ArrayList<Segment> segments) {
	    this.segments = segments;
	}

	/**
	 * Retrieves the number of segments in the segment table.
	 * 
	 * @return The number of segments in the segment table.
	 */
	public int getNumSegments() {
	    return segments.size();
	}

	/**
	 * Retrieves the list of segments in the segment table.
	 * 
	 * @return The list of segments in the segment table.
	 */
	public ArrayList<Segment> getSegments() {
	    return segments;
	}

	/**
	 * Updates a segment in the segment table with the provided segment.
	 * 
	 * @param seg The segment to update.
	 */
	public void updateSegment(Segment seg) {
	    for (Segment s : segments) {
	        if (s.getId() == seg.getId()) {
	            s = seg;
	        }
	    }
	}

	/**
	 * Sets the size of a specific segment in the segment table.
	 * 
	 * @param segmentID The ID of the segment to set the size for.
	 * @param newSize   The new size to set for the segment.
	 */
	public void setSegment(int segmentID, int newSize) {
	    for (Segment s : segments) {
	        if (s.getId() == segmentID) {
	            s.setLimit(newSize);
	        }
	    }
	}

}
