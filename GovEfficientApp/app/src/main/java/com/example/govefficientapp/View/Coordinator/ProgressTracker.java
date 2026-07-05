package com.example.govefficientapp.View.Coordinator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;

import java.util.List;

/**
 * Custom progress tracker view showing maintenance report status with visual indicators
 * This one is debugged and modified by DeepSeek.
 * @author Remon CHENG
 */
public class ProgressTracker extends LinearLayout {

    // Constants
    private static final int LINE_WIDTH = 10;     // Width of connection lines between dots
    private static final int DOT_RADIUS = 15;     // Radius of status indicator dots
    private static final int TEXT_PADDING = 20;   // Padding between dot and text
    private static final int LINE_HEIGHT = 80;    // Height of connection lines between dots
    private static final String[] STATUSES = {"SUBMITTED", "APPROVED", "WORKING", "DONE"};
    private static final String REJECTED_STATUS = "REJECTED";
    // Arguments
    private ReportStatus currentStatus;
    private List<String> descriptions;

    public ProgressTracker(@NonNull Context context) {
        super(context);
        init();
    }
    public ProgressTracker(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }
    public ProgressTracker(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        setOrientation(VERTICAL);
    }

    /**
     * Set the report's current status and the descriptions you want to show after each status texts.
     * @param status status of this report
     * @param descriptions 0~3: normal states description, 4: reject state description
     */
    public void setStatusAndDescriptions(ReportStatus status, List<String> descriptions) {
        if (descriptions == null || descriptions.size() != 5) {
            throw new IllegalArgumentException("Requires exactly 5 description items");
        }
        this.currentStatus = status;
        this.descriptions = descriptions;
        // To avoid any bugs, remove everything in this view before create
        removeAllViews();
        createProgressViews();
    }

    /**
     * Create the view.
     */
    private void createProgressViews() {
        final boolean isRejected = (currentStatus == ReportStatus.REJECTED);
        final int itemCount = isRejected ? 2 : STATUSES.length;
        // Add items to the layout
        for (int i = 0; i < itemCount; i++) {
            // Add text and dot
            addItemContainer(createDotView(i, isRejected), createStatusText(i, isRejected));
            // Add lines
            if (shouldAddLine(i, itemCount)) {
                addLineView(i, isRejected);
            }
        }
    }

    /**
     * Create the dot and text for a given status.
     * @param dot dot to be put in
     * @param text text to be put in
     */
    private void addItemContainer(View dot, TextView text) {
        LinearLayout container = new LinearLayout(getContext());
        container.setOrientation(HORIZONTAL);
        container.setGravity(Gravity.CENTER_VERTICAL);

        LayoutParams dotParams = new LayoutParams(2 * DOT_RADIUS, 2 * DOT_RADIUS);
        dotParams.gravity = Gravity.CENTER_VERTICAL;

        container.addView(dot, dotParams);
        container.addView(text);
        addView(container);
    }

    /**
     * Create the dot by its status.
     * @param index status index (0~3)
     * @param isRejected if the report in rejected status
     * @return the dot created
     */
    private DotView createDotView(int index, boolean isRejected) {
        return new DotView(getContext(),
                shouldActivateDot(index, isRejected),
                isRejected
        );
    }

    /**
     * Create the text to show by its status and input string.
     * @param index status index (0~3)
     * @param isRejected if the report in rejected status
     * @return the text view created
     */
    private TextView createStatusText(int index, boolean isRejected) {
        TextView text = new TextView(getContext());
        text.setLayoutParams(new LinearLayout.LayoutParams(
                0,
                LayoutParams.WRAP_CONTENT,
                1f // Use weight to fill remaining space
        ));
        text.setPadding(TEXT_PADDING, 0, 0, 0);
        text.setTextColor(Color.BLACK);
        text.setText(getStatusText(index, isRejected) + "\n" + getDescription(index, isRejected));
        return text;
    }

    /**
     * Create the line between dots.
     * @param index status index of the above dot
     * @param isRejected if the report in rejected status
     */
    private void addLineView(int index, boolean isRejected) {
        View line = new View(getContext());
        line.setBackgroundColor(getLineColor(index, isRejected));

        LayoutParams params = new LayoutParams(
                LINE_WIDTH,
                LINE_HEIGHT
        );
        // Align line center with dot center
        params.leftMargin = DOT_RADIUS - LINE_WIDTH/2;
        params.setMarginStart(params.leftMargin);

        addView(line, params);
    }

    /**
     * Tell if there should be a line after.
     * @param index status index of the above dot
     * @param totalItems total item numbers, rejected = 2, normal = 4
     * @return
     */
    private boolean shouldAddLine(int index, int totalItems) {
        return index < totalItems - 1;
    }

    /**
     * Tell if this dot should be activated. If a report is rejected, all two dots are activated.
     * @param index the index of current dot
     * @param isRejected if the report in rejected status
     * @return a boolean to show if this dot should be activated
     */
    private boolean shouldActivateDot(int index, boolean isRejected) {
        return isRejected ? (index <= 1) : (index <= getStatusIndex(currentStatus));
    }

    /**
     * Judge the line color. Above is: activated -> green, inactivated -> grey, rejected -> red.
     * @param index the index of above dot
     * @param isRejected if the report in rejected status
     * @return the color number
     */
    private int getLineColor(int index, boolean isRejected) {
        if (isRejected) return Color.RED;
        return (index < getStatusIndex(currentStatus)) ? Color.GREEN : Color.GRAY;
    }

    /**
     * Get the status text to show. If the report is rejected, then the first one should be submitted
     * and the second one should be rejected. Otherwise follow normal procedure.
     * @param index the current status index
     * @param isRejected if the report in rejected status
     * @return the status string to show
     */
    private String getStatusText(int index, boolean isRejected) {
        return isRejected ?
                (index == 0 ? STATUSES[0] : REJECTED_STATUS) :
                STATUSES[index];
    }

    /**
     * Get the description text to show. If the report is rejected, then the first one should be the
     * [0] in description array, the second one should be the [4]. Otherwise follow normal index.
     * @param index the current status index
     * @param isRejected if the report in rejected status
     * @return the description to show
     */
    private String getDescription(int index, boolean isRejected) {
        return isRejected ?
                (index == 0 ? descriptions.get(0) : descriptions.get(4)) :
                descriptions.get(index);
    }

    /**
     * Get the status index from text. Rejected should be dealt with separately.
     * @param status the status of report
     * @return status index
     */
    private int getStatusIndex(ReportStatus status) {
        switch (status) {
            case SUBMITTED: return 0;
            case APPROVED:  return 1;
            case WORKING:   return 2;
            case DONE:     return 3;
            default:       return -1;
        }
    }

    /**
     * Custom View class for drawing status indicator dots
     */
    private static class DotView extends View {
        private final boolean isActive;
        private final boolean isRejected;

        /**
         * Constructor of this dot.
         * @param context the context
         * @param isActive if this dot is active
         * @param isRejected if the report is rejected
         */
        public DotView(Context context, boolean isActive, boolean isRejected) {
            super(context);
            this.isActive = isActive;
            this.isRejected = isRejected;
        }

        /**
         * Calculate the size of the dot to avoid to be too small.
         * @param widthMeasureSpec horizontal space requirements as imposed by the parent.
         *                         The requirements are encoded with
         *                         {@link android.view.View.MeasureSpec}.
         * @param heightMeasureSpec vertical space requirements as imposed by the parent.
         *                         The requirements are encoded with
         *                         {@link android.view.View.MeasureSpec}.
         */
        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(2 * DOT_RADIUS, 2 * DOT_RADIUS);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(calculateDotColor());
            canvas.drawCircle(getWidth()/2f, getHeight()/2f, DOT_RADIUS, paint);
        }

        /**
         * Get the color of the dot by status.
         * @return color in integer
         */
        private int calculateDotColor() {
            return isRejected ? Color.RED : (isActive ? Color.GREEN : Color.GRAY);
        }
    }
}