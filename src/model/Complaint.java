package model;

import java.time.LocalDateTime;

public class Complaint {

    private String complaintId;
    private int userId;
    private String title;
    private String description;
    private ComplaintCategory category;
    private ComplaintPriority priority;
    private ComplaintStatus status;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private String assignedTo;
    private String resolution;

    public Complaint() {
    }

    public Complaint(String complaintId,
            int userId,
            String title,
            String description,
            ComplaintCategory category,
            ComplaintPriority priority,
            ComplaintStatus status,
            LocalDateTime createdDate,
            LocalDateTime updatedDate,
            String assignedTo,
            String resolution) {

        this.complaintId = complaintId;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;
        this.status = status;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.assignedTo = assignedTo;
        this.resolution = resolution;
    }

    public String getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(String complaintId) {
        this.complaintId = complaintId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ComplaintCategory getCategory() {
        return category;
    }

    public void setCategory(ComplaintCategory category) {
        this.category = category;
    }

    public ComplaintPriority getPriority() {
        return priority;
    }

    public void setPriority(ComplaintPriority priority) {
        this.priority = priority;
    }

    public ComplaintStatus getStatus() {
        return status;
    }

    public void setStatus(ComplaintStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    @Override
    public String toString() {
        return "\nComplaint ID : " + complaintId +
                "\nUser ID : " + userId +
                "\nTitle : " + title +
                "\nDescription : " + description +
                "\nCategory : " + category +
                "\nPriority : " + priority +
                "\nStatus : " + status +
                "\nCreated : " + createdDate +
                "\nUpdated : " + updatedDate +
                "\nAssigned To : " + assignedTo +
                "\nResolution : " + resolution;
    }
}