package com1032.cw;

public class Main {

	
	public static void main(String[] args) {	
		//push test
		
		// you should indicate the start and the end for each task
		System.out.println("Start Component B.1");

		//Create Memory with 1024 bytes total memory, and 124 bytes of OS memory
		// Your code might look differently
		//Acceptable memory
		Memory M = new Memory(1024, 124);
		// Show how the memory looks before we do anything
		System.out.println("Initial Main memory state:");
		M.memoryState();
		
		// create process examples for tasks B.1
		// only 3 examples are shown here for brevity
		Process p1 = new Process("1, 100, 200, 20");
        Process p2 = new Process("2, 70, 87, 20, 55");
        Process p3 = new Process("3, 10, 260, 40, 10, 70");
        
        // Now, attempt to allocate the first segment from P1 into memory
        // (Segment numbers start at 1.)
        System.out.println("Add Segment [P1, S1] to Main Memory from Process " + p1.toString());
        System.out.println("+ State Before");
        M.memoryState(); // show how the memory looks after the operations
        p1.formattedSegmentTable(); // show how the segment table looks after the operations

        M.allocate(p1, p1.getSegment(1)); // or some variant of this form to add Segment S1 of P1 in main memory
        
        System.out.println("- State After");
        M.memoryState(); // show how the memory looks after the operations
        p1.formattedSegmentTable(); // show how the segment table looks after the operations


        // Next, allocate all segments from P1 into memory
        // (This would skip over the already allocated [P1, S1]
        // Note that P1.S1 is already in the memory. Each segment can only be added once
        System.out.println("Add all segments of P1 to Main Memory .");
        M.allocate(p1); // or some variant of this form to all Segments of P1 in main memory.
        p1.formattedSegmentTable(); // show how the segment table looks after the operations

        M.memoryState(); // show how the memory looks after the operations
        // you can add P2 and P3 in here 

        
		System.out.println("Deallocate segment [P1 S1] from the main memory ");
		M.deallocate(p1,p1.getSegment(1));
		p1.formattedSegmentTable();
		M.memoryState();

		System.out.println("Deallocate P1 from the main memory");
		M.deallocate(p1);
		p1.formattedSegmentTable();
		M.memoryState();
		
		
		System.out.println("Resize Process " + p2.toString());
		p2.resize("10, -30, 40, 10, -20");		
		p2.formattedSegmentTable();
		M.memoryState();
		
		
        System.out.println("End Component B.1");
        
        System.out.println("Start Component B.2.1");
        p1.formattedSegmentTable();
        System.out.println("Allocate all segments of P1");
        System.out.println();
        M.allocate(p1);
        p1.formattedSegmentTable();
        System.out.println("Deallocate segment 1 of P1");
        System.out.println();
        M.deallocate(p1, p1.getSegment(1));
        p1.formattedSegmentTable();
        p2.formattedSegmentTable();
        System.out.println("Allocate segment 2 of P2");
        System.out.println();
        M.allocate(p2, p2.getSegment(2));
        p2.formattedSegmentTable();
        System.out.println("Deallocate segment 2 of P2");
        System.out.println();
        M.deallocate(p2, p2.getSegment(2));
        p2.formattedSegmentTable();
        p3.formattedSegmentTable();
        System.out.println("Allocate all segments of P3");
        System.out.println();
        M.allocate(p3);
        p3.formattedSegmentTable();
        System.out.println("Deallocate all segments of P3");
        System.out.println();
        M.deallocate(p3);
        p3.formattedSegmentTable();
        System.out.println("End Component B.2.1");
        System.out.println();
        M.memoryState();
        System.out.println();
        System.out.println("Start Component B.2.2");
     // create a new process for tasks B.2.2
        Process p5 = new Process("5, [20; rwx], [70; r--], [50; -w-]");
        M.allocate(p5);
        M.memoryState();
        p5.formattedSegmentTable();
        //TODO: more code to be added
        // ..... 
        System.out.println("End Component B.2.2");
        System.out.println();
        System.out.println("Start Component B.2.4");
        Memory m = new Memory(1000,100);
        Process pp1 = new Process("1, 100, 200, 300");
        Process pp2 = new Process("1, 100");
        Process pp3 = new Process("1, 150, 250");
        m.allocate(pp1);
        m.allocate(pp2);
        m.allocate(pp3);
        pp1.formattedSegmentTable();
        pp2.formattedSegmentTable();
        pp3.formattedSegmentTable();
        m.memoryState();
        pp1.resize("-100, 0, -100");
        
        m.memoryState();
        m.compactMemory();
        m.memoryState();
        System.out.println("End Component B.2.4");
        System.out.println();
        
        
        System.out.println("Start Component B.3");

		//Unnacaptable memory
		Memory invalidM = new Memory(1024, 2000);
		Memory invalidM2 = new Memory(-1, 1);
		Memory invalidM3 = new Memory(1000, -1);
        
        System.out.println("End Component B.3");
	}
}
