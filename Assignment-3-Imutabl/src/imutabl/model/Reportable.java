package imutabl.model;

import imutabl.exceptions.InvalidActionException;

public interface Reportable {
    int MAX_REPORTS = 3;

    void report(String reason) throws InvalidActionException;

    int getReports();

    boolean isUnderReview();
}
