package com.smartcampus.service;

import com.smartcampus.model.Booking;
import com.smartcampus.storage.FileStorage;

import java.util.List;
import java.util.UUID;

public class BookingService {

    private static final String FILE_NAME = "bookings.dat";

    private List<Booking> bookings =
            FileStorage.loadList(FILE_NAME);

    public boolean bookSeat(String studentId,
                            String libraryName,
                            int seatNumber,
                            String bookingDate) {

        if (seatNumber <= 0) {
            return false;
        }

        for (Booking booking : bookings) {
            if (booking.getLibraryName().equalsIgnoreCase(libraryName)
                    && booking.getSeatNumber() == seatNumber
                    && booking.getBookingDate().equals(bookingDate)) {
                return false;
            }
        }

        Booking newBooking = new Booking(
                UUID.randomUUID().toString(),
                studentId,
                libraryName,
                seatNumber,
                bookingDate
        );

        bookings.add(newBooking);
        FileStorage.saveList(bookings, FILE_NAME);

        return true;
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public boolean cancelBooking(String bookingId,
                                 String studentId) {

        boolean removed = bookings.removeIf(booking ->
                booking.getBookingId().equals(bookingId)
                        && booking.getStudentId().equals(studentId)
        );

        if (removed) {
            FileStorage.saveList(bookings, FILE_NAME);
        }

        return removed;
    }
}