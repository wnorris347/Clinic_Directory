package com.example.cyhealthfrontend.masterSchedule;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;

import com.example.cyhealthfrontend.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;


/**
 * @author Em Bradley-DeHaan
 *
 */

/**
 *
 * View for a Time Table to be used in both the Admin Master Schedule and all Personal Schedules.
 *
 */
public class TimeTableView extends LinearLayout {
    private static final int DEFAULT_ROW_COUNT = 13;
    private static final int DEFAULT_COLUMN_COUNT = 6;
    private static final int DEFAULT_CELL_HEIGHT_DP = 50;
    private static final int DEFAULT_SIDE_CELL_WIDTH_DP = 30;
    private static final int DEFAULT_START_TIME = 9;


    private static final int DEFAULT_SIDE_HEADER_FONT_SIZE_DP = 13;
    private static final int DEFAULT_HEADER_FONT_SIZE_DP = 15;
    private static final int DEFAULT_HEADER_HIGHLIGHT_FONT_SIZE_DP = 15;
    private static final int DEFAULT_STICKER_FONT_SIZE_DP = 13;


    /**
     * Number of rows of this TimeTableView.
     */
    private int rowCount;
    /**
     * Number of columns of this TimeTableView.
     */
    private int columnCount;
    /**
     * Defined cell height for this TimeTableView.
     */
    private int cellHeight;
    /**
     * Defined cell width for the time cells of this TimeTableView.
     */
    private int sideCellWidth;
    /**
     * String array containing the header titles for this TimeTableView.
     */
    private String[] headerTitle;
    /**
     * String array containing some generic sticker colors for this TimeTableView.
     */
    private String[] stickerColors;
    /**
     * Starting time of the TimeTableView to be displayed.
     */
    private int startTime;
    /**
     * Color for highlighted headers for this TimeTableView.
     */
    private int headerHighlightColor;
    /**
     * Graphical representation of ShiftStickers on the Schedule for this TimeTableView.
     */
    private RelativeLayout stickerBox;
    /**
     * Headers for this TimeTableView.
     */
    TableLayout tableHeader;
    /**
     * TableLayout being used in the TimeTableView XML.
     */
    TableLayout tableBox;
    /**
     * Application context for this TimeTableView.
     */
    private final Context context;
    /**
     * Shift Stickers with designated indices assigned to them.
     */
    HashMap<Integer, ShiftSticker> stickers = new HashMap<>();
    /**
     * Current number of ShiftStickers.
     */
    private int stickerCount = -1;
    /**
     * Listener for click events on the ShiftStickers for this TimeTableView.
     */
    private OnStickerSelectedListener stickerSelectedListener = null;
    /**
     * Color for highlightMode of this TimeTableView.
     */
    private HighlightMode highlightMode = HighlightMode.COLOR;
    /**
     * Types of headers to be displayed in this TimeTableView.
     */
    private HeaderMode headerMode = HeaderMode.ADMIN;


    /**
     * Constructor for a TimeTableView object.
     * @param context Context of the application.
     */
    public TimeTableView(Context context) {
        super(context, null);
        this.context = context;
    }


    /**
     * Constructor for a TimeTableView object.
     * @param context Context of the application.
     * @param attrs Attributes for this TimeTableView.
     */
    public TimeTableView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }


    /**
     * Constructor for a TimeTableView object.
     * @param context Context of the application.
     * @param attrs Attributes for this TimeTableView.
     * @param defStyleAttr Default attributes to use for this TimeTableView.
     */
    public TimeTableView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.context = context;
        getAttrs(attrs);
        init();
    }


    private void getAttrs(AttributeSet attrs) {
        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.TimeTableView);
        rowCount = DEFAULT_ROW_COUNT - 1;
        columnCount = DEFAULT_COLUMN_COUNT;
        cellHeight = dp2Px(DEFAULT_CELL_HEIGHT_DP);
        sideCellWidth = dp2Px(DEFAULT_SIDE_CELL_WIDTH_DP);
        // find what the header type will be (admin or worker):
        int headerType = a.getInteger(R.styleable.TimeTableView_header_display_type, 0);
        // no headers:
        if (headerType == 0)    {
            headerMode = HeaderMode.ADMIN;
            headerTitle = null;
        }
        // headers for days of the week that the hospital is open:
        else if (headerType == 1)   {
            headerMode = HeaderMode.WORKER;
            headerTitle = a.getResources().getStringArray(a.getResourceId(R.styleable.TimeTableView_header_title, R.array.header_title));
        }
        int colorsId = R.array.default_sticker_color;
        stickerColors = a.getResources().getStringArray(colorsId);
        startTime = DEFAULT_START_TIME;
        headerHighlightColor = R.color.white;
        // find what the highlight mode will be (color or image):
        int highlightTypeValue = a.getInteger(R.styleable.TimeTableView_header_highlight_type,0);
        if(highlightTypeValue == 0)
            highlightMode = HighlightMode.COLOR;
        else if(highlightTypeValue == 1)
            highlightMode = HighlightMode.IMAGE;
        a.recycle();
    }


    private void init() {
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view;
        // set up Master Schedule TimeTableView:
        if (headerMode == HeaderMode.ADMIN) {
            view = layoutInflater.inflate(R.layout.view_mastertimetable, this, false);
            addView(view);
        }
        // set up Personal Schedule TimeTableView:
        else {
            view = layoutInflater.inflate(R.layout.view_timetable, this, false);
            addView(view);
            tableHeader = view.findViewById(R.id.table_header);
        }

        stickerBox = view.findViewById(R.id.sticker_box);
        tableBox = view.findViewById(R.id.table_box);

        createTable();
    }


    /**
     * Event Listener for clicking a ShiftSticker.
     * @param listener Event Listener for click events.
     */
    public void setOnStickerSelectEventListener(OnStickerSelectedListener listener) {
        stickerSelectedListener = listener;
    }


    /**
     * Get all schedules of this Time Table.
     * @return All schedules for this Time Table.
     */
    public ArrayList<Schedule> getAllSchedulesInStickers() {
        ArrayList<Schedule> allSchedules = new ArrayList<>();
        for (int key : stickers.keySet()) {
            for (Schedule schedule : Objects.requireNonNull(stickers.get(key)).getSchedules()) {
                allSchedules.add(schedule);
            }
        }
        return allSchedules;
    }


    /**
     * Removes all Schedules from the TimeTableView.
     */
    public void removeAll() {
        for (int key : stickers.keySet()) {
            ShiftSticker sticker = stickers.get(key);
            for (TextView tv : sticker.getViews()) {
                stickerBox.removeView(tv);
            }
        }
        stickers.clear();
    }

    /**
     * Adds a schedule to the list of schedules for this Time Table.
     * @param schedules ArrayList of Schedules to add.
     */
    public void add(ArrayList<Schedule> schedules) {
        add(schedules, -1);
    }


    private void add(final ArrayList<Schedule> schedules, int specIdx) {
        final int count = specIdx < 0 ? ++stickerCount : specIdx;
        ShiftSticker sticker = new ShiftSticker();
        for (Schedule schedule : schedules) {
            TextView tv = new TextView(context);

            RelativeLayout.LayoutParams param = createStickerParam(schedule);
            tv.setLayoutParams(param);
            tv.setPadding(10, 0, 10, 0);

            if (schedule.getStickerType() == 0)
                tv.setText(schedule.getWorker());
            else if (schedule.getStickerType() == 1)
                tv.setText(schedule.getShift().getStartTime().toString());
            tv.setTextColor(Color.parseColor("#FFFFFF"));
            tv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, DEFAULT_STICKER_FONT_SIZE_DP);
            tv.setTypeface(null, Typeface.BOLD);

            // set as a click event listener:
            tv.setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(stickerSelectedListener != null)
                        stickerSelectedListener.OnStickerSelected(count, schedules);
                }
            });

            sticker.addTextView(tv);
            sticker.addSchedule(schedule);
            stickers.put(count, sticker);
            stickerBox.addView(tv);
        }
        setStickerColor();
    }


    /**
     * Sets the highlight mode to either COLOR or IMAGE mode, depending on the input.
     * @param idx Which mode the highlighted tab will appear as.
     */
    public void setHeaderHighlight(int idx) {
        if(idx < 0)return;
        TableRow row = (TableRow) tableHeader.getChildAt(0);
        View element = row.getChildAt(idx);
        if(highlightMode == HighlightMode.COLOR) {
            TextView tx = (TextView)element;
            tx.setTextColor(Color.parseColor("#FFFFFF"));
            tx.setBackgroundColor(headerHighlightColor);
            tx.setTypeface(null, Typeface.BOLD);
            tx.setTextSize(TypedValue.COMPLEX_UNIT_DIP, DEFAULT_HEADER_HIGHLIGHT_FONT_SIZE_DP);
        }
        //don't use this
//        else if(highlightMode == HighlightMode.HIGHLIGHTED){
//            RelativeLayout outer = new RelativeLayout(context);
//            outer.setLayoutParams(createTableRowParam(cellHeight));
//            ImageView iv = new ImageView(context);
//            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(headerHighlightImageSize,headerHighlightImageSize);
//            params.addRule(RelativeLayout.CENTER_IN_PARENT,RelativeLayout.TRUE);
//            iv.setLayoutParams(params);
//            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
//
//            row.removeViewAt(idx);
//            outer.addView(iv);
//            row.addView(outer,idx);
//        }
    }


    private void setStickerColor() {
        int size = stickers.size();
        int[] orders = new int[size];
        int i = 0;
        for (int key : stickers.keySet()) {
            orders[i++] = key;
        }
        Arrays.sort(orders);

        int colorSize = stickerColors.length;

        for (i = 0; i < size; i++) {
            for (TextView v : Objects.requireNonNull(stickers.get(orders[i])).getViews()) {
                v.setBackgroundColor(Color.parseColor(stickerColors[i % (colorSize)]));
            }
        }

    }


    private void createTable() {
        createTableHeader();
        for (int i = 0; i < rowCount; i++) {
            TableRow tableRow = new TableRow(context);
            tableRow.setLayoutParams(createTableLayoutParam());

            for (int k = 0; k < columnCount; k++) {
                TextView tv = new TextView(context);
                tv.setLayoutParams(createTableRowParam(cellHeight));
                if (k == 0) {
                    tv.setText(getHeaderTime(i));
                    tv.setTextColor(getResources().getColor(R.color.colorHeaderText, null));
                    tv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, DEFAULT_SIDE_HEADER_FONT_SIZE_DP);
                    tv.setBackgroundColor(getResources().getColor(R.color.colorHeader, null));
                    tv.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL);
                    tv.setLayoutParams(createTableRowParam(sideCellWidth, cellHeight));
                } else {
                    tv.setText("");
                    tv.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.item_border, null));
                    tv.setGravity(Gravity.END);
                }
                tableRow.addView(tv);
            }
            tableBox.addView(tableRow);
        }
    }


    private void createTableHeader() {
        if (headerMode == HeaderMode.ADMIN)
            return;

        TableRow tableRow = new TableRow(context);
        tableRow.setLayoutParams(createTableLayoutParam());

        for (int i = 0; i < columnCount; i++) {
            TextView tv = new TextView(context);
            if (i == 0) {
                tv.setLayoutParams(createTableRowParam(sideCellWidth, cellHeight));
            } else {
                tv.setLayoutParams(createTableRowParam(cellHeight));
            }
            tv.setTextColor(getResources().getColor(R.color.colorHeaderText, null));
            tv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, DEFAULT_HEADER_FONT_SIZE_DP);
            tv.setText(headerTitle[i]);
            tv.setGravity(Gravity.CENTER);

            tableRow.addView(tv);
        }
        tableHeader.addView(tableRow);
    }


    private RelativeLayout.LayoutParams createStickerParam(Schedule schedule) {
        int cell_w = calCellWidth();

        RelativeLayout.LayoutParams param = new RelativeLayout.LayoutParams(cell_w, calStickerHeightPx(schedule));
        param.addRule(RelativeLayout.ALIGN_PARENT_TOP);
        param.addRule(RelativeLayout.ALIGN_PARENT_LEFT);
        param.setMargins(sideCellWidth + cell_w * schedule.getDayOfWeek(), calStickerTopPxByTime(schedule.getShift().getStartTime()), 0, 0);

        return param;
    }


    private int calCellWidth(){
        Display display = ((Activity) context).getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        return (size.x - getPaddingLeft() - getPaddingRight()- sideCellWidth) / (columnCount - 1);
    }


    private int calStickerHeightPx(Schedule schedule) {
        int startTopPx = calStickerTopPxByTime(schedule.getShift().getStartTime());
        int endTopPx = calStickerTopPxByTime(schedule.getShift().getEndTime());
        return endTopPx - startTopPx;
    }


    private int calStickerTopPxByTime(Time time) {
        return (time.getHour() - startTime) * cellHeight + (int) ((time.getMinute() / 60.0f) * cellHeight);
    }


    private TableLayout.LayoutParams createTableLayoutParam() {
        return new TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT, TableLayout.LayoutParams.MATCH_PARENT);
    }


    private TableRow.LayoutParams createTableRowParam(int h_px) {
        return new TableRow.LayoutParams(calCellWidth(), h_px);
    }


    private TableRow.LayoutParams createTableRowParam(int w_px, int h_px) {
        return new TableRow.LayoutParams(w_px, h_px);
    }


    private String getHeaderTime(int i) {
        int p = (startTime + i) % 24;
        int res = p <= 12 ? p : p - 12;
        return res + "";
    }


    static private int dp2Px(int dp) {
        return (int) (dp * Resources.getSystem().getDisplayMetrics().density);
    }


    private void onCreateByBuilder(@NonNull Builder builder) {
        this.rowCount = builder.rowCount;
        this.columnCount = builder.columnCount;
        this.cellHeight = builder.cellHeight;
        this.sideCellWidth = builder.sideCellWidth;
        this.headerTitle = builder.headerTitle;
        this.stickerColors = builder.stickerColors;
        this.startTime = builder.startTime;
        this.headerHighlightColor = builder.headerHighlightColor;

        init();
    }


    /**
     *
     * Interface for Sticker Click Events in the Time Table.
     *
     */
    public interface OnStickerSelectedListener {
        void OnStickerSelected(int idx, ArrayList<Schedule> schedules);
    }


    /**
     *
     * Static Builder class used for
     *
     */
    static class Builder {
        /**
         * Application context.
         */
        private final Context context;
        /**
         * Number of rows for this Builder.
         */
        private int rowCount;
        /**
         * Number of columns for this Builder.
         */
        private int columnCount;
        /**
         * Cell height of the time slots for this Builder.
         */
        private int cellHeight;
        /**
         * Side cell width for this Builder.
         */
        private int sideCellWidth;
        /**
         * String array containing header titles of this Builder.
         */
        private String[] headerTitle;
        /**
         * String array containing hex codes for generic stickers of this Builder.
         */
        private String[] stickerColors;
        /**
         * Starting time for the uppermost row of this Builder.
         */
        private int startTime;
        /**
         * Color for the headers in highlight mode for this Builder.
         */
        private int headerHighlightColor;


        /**
         * Constructor for a Builder object.
         * @param context Context of the application.
         */
        public Builder(Context context) {
            this.context = context;
            rowCount = DEFAULT_ROW_COUNT;
            columnCount = DEFAULT_COLUMN_COUNT;
            cellHeight = dp2Px(DEFAULT_CELL_HEIGHT_DP);
            sideCellWidth = dp2Px(DEFAULT_SIDE_CELL_WIDTH_DP);
            //TODO: change the header titles, still:
            //headerTitle = R.array.default_header_title;
            stickerColors = context.getResources().getStringArray(R.array.default_sticker_color);
            startTime = DEFAULT_START_TIME;
            headerHighlightColor = R.color.default_header_highlight_color;
        }


        /**
         * Sets the row count to the specified amount.
         * @param n Row count to adjust to.
         * @return This Builder.
         */
        public Builder setRowCount(int n) {
            this.rowCount = n;
            return this;
        }


        /**
         * Sets the column count to the specified amount.
         * @param n Column count to adjust to.
         * @return This Builder.
         */
        public Builder setColumnCount(int n) {
            this.columnCount = n;
            return this;
        }


        /**
         * Sets the cell height to the specified dp.
         * @param dp New cell height.
         * @return This Builder.
         */
        public Builder setCellHeight(int dp) {
            this.cellHeight = dp2Px(dp);
            return this;
        }


        /**
         * Sets the side cell width containing the times with the specified dp.
         * @param dp New side cell width.
         * @return This Builder.
         */
        public Builder setSideCellWidth(int dp) {
            this.sideCellWidth = dp2Px(dp);
            return this;
        }


        /**
         * Sets the array of header titles with the specified String array.
         * @param titles String array to set for the header titles.
         * @return This Builder.
         */
        public Builder setHeaderTitle(String[] titles) {
            this.headerTitle = titles;
            return this;
        }


        /**
         * Sets the sticker colors with the specified String array containing hex codes.
         * @param colors String array to set for generic sticker colors.
         * @return This Builder.
         */
        public Builder setStickerColors(String[] colors) {
            this.stickerColors = colors;
            return this;
        }


        /**
         * Sets the starting time of the uppermost row for this Builder.
         * @param t Time to start at.
         * @return This Builder.
         */
        public Builder setStartTime(int t) {
            this.startTime = t;
            return this;
        }


        /**
         * Sets the color of the headers in highlighted mode.
         * @param c Color resource to set the highlighted headers.
         * @return This Builder.
         */
        public Builder setHeaderHighlightColor(int c) {
            this.headerHighlightColor = c;
            return this;
        }


        /**
         * Creates a TimeTableView with the parameters given by this Builder.
         * @return TimeTableView with the Builder's layout parameters.
         */
        public TimeTableView build() {
            TimeTableView timetableView = new TimeTableView(context);
            timetableView.onCreateByBuilder(this);
            return timetableView;
        }
    }
}