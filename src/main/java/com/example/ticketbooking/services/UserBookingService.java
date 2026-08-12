package com.example.ticketbooking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.example.ticketbooking.entities.Ticket;
import com.example.ticketbooking.entities.Train;
import com.example.ticketbooking.entities.User;
import com.example.ticketbooking.util.UserServiceUtil;
import com.example.ticketbooking.services.TrainService;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class UserBookingService {

    private ObjectMapper objectMapper = new ObjectMapper();

    private List<User> userList;

    private User user;

    private final String USER_FILE_PATH =
            "E:\\firstproject\\firstproject\\IRCTC Ticket Booking\\src\\main\\java\\com\\example\\ticketbooking\\localDB\\user.json";

    public UserBookingService(User user) throws IOException {
        this.user = user;
        loadUserListFromFile();
    }

    public UserBookingService() throws IOException {
        loadUserListFromFile();
    }

    private void loadUserListFromFile() throws IOException {
        userList = objectMapper.readValue(
                new File(USER_FILE_PATH),
                new TypeReference<List<User>>() {}
        );
    }

    public Boolean loginUser() {

        Optional<User> foundUser = userList.stream()
                .filter(user1 -> {
                    return user1.getName().equals(user.getName())
                            && UserServiceUtil.checkPassword(
                            user.getPassword(),
                            user1.getHashedPassword()
                    );
                })
                .findFirst();

        return foundUser.isPresent();
    }

    public Boolean signUp(User user1) {

        try {
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;

        } catch (IOException ex) {
            return Boolean.FALSE;
        }
    }

    private void saveUserListToFile() throws IOException {

        File usersFile = new File(USER_FILE_PATH);
        objectMapper.writeValue(usersFile, userList);
    }

    public void fetchBookings() {

        Optional<User> userFetched = userList.stream()
                .filter(user1 -> {
                    return user1.getName().equals(user.getName())
                            && UserServiceUtil.checkPassword(
                            user.getPassword(),
                            user1.getHashedPassword()
                    );
                })
                .findFirst();

        if (userFetched.isPresent()) {
            userFetched.get().printTickets();
        }
    }

    // Cancel a booking using the ticket ID
    public Boolean cancelBooking(String ticketId) {
        System.out.println("CANCEL BOOKING METHOD CALLED");


        System.out.println("Ticket ID entered: " + ticketId);

        if (user.getTicketsBooked() == null) {
            System.out.println("No tickets are booked.");
            return false;
        }

        System.out.println("Number of booked tickets: "
                + user.getTicketsBooked().size());

        for (Ticket ticket : user.getTicketsBooked()) {
            System.out.println("Ticket ID in user's booking: "
                    + ticket.getTicketId());
        }

        boolean removed = user.getTicketsBooked()
                .removeIf(ticket ->
                        ticket.getTicketId().equals(ticketId)
                );

        if (removed) {
            System.out.println(
                    "Ticket with ID " + ticketId + " has been canceled."
            );
            return true;
        } else {
            System.out.println(
                    "No ticket found with ID " + ticketId
            );
            return false;
        }
    }
    public List<Train> getTrains(String source, String destination) {

        try {
            TrainService trainService = new TrainService();

            return trainService.searchTrains(source, destination);

        } catch (IOException ex) {

            return new ArrayList<>();
        }
    }

    public List<List<Integer>> fetchSeats(Train train) {

        return train.getSeats();
    }

    public Boolean bookTrainSeat(Train train, int row, int seat) {

        try {

            TrainService trainService = new TrainService();

            List<List<Integer>> seats = train.getSeats();

            if (row >= 0
                    && row < seats.size()
                    && seat >= 0
                    && seat < seats.get(row).size()) {

                if (seats.get(row).get(seat) == 0) {

                    seats.get(row).set(seat, 1);

                    train.setSeats(seats);

                    trainService.addTrain(train);

                    return true;

                } else {

                    return false;
                }

            } else {

                return false;
            }

        } catch (IOException ex) {

            return Boolean.FALSE;
        }
    }
}