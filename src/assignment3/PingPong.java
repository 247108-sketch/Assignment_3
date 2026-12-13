
package assignment3;

import mpi.*;

public class PingPong {

    public static void main(String[] args) {

        // Initialize MPI
        MPI.Init(args);

        // Get process rank
        int rank = MPI.COMM_WORLD.Rank();

        // Counter and data buffer
        int counter = 0;
        int[] data = new int[1];

        // Process 0
        if (rank == 0) {

            while (counter < 10) {

                // Send counter to Process 1
                data[0] = counter;

                MPI.COMM_WORLD.Send(
                    data, 0, 1, MPI.INT, 1, 0
                );

                // Receive updated counter
                MPI.COMM_WORLD.Recv(
                    data, 0, 1, MPI.INT, 1, 0
                );

                counter = data[0];

                System.out.println(
                    "Process 0 received: " + counter
                );
            }
        }

        // Process 1
        else if (rank == 1) {

            while (true) {

                // Receive counter from Process 0
                MPI.COMM_WORLD.Recv(
                    data, 0, 1, MPI.INT, 0, 0
                );

                // Increment counter
                data[0] = data[0] + 1;

                // Send updated counter back
                MPI.COMM_WORLD.Send(
                    data, 0, 1, MPI.INT, 0, 0
                );

                // Stop when counter reaches 10
                if (data[0] >= 10) {
                    break;
                }
            }
        }

        // Finalize MPI
        MPI.Finalize();
    }
}

