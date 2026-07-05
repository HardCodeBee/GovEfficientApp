package com.example.govefficientapp.DAOTest.MaintanceReportDAOTest;

import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;

public class IssueTypeTest {

    @Test
    public void testValues() {
        assertArrayEquals(
                "Enum should contain ROAD_DAMAGE, FACILITY_DAMAGE, LIGHTS_ISSUE, WATER_ISSUE, OTHER",
                new IssueType[]{
                        IssueType.ROAD_DAMAGE,
                        IssueType.FACILITY_DAMAGE,
                        IssueType.LIGHTS_ISSUE,
                        IssueType.WATER_ISSUE,
                        IssueType.OTHER
                },
                IssueType.values()
        );
    }

    @Test
    public void testValueOf() {
        assertEquals(IssueType.ROAD_DAMAGE, IssueType.valueOf("ROAD_DAMAGE"));
        assertEquals(IssueType.FACILITY_DAMAGE, IssueType.valueOf("FACILITY_DAMAGE"));
        assertEquals(IssueType.LIGHTS_ISSUE, IssueType.valueOf("LIGHTS_ISSUE"));
        assertEquals(IssueType.WATER_ISSUE, IssueType.valueOf("WATER_ISSUE"));
        assertEquals(IssueType.OTHER, IssueType.valueOf("OTHER"));
    }

    @Test
    public void testToString() {
        assertEquals("Road Damage", IssueType.ROAD_DAMAGE.toString());
        assertEquals("Facility Damage", IssueType.FACILITY_DAMAGE.toString());
        assertEquals("Lights Issue", IssueType.LIGHTS_ISSUE.toString());
        assertEquals("Water Issue", IssueType.WATER_ISSUE.toString());
        assertEquals("Other", IssueType.OTHER.toString());
    }
}