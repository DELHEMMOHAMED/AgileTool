package services;

import models.MeetingReport;

import java.util.ArrayList;
import java.util.List;

public class MeetingReportService {

    private List<MeetingReport> reports;

    public MeetingReportService() {
        this.reports = new ArrayList<>();
    }

    // Ajouter un rapport
    public void ajouterReport(MeetingReport report) {
        reports.add(report);
    }

    // Lister les rapports
    public List<MeetingReport> listerReports() {
        return reports;
    }
}
