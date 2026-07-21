package repository;

import model.*;
import utility.FileManager;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ComplaintRepository {

    private static final String FILE = "data/complaints.txt";

    private final ArrayList<Complaint> complaints = new ArrayList<>();

    public ComplaintRepository() {
        loadComplaints();
    }

    private void loadComplaints() {

        complaints.clear();

        List<String> lines = FileManager.loadLines(FILE);

        for (String line : lines) {

            if (line.isBlank())
                continue;

            String[] d = line.split("\\|");

            if (d.length != 11)
                continue;

            Complaint complaint = new Complaint(
                    d[0],
                    Integer.parseInt(d[1]),
                    d[2],
                    d[3],
                    ComplaintCategory.valueOf(d[4]),
                    ComplaintPriority.valueOf(d[5]),
                    ComplaintStatus.valueOf(d[6]),
                    LocalDateTime.parse(d[7]),
                    LocalDateTime.parse(d[8]),
                    d[9],
                    d[10]);

            complaints.add(complaint);

        }

    }

    public void saveComplaints() {

        ArrayList<String> lines = new ArrayList<>();

        for (Complaint c : complaints) {

            lines.add(
                    c.getComplaintId() + "|" +
                            c.getUserId() + "|" +
                            c.getTitle() + "|" +
                            c.getDescription() + "|" +
                            c.getCategory() + "|" +
                            c.getPriority() + "|" +
                            c.getStatus() + "|" +
                            c.getCreatedDate() + "|" +
                            c.getUpdatedDate() + "|" +
                            c.getAssignedTo() + "|" +
                            c.getResolution());

        }

        FileManager.saveLines(FILE, lines);

    }

    public void addComplaint(Complaint complaint) {

        complaints.add(complaint);

        saveComplaints();

    }

    public void updateComplaint() {

        saveComplaints();

    }

    public Complaint findByComplaintId(String id) {

        for (Complaint c : complaints) {

            if (c.getComplaintId().equalsIgnoreCase(id))

                return c;

        }

        return null;

    }

    public ArrayList<Complaint> getUserComplaints(int userId) {

        ArrayList<Complaint> list = new ArrayList<>();

        for (Complaint c : complaints) {

            if (c.getUserId() == userId)

                list.add(c);

        }

        return list;

    }

    public ArrayList<Complaint> getAllComplaints() {

        return complaints;

    }

}