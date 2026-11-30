
package com.smartcampus.model;

import java.io.Serializable;

public class Booking implements Serializable {

    private static final long serialVersionUID = 1L;

    private String bookingId;
    private String studentId;
    private String libraryName;
    private int seatNumber;
    private String bookingDate;

    public Booking(String bookingId, String studentId,
                   String libraryName, int seatNumber,
                   String bookingDate) {

        this.bookingId = bookingId;
        this.studentId = studentId;
        this.libraryName = libraryName;
        this.seatNumber = seatNumber;
        this.bookingDate = bookingDate;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getLibraryName() {
        return libraryName;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public String getBookingDate() {
        return bookingDate;
    }
}
