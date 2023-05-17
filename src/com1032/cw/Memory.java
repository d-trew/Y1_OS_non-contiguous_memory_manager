package com1032.cw;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;


//The Memory Class 
public class Memory {
	/**
	 * Declare private variables and use the following methods and new methods to access them
	 */
	private int OSsize;
	private int total_size;
	private List<Process> processes;
	private List<Segment> memory;
	private HashMap<String, Integer> tlb;
	private int tlbSize = 5;


	/**
	 * Main Memory Constructor
	 * @param size is total memory size
	 */
	public Memory(int size, int os_size) {
		if(size>os_size&&size>0&&os_size>0) {
			this.total_size = size;
		    this.OSsize = os_size;
		    this.processes = new LinkedList<>();
		    // each part of memory is a segment
		    this.tlb = new HashMap<>();
		    this.memory = new ArrayList<>(size);
		    for (int i = 0; i < size; i++) {
		        memory.add(null);
		    }
		}else {
			System.out.println("Invalid OS size compared to total size");
		}
	    
	}

	/**
	 * Allocate a process to the memory
	 * @param process, a process to be allocated to the memory
	 * @return return 1 if successful, -1 otherwise with an error message
	 */
	public int allocate(Process process) {
	    // make sure segments of a process are only allocated to the memory once
	    // i.e, only allocate segments that aren't loaded in the memory
	    for (Segment segment : process.getSegmentTable().getSegments()) {
	        if (segment.getBase() == -1 && segment.getValidInvalid()==false) {
	            allocate(process, segment);
	        }
	    }
	    return 1;
	}

	/**
	 * add a segment of the process to the memory
	 * @param p the process with the segment
	 * @param seg the segment to be allocated
	 */
	public void allocate(Process p, Segment seg) {
	    int base = -1;
	    //int i=os_size
	    for (int i = OSsize; i < total_size; i++) {
	        if (memory.get(i) == null) {
	            if (base == -1) {
	                base = i;
	            }
	            if (i - base == seg.getLimit() - 1) {
	            	// for each part of memory used by the segment the corresponding
	            	// part of the array list is set to that segment
	            	seg.setBase(base);
	                for (int j = base; j <= i; j++) {
	                    memory.set(j, seg);
	                }
	                
	                // Add the process to the list of processes if it doesn't already exist
	                if (!processes.contains(p)) {
	                    processes.add(p);
	                }

	                // Update the segment table of the process
	                p.getSegmentTable().updateSegment(seg);
	                seg.setValidInvalid(true);
	                return;
	            }
	        } else {
	            base = -1;
	        }
	    }
	}

	/**
	 * remove a segment of the process from the memory
	 * @param p the process with the segment
	 * @param seg the segment to be removed from the main memory
	 */
	public int deallocate(Process p, Segment seg) {
		if(!processes.contains(p)) {
			return -1;
		}
	    if (seg.getBase() == -1) {
	        return -1;
	    }
	    for (int i = seg.getBase(); i < seg.getBase() + seg.getLimit(); i++) {
	        memory.set(i, null);
	    }
	    seg.setBase(-1);
	    p.getSegmentTable().updateSegment(seg);
	    seg.setValidInvalid(false);
	    boolean allDeallocated=true;
	    for(Segment s : p.getSegmentTable().getSegments()) {
	    	if(s.getValidInvalid()==true) {
	    		allDeallocated=false;
	    	}
	    }
	    if(allDeallocated==true) {
	    	processes.remove(p);
	    }
	    return 1;
	}

	/**
	 * Deallocate memory allocated to this process
	 * @param process the process to be deallocated
	 * @return return 1 if successful, -1 otherwise with an error message
	 */
	public int deallocate(Process process) {
	    for (Segment segment : process.getSegmentTable().getSegments()) {
	        if (segment.getBase() != -1) {
	            deallocate(process, segment);
	        }
	    }
	    processes.remove(process);
	    return 1;
	}

	/**
	 * Resizes the segments of a process to fit into memory
	 * @param p the process to be resized
	 * @return 1 if successful, -1 otherwise with an error message
	 */
	public int resizeProcess(Process p) {
	    int freeMemory = getFreeMemory();

	    if (freeMemory < p.getMemoryUsage()) {
	        System.out.println("Error: Not enough memory available to resize process");
	        return -1;
	    }

	    for (Segment s : p.getSegmentTable().getSegments()) {
	        if (s.getLimit() > freeMemory) {
	            System.out.println("Error: Not enough memory available to resize segment " + s.getId() + " of process " + p.getPID());
	            return -1;
	        } else {
	            s.setLimit(freeMemory);
	            freeMemory -= s.getLimit();
	        }
	    }
	    return 1;
	}

//	public void compactMemory() {
//	    List<Segment> holes = new ArrayList<>();
//	    int lastAddress = OSsize;
//	    int holeID = 0;
//	    // Find all the holes in memory
//	    for (Process p : processes) {
//	        SegmentTable segTable = p.getSegmentTable();
//
//	        for (Segment seg : segTable.getSegments()) {
//	            if (seg.getValidInvalid() == false) {
//	                if (seg.getBase() > lastAddress) {
//	                    int holeSize = seg.getBase() - lastAddress;
//	                    holes.add(new Segment(holeID, holeSize, "rw-"));
//	                    holeID++;
//	                }
//	                lastAddress = seg.getBase() + seg.getLimit();
//	            }
//	        }
//	    }
//
//	    // Check if compaction is necessary
//	    if (holes.isEmpty()) {
//	        System.out.println("No fragmented memory blocks found. Compaction not required.");
//	        return;
//	    }
//
//	    // Move the holes to the end of memory
//	    int compactedAddress = total_size - 1;
//	    for (Segment hole : holes) {
//	        int holeSize = hole.getLimit();
//	        for (int i = hole.getBase(); i < hole.getBase() + holeSize; i++) {
//	            Segment seg = memory.get(i);
//	            if (seg != null) {
//	                seg.setBase(compactedAddress - seg.getLimit() + 1);
//	                memory.set(compactedAddress--, seg);
//	            }
//	        }
//	    }
//
//	    // Fill the remaining memory with null
//	    for (int i = lastAddress; i <= compactedAddress; i++) {
//	        memory.set(i, null);
//	    }
//
//	    System.out.println("Running compaction...");
//	    memoryState();
//	}
	public void compactMemory() {
        List<Segment> compactedMemory = new ArrayList<>(total_size);
        for (int i = 0; i < total_size; i++) {
            compactedMemory.add(null);
        }

        int nextAddress = OSsize;
        for (Process p : processes) {
            SegmentTable segTable = p.getSegmentTable();

            for (Segment seg : segTable.getSegments()) {
                if (seg.getValidInvalid()) {
                    int base = nextAddress;
                    int limit = seg.getLimit();
                    seg.setBase(base);

                    for (int i = base; i < base + limit; i++) {
                        compactedMemory.set(i, seg);
                    }
                }

                memory = compactedMemory;
            }
        }
	}

	
	public int getFreeMemory() {
		//int usedMemory = 0;
	    int usedMemory = OSsize;
	    for (Process p : processes) {
	        usedMemory += p.getMemoryUsage();
	    }
	    return total_size - usedMemory;
	}

	/**
	 * function to display the state of memory to the console
	 */
	public void memoryState() {
	    System.out.println("Memory State:");
	    System.out.println("Total Memory Size: " + total_size);
	    System.out.println("OS Memory Size: " + OSsize);

	    // Iterate through all processes in the memory
	    for (Process p : processes) {
	        System.out.println("Process ID: " + p.getPID());
	        SegmentTable segTable = p.getSegmentTable();

	        // Iterate through all segments in the process
	        for (Segment seg : segTable.getSegments()) {
	        	if(seg.getValidInvalid()==true) {
	        		System.out.println("Segment ID: " + seg.getId());
		            System.out.println("Base Address: " + seg.getBase());
		            System.out.println("Segment Size: " + seg.getLimit());
		            System.out.println("Permissions: " + seg.getPermissions());
	        	}
	        }
	    }

	    // Print the holes in memory
	    // int lastAddress = OSsize;
	    int lastAddress = OSsize;
	    for (Process p : processes) {
	        SegmentTable segTable = p.getSegmentTable();

	        // Iterate through all segments in the process
	        for (Segment seg : segTable.getSegments()) {
	        	if(seg.getValidInvalid()==true) {
	        		if (seg.getBase() > lastAddress) {
		                int holeSize = seg.getBase() - lastAddress;
		                System.out.println("Hole starting at address " + lastAddress + ", size: " + holeSize);
		            }
		            lastAddress = seg.getBase() + seg.getLimit();
	        	}
	        }
	    }

	    // Print the last hole
	    int lastHoleSize = total_size - lastAddress;
	    if (lastHoleSize > 0) {
	        System.out.println("Hole starting at address " + lastAddress + ", size: " + lastHoleSize);
	    }
	}
}
