package com.example.govefficientapp.View.Coordinator;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.R;

/**
 * Search fragment in dashboard.
 * @author Remon CHENG
 */
public class CoordinatorDashboardSearch extends Fragment {

    // Components in view
    private Button searchButton;
    private Button aiButton;
    private Spinner issueTypeSpinner;
    private TextView dateInputView;
    private TextView latitudeInputView;
    private TextView longtitudeInputView;
    // Methods
    private Searching searching;

    public CoordinatorDashboardSearch() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @return A new instance of fragment CoordinatorDashboardSearch.
     */
    public static CoordinatorDashboardSearch newInstance() {
        CoordinatorDashboardSearch fragment = new CoordinatorDashboardSearch();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }
        if (requireActivity() instanceof Searching) {
            searching = (Searching) requireActivity();
        } else {
            throw new ClassCastException(requireActivity() + " MUST implement Searching");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_action_search, container, false);
        issueTypeSpinner = view.findViewById(R.id.coordinator_search_type);
        dateInputView = view.findViewById(R.id.coordinaor_search_date);
        searchButton = view.findViewById(R.id.coordinator_search_button_search);
        aiButton = view.findViewById(R.id.coordinator_search_ai_button);
        latitudeInputView = view.findViewById(R.id.coordinator_search_latitude);
        longtitudeInputView = view.findViewById(R.id.coordinator_search_longitude);
        searchButton.setOnClickListener(v -> {
            // Call search method. To avoid crash, wrap it with try catch.
            try {
                searching.searchFor(dateInputView.getText().toString(), stringToType(issueTypeSpinner.getSelectedItem().toString()), getInteger(latitudeInputView.getText().toString()), getInteger(longtitudeInputView.getText().toString()));
                Bundle args = new Bundle();
                args.putString("category", "SEARCH RESULT");
                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.go_to_list, args);
            } catch (IllegalArgumentException e) {
                Toast.makeText(requireContext(), "Illegal character in input!", Toast.LENGTH_SHORT).show();
            }
        });
        aiButton.setOnClickListener(v -> {
            searching.callAI();
        });
        return view;
    }

    /**
     * Internal method. Get the Integer in String. Use this to avoid blank string causing problem.
     * @param string input string
     * @return the integer
     */
    private Integer getInteger(String string) {
        if (string.isBlank()) {
            return null;
        }
        return Integer.parseInt(string);
    }

    /**
     * Internal method. Get IssueType type by String.
     * @param input input string
     * @return the type that the string represent
     */
    private IssueType stringToType(String input) {
        switch (input) {
            case "Road Damage": return IssueType.ROAD_DAMAGE;
            case "Facility Damage": return IssueType.FACILITY_DAMAGE;
            case "Light Issue": return IssueType.LIGHTS_ISSUE;
            case "Water Issue": return IssueType.WATER_ISSUE;
            case "Other": return IssueType.OTHER;
            default: return null;
        }
    }

    /**
     * Searching method to be implemented in the activity.
     */
    interface Searching {
        /**
         * Call search method in facade.
         * @param date date in string
         * @param issueType issue type
         * @param latitude latitude
         * @param longitude longitude
         */
        void searchFor(String date, IssueType issueType, Integer latitude, Integer longitude);

        /**
         * Call the ai activity.
         */
        void callAI();
    }
}