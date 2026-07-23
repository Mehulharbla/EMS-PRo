package main;

public class Report {

    private String reportType;
    private String generatedDate;
    private String reportDetails;

    // Constructor
    public Report(String reportType,
                  String generatedDate,
                  String reportDetails) {

        this.reportType = reportType;
        this.generatedDate = generatedDate;
        this.reportDetails = reportDetails;

    }

    // Getters

    public String getReportType() {
        return reportType;
    }

    public String getGeneratedDate() {
        return generatedDate;
    }

    public String getReportDetails() {
        return reportDetails;
    }

    // Setters

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public void setGeneratedDate(String generatedDate) {
        this.generatedDate = generatedDate;
    }

    public void setReportDetails(String reportDetails) {
        this.reportDetails = reportDetails;
    }

}