package com1032.cw;


import java.util.ArrayList;
import java.util.List;

public class Process {

    private static int pidCounter = 0; // counter for generating process IDs
    private int pid; // the ID of the process
    private SegmentTable segmentTable;

    public Process(String processString) {
        pid = ++pidCounter;
        ArrayList<Segment> segmentList = new ArrayList<>();

        // Parse the input string to get the segment sizes
        Parser P = new Parser();
        ArrayList<String>[] list = P.parseInputString(processString);

        // Create a new segment object for each segment size and add it to the segment list
        for (int id = 1; id < list.length; id++) {
            int segmentSize = Integer.valueOf(list[id].get(0));
            Segment segment = new Segment(id, segmentSize);
            segmentList.add(segment);
        }

        segmentTable = new SegmentTable(segmentList);
    }

    /**
     * Resize the process by adding or removing segments
     * @param segments the new list of segment sizes
     */
//    public void resize(String segments) {
//        ArrayList<Segment> segmentList = new ArrayList<>();
//
//        // Parse the input string to get the new segment sizes
//        Parser P = new Parser();
//        ArrayList<String>[] list = P.parseInputString(segments);
//
//        // Create a new segment object for each new segment size and add it to the segment list
//        for (int id = 1; id < list.length; id++) {
//            int segmentSize = Integer.valueOf(list[id].get(0));
//            Segment segment = new Segment(id, segmentSize);
//            segmentList.add(segment);
//        }
//
//        int newSize=0;
//        // for each int parsed into the function, the old segments will be updated
//        for(int i=0;i<segmentList.size();i++) {
//        	newSize = segmentTable.getSegments().get(i).getSize()+segmentList.get(i).getSize();
//        	segmentTable.setSegment(i, newSize);
//        }
//        // Set the new segment list for the process
//        segmentTable.setSegmentList(segmentList);
//    }
    public void resize(String segments) {
        ArrayList<Segment> segmentList = new ArrayList<>();

        // Parse the input string to get the new segment sizes
        Parser P = new Parser();
        ArrayList<String>[] list = P.parseInputString(segments);

        // Create a new segment object for each new segment size and add it to the segment list
        for (int id = 1; id < list.length; id++) {
            int segmentSize = Integer.valueOf(list[id].get(0));
            Segment segment = new Segment(id, segmentSize);
            segmentList.add(segment);
        }

        // Update the sizes of the existing segments
        for (int i = 0; i < segmentList.size(); i++) {
            int newSize = segmentTable.getSegments().get(i).getSize() + Integer.valueOf(list[i].get(0));
            segmentTable.getSegments().get(i).setSize(newSize);
        }
    }


    /**
     * Get the segment with the specified ID
     * @param id the ID of the segment
     * @return the segment with the specified ID, or null if not found
     */
    public Segment getSegment(int id) {
        return segmentTable.getSegment(id);
    }

    /**
     * Print the details of the segments of the process
     */
    public void segmentTable() {
        System.out.println("Segment Table for Process " + pid + ":");
        System.out.println(segmentTable.toString());
    }

    /**
     * Get a string representation of the process, including its ID and segment details
     * @return a string representation of the process
     */
    public String toString() {
        return "Process " + pid + " with " + segmentTable.getNumSegments() + " segments";
    }

	public SegmentTable getSegmentTable() {
		return segmentTable;
	}
	public int getMemoryUsage() {
		int totalSize = 0;
		for (Segment s : segmentTable.getSegments()) {
			totalSize += s.getSize();
		}
		return totalSize;
	}
	public int getPID() {
		return pid;
	}
}