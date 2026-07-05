package com.example.govefficientapp.Model.MaintenanceReportDAO;

/**
 * Enum representing categories of maintenance issues reported by citizens.
 * <p>
 * Provides human-readable formatting via toString().
 * @author Boliang Liu
 */
public enum IssueType {
    /**
     * Damage to roads, e.g., potholes, cracks.
     */
    ROAD_DAMAGE,

    /**
     * Damage to public facilities, e.g., benches, bus stops.
     */
    FACILITY_DAMAGE,

    /**
     * Issues related to street or public lighting.
     */
    LIGHTS_ISSUE,

    /**
     * Water-related issues, e.g., leaks, standing water.
     */
    WATER_ISSUE,

    /**
     * Any other issue types not covered above.
     */
    OTHER;

    /**
     * Returns a human-friendly name for the issue type.
     * <p>
     * Converts enum constant (e.g., ROAD_DAMAGE) to Title Case ("Road Damage").
     *
     * @return formatted issue type string
     */
    @Override
    public String toString() {
        // Convert constant name to lower case and replace underscores with spaces
        String formatted = name().toLowerCase().replace('_', ' ');
        String[] words = formatted.split(" ");
        StringBuilder sb = new StringBuilder();
        // Capitalize first letter of each word
        for (String word : words) {
            if (!word.isEmpty()) {
                sb.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        // Trim trailing space and return
        return sb.toString().trim();
    }
}