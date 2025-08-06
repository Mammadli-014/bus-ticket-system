package model.enums;

import java.io.Serializable;

public enum SeatDesign implements Serializable {

    TwoPlustwo() {
        @Override
        public int[] getSeats() {
            return SeatDesign.createSeatsAvaiable(new int[4 * 20]);
        }

        @Override
        public void showSeats() {
            for (int i = 0; i < getSeats().length; i++) {
                for (int j = 0; j <= 4; j++) {
                    if (j == 2) System.out.print("  ");
                    System.out.print(i);
                }
                System.out.println();
            }
        }
    }, OnePlusTwo() {
        @Override
        public int[] getSeats() {
            return SeatDesign.createSeatsAvaiable(new int[3 * 20]);
        }

        @Override
        public void showSeats() {
            for (int i = 0; i < getSeats().length; i++) {
                for (int j = 0; j <= 3; j++) {
                    if (j == 1) System.out.print("  ");
                    System.out.print(i);
                }
                System.out.println();
            }
        }
    };


    private static int[] createSeatsAvaiable(int[] seats) {
        for (int i : seats) {
            i = 1;
        }
        return seats;
    }

    private int seats[];

    abstract public int[] getSeats();

    abstract public void showSeats();


}