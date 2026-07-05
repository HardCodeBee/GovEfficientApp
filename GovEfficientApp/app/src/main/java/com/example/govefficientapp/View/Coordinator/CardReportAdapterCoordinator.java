package com.example.govefficientapp.View.Coordinator;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.R;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for showing the report list.
 * @author Remon CHENG
 */
public class CardReportAdapterCoordinator extends RecyclerView.Adapter<CardReportAdapterCoordinator.ReportViewHolder> {

    // List to show
    private List<MaintenanceReport> dataList;
    // Button click listeners
    private final OnButtonsClickListener listener;

    public CardReportAdapterCoordinator(List<MaintenanceReport> dataList, ReportsList context) {
        this.dataList = new ArrayList<>();
        this.dataList.addAll(dataList);
        this.listener = (OnButtonsClickListener) context;
    }

    /**
     * Used to update the list. Will replace the list showing with input one.
     * @param newList input list
     */
    public void updateData(List<MaintenanceReport> newList) {
        dataList.clear();
        dataList.addAll(newList);
        notifyDataSetChanged();
    }

    /**
     * Button click listeners.
     */
    public interface OnButtonsClickListener {
        /**
         * Open the detail viewing screen of a report.
         * @param position card index of where clicked button sits
         */
        void onViewClick(int position);
        /**
         * Assign a report to workers. Should open a popup menu for selection.
         * @param position card index of where clicked button sits
         */
        void onAssignClick(int position);
        /**
         * Approve a report.
         * @param position card index of where clicked button sits
         */
        void onApproveClick(int position);
        /**
         * Reject a report
         * @param position card index of where clicked button sits
         */
        void onRejectClick(int position);
    }

    @NonNull
    @Override
    public ReportViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.coordinator_report_card, parent, false);
        return new ReportViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReportViewHolder holder, int position) {
        MaintenanceReport report = dataList.get(position);
        // Set info to show on card
        holder.id.setText("#" + report.getReportId());
        holder.date.setText("Submission:" + report.getSubmitTime().format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM)).toString());
        holder.status.setText(report.getCurrentStatus().toString());
        holder.description.setText(report.getDescription());
        holder.type.setText(report.getIssueType().toString());
        // Set button visibility
        switch (report.getCurrentStatus()) {
            case SUBMITTED: {
                holder.button_view.setVisibility(View.VISIBLE);
                holder.button_assign.setVisibility(View.GONE);
                holder.button_approve.setVisibility(View.VISIBLE);
                holder.button_reject.setVisibility(View.VISIBLE);
                break;
            }
            case APPROVED: {
                holder.button_view.setVisibility(View.VISIBLE);
                holder.button_assign.setVisibility(View.VISIBLE);
                holder.button_approve.setVisibility(View.GONE);
                holder.button_reject.setVisibility(View.GONE);
                break;
            }
            default: {
                holder.button_view.setVisibility(View.VISIBLE);
                holder.button_assign.setVisibility(View.GONE);
                holder.button_approve.setVisibility(View.GONE);
                holder.button_reject.setVisibility(View.GONE);
                break;
            }
        }
        // Set button press listener
        holder.button_view.setOnClickListener(v -> listener.onViewClick(position));
        holder.button_assign.setOnClickListener(v -> listener.onAssignClick(position));
        holder.button_approve.setOnClickListener(v -> listener.onApproveClick(position));
        holder.button_reject.setOnClickListener(v -> listener.onRejectClick(position));
    }

    @Override
    public int getItemCount() {
        if (dataList == null) {
            return 0;
        } else {
            return dataList.size();
        }
    }

    static class ReportViewHolder extends RecyclerView.ViewHolder {
        TextView id, status, date, description, type;
        Button button_view, button_assign, button_approve, button_reject;

        public ReportViewHolder(@NonNull View itemView) {
            super(itemView);
            // Initialize all components
            this.id = itemView.findViewById(R.id.coordinator_report_card_id);
            this.status = itemView.findViewById(R.id.coordinator_report_card_status);
            this.date = itemView.findViewById(R.id.coordinator_report_card_submit_date);
            this.description = itemView.findViewById(R.id.coordinator_report_card_description);
            this.type = itemView.findViewById(R.id.coordinator_report_card_coordinator_report_card_type);
            this.button_view = itemView.findViewById(R.id.coordinator_report_card_view_button);
            this.button_assign = itemView.findViewById(R.id.coordinator_report_card_assign_button);
            this.button_approve = itemView.findViewById(R.id.coordinator_report_card_approve_button);
            this.button_reject = itemView.findViewById(R.id.coordinator_report_card_reject_button);
        }
    }
}
