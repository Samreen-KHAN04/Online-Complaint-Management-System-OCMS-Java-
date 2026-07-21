package service;

import model.Complaint;
import model.ComplaintCategory;
import model.ComplaintPriority;
import model.ComplaintStatus;
import repository.ComplaintRepository;
import utility.IDGenerator;
import utility.InputValidator;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    /**
     * Submit a new complaint
     */
    public boolean submitComplaint(int userId,
            String title,
            String description,
            ComplaintCategory category,
            ComplaintPriority priority) {

        if (!InputValidator.isValidTitle(title)) {
            System.out.println("Invalid complaint title.");
            return false;
        }

        if (!InputValidator.isValidDescription(description)) {
            System.out.println("Invalid complaint description.");
            return false;
        }

        Complaint complaint = new Complaint(
                IDGenerator.generateComplaintID(),
                userId,
                title,
                description,
                category,
                priority,
                ComplaintStatus.OPEN,
                LocalDateTime.now(),
                LocalDateTime.now(),
                "Not Assigned",
                "Pending");

        complaintRepository.addComplaint(complaint);

        System.out.println("\n======================================");
        System.out.println(" Complaint Submitted Successfully");
        System.out.println("======================================");
        System.out.println("Complaint ID : " + complaint.getComplaintId());
        System.out.println("Status       : " + complaint.getStatus());
        System.out.println("Priority     : " + complaint.getPriority());
        System.out.println("======================================");

        return true;
    }

    /**
     * View complaints submitted by a user
     */
    public void viewMyComplaints(int userId) {

        ArrayList<Complaint> complaints = complaintRepository.getUserComplaints(userId);

        if (complaints.isEmpty()) {

            System.out.println("\nNo complaints found.");

            return;

        }

        System.out.println("\n========== MY COMPLAINTS ==========");

        for (Complaint complaint : complaints) {

            printComplaint(complaint);

        }

    }

    /**
     * View all complaints
     */
    public void viewAllComplaints() {

        ArrayList<Complaint> complaints = complaintRepository.getAllComplaints();

        if (complaints.isEmpty()) {

            System.out.println("\nNo complaints available.");

            return;

        }

        System.out.println("\n========== ALL COMPLAINTS ==========");

        for (Complaint complaint : complaints) {

            printComplaint(complaint);

        }

    }

    /**
     * Search complaint by ID
     */
    public Complaint searchComplaint(String complaintId) {

        Complaint complaint = complaintRepository.findByComplaintId(complaintId);

        if (complaint == null) {

            System.out.println("\nComplaint not found.");

            return null;

        }

        System.out.println("\nComplaint Found");

        printComplaint(complaint);

        return complaint;

    }

    /**
     * Print complaint details
     */
    private void printComplaint(Complaint complaint) {

        System.out.println("----------------------------------------");
        System.out.println("Complaint ID : " + complaint.getComplaintId());
        System.out.println("User ID      : " + complaint.getUserId());
        System.out.println("Title        : " + complaint.getTitle());
        System.out.println("Description  : " + complaint.getDescription());
        System.out.println("Category     : " + complaint.getCategory());
        System.out.println("Priority     : " + complaint.getPriority());
        System.out.println("Status       : " + complaint.getStatus());
        System.out.println("Assigned To  : " + complaint.getAssignedTo());
        System.out.println("Resolution   : " + complaint.getResolution());
        System.out.println("Created On   : " + complaint.getCreatedDate());
        System.out.println("Updated On   : " + complaint.getUpdatedDate());
        System.out.println("----------------------------------------");
    }

    /**
     * Assign complaint to an admin
     */
    public boolean assignComplaint(String complaintId, String adminName) {

        Complaint complaint = complaintRepository.findByComplaintId(complaintId);

        if (complaint == null) {

            System.out.println("\nComplaint not found.");

            return false;

        }

        complaint.setAssignedTo(adminName);
        complaint.setStatus(ComplaintStatus.ASSIGNED);
        complaint.setUpdatedDate(LocalDateTime.now());

        complaintRepository.updateComplaint();

        System.out.println("\nComplaint assigned successfully.");

        return true;

    }

    /**
     * Update complaint status
     */
    public boolean updateStatus(String complaintId,
            ComplaintStatus status) {

        Complaint complaint = complaintRepository.findByComplaintId(complaintId);

        if (complaint == null) {

            System.out.println("\nComplaint not found.");

            return false;

        }

        complaint.setStatus(status);
        complaint.setUpdatedDate(LocalDateTime.now());

        complaintRepository.updateComplaint();

        System.out.println("\nStatus updated successfully.");

        return true;

    }

    /**
     * Add resolution to complaint
     */
    public boolean addResolution(String complaintId,
            String resolution) {

        Complaint complaint = complaintRepository.findByComplaintId(complaintId);

        if (complaint == null) {

            System.out.println("\nComplaint not found.");

            return false;

        }

        if (resolution == null || resolution.trim().isEmpty()) {

            System.out.println("\nResolution cannot be empty.");

            return false;

        }

        complaint.setResolution(resolution);
        complaint.setStatus(ComplaintStatus.RESOLVED);
        complaint.setUpdatedDate(LocalDateTime.now());

        complaintRepository.updateComplaint();

        System.out.println("\nResolution added successfully.");

        return true;

    }

    /**
     * Close complaint
     */
    public boolean closeComplaint(String complaintId) {

        Complaint complaint = complaintRepository.findByComplaintId(complaintId);

        if (complaint == null) {

            System.out.println("\nComplaint not found.");

            return false;

        }

        if (complaint.getStatus() != ComplaintStatus.RESOLVED) {

            System.out.println("\nOnly resolved complaints can be closed.");

            return false;

        }

        complaint.setStatus(ComplaintStatus.CLOSED);
        complaint.setUpdatedDate(LocalDateTime.now());

        complaintRepository.updateComplaint();

        System.out.println("\nComplaint closed successfully.");

        return true;

    }

    /**
     * Reopen a closed complaint
     */
    public boolean reopenComplaint(String complaintId) {

        Complaint complaint = complaintRepository.findByComplaintId(complaintId);

        if (complaint == null) {

            System.out.println("\nComplaint not found.");

            return false;

        }

        if (complaint.getStatus() != ComplaintStatus.CLOSED) {

            System.out.println("\nOnly closed complaints can be reopened.");

            return false;

        }

        complaint.setStatus(ComplaintStatus.OPEN);
        complaint.setUpdatedDate(LocalDateTime.now());

        complaintRepository.updateComplaint();

        System.out.println("\nComplaint reopened successfully.");

        return true;

    }

    /**
     * Check whether a complaint exists
     */
    public boolean complaintExists(String complaintId) {

        return complaintRepository.findByComplaintId(complaintId) != null;

    }

    /**
     * Filter complaints by status
     */
    public void filterByStatus(ComplaintStatus status) {

        ArrayList<Complaint> complaints = complaintRepository.getAllComplaints();

        boolean found = false;

        System.out.println("\n========== " + status + " COMPLAINTS ==========");

        for (Complaint complaint : complaints) {

            if (complaint.getStatus() == status) {

                printComplaint(complaint);
                found = true;

            }

        }

        if (!found) {

            System.out.println("No complaints found.");

        }

    }

    /**
     * Filter complaints by priority
     */
    public void filterByPriority(ComplaintPriority priority) {

        ArrayList<Complaint> complaints = complaintRepository.getAllComplaints();

        boolean found = false;

        System.out.println("\n========== " + priority + " PRIORITY ==========");

        for (Complaint complaint : complaints) {

            if (complaint.getPriority() == priority) {

                printComplaint(complaint);
                found = true;

            }

        }

        if (!found) {

            System.out.println("No complaints found.");

        }

    }

    /**
     * Filter complaints by category
     */
    public void filterByCategory(ComplaintCategory category) {

        ArrayList<Complaint> complaints = complaintRepository.getAllComplaints();

        boolean found = false;

        System.out.println("\n========== " + category + " COMPLAINTS ==========");

        for (Complaint complaint : complaints) {

            if (complaint.getCategory() == category) {

                printComplaint(complaint);
                found = true;

            }

        }

        if (!found) {

            System.out.println("No complaints found.");

        }

    }

    /**
     * Complaint Statistics
     */
    public void showStatistics() {

        ArrayList<Complaint> complaints = complaintRepository.getAllComplaints();

        int total = complaints.size();

        int open = 0;
        int assigned = 0;
        int resolved = 0;
        int closed = 0;

        for (Complaint complaint : complaints) {

            switch (complaint.getStatus()) {

                case OPEN:
                    open++;
                    break;

                case ASSIGNED:
                    assigned++;
                    break;

                case RESOLVED:
                    resolved++;
                    break;

                case CLOSED:
                    closed++;
                    break;
            }

        }

        System.out.println("\n========================================");
        System.out.println("       COMPLAINT STATISTICS");
        System.out.println("========================================");

        System.out.println("Total Complaints : " + total);
        System.out.println("Open             : " + open);
        System.out.println("Assigned         : " + assigned);
        System.out.println("Resolved         : " + resolved);
        System.out.println("Closed           : " + closed);

        System.out.println("========================================");

    }

    /**
     * Total complaints
     */
    public int getTotalComplaints() {

        return complaintRepository.getAllComplaints().size();

    }

    /**
     * Open complaints
     */
    public int getOpenComplaints() {

        int count = 0;

        for (Complaint complaint : complaintRepository.getAllComplaints()) {

            if (complaint.getStatus() == ComplaintStatus.OPEN)

                count++;

        }

        return count;

    }

    /**
     * Resolved complaints
     */
    public int getResolvedComplaints() {

        int count = 0;

        for (Complaint complaint : complaintRepository.getAllComplaints()) {

            if (complaint.getStatus() == ComplaintStatus.RESOLVED)

                count++;

        }

        return count;

    }

    /**
     * Closed complaints
     */
    public int getClosedComplaints() {

        int count = 0;

        for (Complaint complaint : complaintRepository.getAllComplaints()) {

            if (complaint.getStatus() == ComplaintStatus.CLOSED)

                count++;

        }

        return count;

    }

}