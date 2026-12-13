
package assignment3;

import mpi.*;

public class ScatterGather {

    public static void main(String[] args) {

        // Initialize MPI
        MPI.Init(args);

        // Get process rank
        int rank = MPI.COMM_WORLD.Rank();

        // Create arrays
        int[] sendData = new int[16];
        int[] receiveData = new int[4];
        int[] result = new int[16];

        // Process 0 initializes 16 integers
        if (rank == 0) {

            for (int i = 0; i < 16; i++) {
                sendData[i] = i + 1;
            }

            System.out.println("Original Array:");

            for (int i = 0; i < 16; i++) {
                System.out.print(sendData[i] + " ");
            }

            System.out.println();
        }

        // Scatter 4 integers to each process
        MPI.COMM_WORLD.Scatter(
            sendData, 0, 4, MPI.INT,
            receiveData, 0, 4, MPI.INT,
            0
        );

        // Each process doubles its received values
        for (int i = 0; i < 4; i++) {
            receiveData[i] = receiveData[i] * 2;
        }

        System.out.println(
            "Process " + rank + " completed doubling."
        );

        // Gather results at Process 0
        MPI.COMM_WORLD.Gather(
            receiveData, 0, 4, MPI.INT,
            result, 0, 4, MPI.INT,
            0
        );

        // Process 0 displays final results
        if (rank == 0) {

            System.out.println("Final Gathered Array:");

            for (int i = 0; i < 16; i++) {
                System.out.print(result[i] + " ");
            }

            System.out.println();
        }

        // Finalize MPI
        MPI.Finalize();
    }
}
