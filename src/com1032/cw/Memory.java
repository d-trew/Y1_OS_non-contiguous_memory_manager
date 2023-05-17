package com1032.cw;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;


//The Memory Class 
public class Memory {
	/**
	 * Declare private variables and use the following methods and new methods to access them
	 */
	private int OSsize; // size of os
	private int total_size; // total memory size
	private List<Process> processes; // all the processes created
	private List<Segment> memory; // all the segments in memory
	private HashMap<String, Integer> tlb; // hashmap for tlb
	private int tlbSize = 5; // amount if segments that can be stored in tlb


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
			return -1; // Process is not present in the memory
		}
	    if (seg.getBase() == -1) {
	        return -1; // Segment is not allocated in the memory
	    }
	    
	    // Deallocate the memory occupied by the segment
	    for (int i = seg.getBase(); i < seg.getBase() + seg.getLimit(); i++) {
	        memory.set(i, null);
	    }
	    
	    seg.setBase(-1); // Reset the base address of the segment
	    p.getSegmentTable().updateSegment(seg);
	    seg.setValidInvalid(false); // Set the segment as invalid
	    
	    // Check if all segments of the process are deallocated
	    boolean allDeallocated=true;
	    for(Segment s : p.getSegmentTable().getSegments()) {
	    	if(s.getValidInvalid()==true) {
	    		allDeallocated=false;
	    	}
	    }
	    if(allDeallocated==true) {
	    	processes.remove(p); // Remove the process from the list if all segments are deallocated
	    }
	    return 1; // Deallocation successful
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
	 * Resizes the segments of a process to fit into available memory
	 *
	 * @param p the process to be resized
	 * @return 1 if resizing is successful, -1 otherwise
	 */
	public int resizeProcess(Process p) {
	    int freeMemory = getFreeMemory();

	    if (freeMemory < p.getMemoryUsage()) {
	        System.out.println("Error: Not enough memory available to resize process");
	        return -1; // Insufficient memory to resize the process
	    }

	    // Iterate through all segments of the process
	    for (Segment s : p.getSegmentTable().getSegments()) {
	        if (s.getLimit() > freeMemory) {
	            System.out.println("Error: Not enough memory available to resize segment " + s.getId() + " of process " + p.getPID());
	            return -1; // Insufficient memory to resize a specific segment
	        } else {
	            s.setLimit(freeMemory); // Resize the segment to fit available memory
	            freeMemory -= s.getLimit(); // Reduce the free memory size accordingly
	        }
	    }

	    return 1; // Resizing successful
	}



	/**
	 * Compacts the memory by shifting all valid segments to form a contiguous block
	 * and updates the memory accordingly.
	 */
	public void compactMemory() {
	    // Create a new memory list for compacted memory
	    List<Segment> compactedMemory = new ArrayList<>(total_size);
	    for (int i = 0; i < total_size; i++) {
	        compactedMemory.add(null);
	    }

	    int nextAddress = OSsize; // Next available address for compacted memory

	    // Iterate through all processes in the memory
	    for (Process p : processes) {
	        SegmentTable segTable = p.getSegmentTable();

	        // Iterate through all segments in the process
	        for (Segment seg : segTable.getSegments()) {
	            if (seg.getValidInvalid()) {
	                int base = nextAddress; // Set the base address for the segment
	                int limit = seg.getLimit(); // Get the segment's limit size

	                seg.setBase(base); // Update the segment's base address

	                // Copy the segment to compacted memory starting from the base address
	                for (int i = base; i < base + limit; i++) {
	                    compactedMemory.set(i, seg);
	                }
	            }

	            memory = compactedMemory; // Update the memory with the compacted memory
	        }
	    }
	}


	/**
	 * calculate unused memory
	 * @return
	 */
	public int getFreeMemory() {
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
