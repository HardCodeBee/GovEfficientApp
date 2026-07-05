package com.example.govefficientapp.DAOTest.MaintanceReportDAOTest;

import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;

public class ReportStatusTest {

    @Test
    public void testValues() {
        assertArrayEquals(
                "Enum should contain SUBMITTED, APPROVED, REJECTED, WORKING, DONE",
                new ReportStatus[]{
                        ReportStatus.SUBMITTED,
                        ReportStatus.APPROVED,
                        ReportStatus.REJECTED,
                        ReportStatus.WORKING,
                        ReportStatus.DONE
                },
                ReportStatus.values()
        );
    }

    @Test
    public void testValueOf() {
        assertEquals(ReportStatus.SUBMITTED, ReportStatus.valueOf("SUBMITTED"));
        assertEquals(ReportStatus.APPROVED, ReportStatus.valueOf("APPROVED"));
        assertEquals(ReportStatus.REJECTED, ReportStatus.valueOf("REJECTED"));
        assertEquals(ReportStatus.WORKING, ReportStatus.valueOf("WORKING"));
        assertEquals(ReportStatus.DONE, ReportStatus.valueOf("DONE"));
    }
}