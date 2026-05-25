package com.example.cyhealthfrontend.calendar;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.utils.CalendarUtils;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Em Bradley-DeHaan
 */
/**
 * Adapter for a RecyclerView of Calendar data. Manipulates dates displayed by
 * either month or week.
 *
 */
public class CalendarAdapter extends RecyclerView.Adapter<CalendarViewHolder> {
    /**
     * ArrayList containing dates for this CalendarAdapter.
     */
    private final ArrayList<LocalDate> days;
    /**
     * Item click event listener for this CalendarAdapter.
     */
    private final OnItemListener onItemListener;

    /**
     *
     * @author Em Bradley-DeHaan
     *
     * Constructor for a CalendarAdapter
     *
     * @param days              ArrayList of Strings of the day of the month
     * @param onItemListener    Receiver for item events
     */
    public CalendarAdapter(ArrayList<LocalDate> days, OnItemListener onItemListener)    {
        this.days = days;
        this.onItemListener = onItemListener;
    }

    /**
     * @author Em Bradley-DeHaan
     *
     * Generates a Calendar based on the view type to be displayed. Will display either
     * a monthly or weekly calendar Recycler View.
     *
     * @param parent            The ViewGroup into which the new View will be added after it is bound to
     *                          an adapter position.
     * @param viewType          The view type of the new View.
     *
     * @return new ViewHolder
     */
    @NonNull
    @Override
    public CalendarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.calendar_cell, parent, false);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        // month view
        if (days.size() > 15)
            layoutParams.height = (int) (parent.getHeight() * 0.166666666);
        // week view
        else
            layoutParams.height = parent.getHeight();

        return new CalendarViewHolder(view, onItemListener, days);
    }

    /**
     *
     * @author Em Bradley-DeHaan
     *
     * Highlights the current day of month to be light gray
     *
     * @param holder The ViewHolder which should be updated to represent the contents of the
     *        item at the given position in the data set.
     * @param position The position of the item within the adapter's data set.
     */
    @Override
    public void onBindViewHolder(@NonNull CalendarViewHolder holder, int position) {
        final LocalDate date = days.get(position);

        if (date == null) {
            holder.dayOfMonth.setText("");
            return;
        }

        holder.dayOfMonth.setText(String.valueOf(date.getDayOfMonth()));

        if (date.equals(CalendarUtils.selectedDate))
            holder.parentView.setBackgroundColor(Color.LTGRAY);

        if (date.getMonth().equals(CalendarUtils.selectedDate.getMonth()))
            holder.dayOfMonth.setTextColor(Color.BLACK);
        else
            holder.dayOfMonth.setTextColor(Color.LTGRAY);
    }

    /**
     *
     * @author Em Bradley-DeHaan
     *
     * Returns the size of the days LocalDate ArrayList
     *
     * @return number of days in the currently displayed month
     */
    @Override
    public int getItemCount() {
        return days.size();
    }

    /**
     * @author Em Bradley-DeHaan
     *
     * Interface of an Item Listener. This interface listens to item click
     * events and will react accordingly.
     */
    public interface OnItemListener {
        void onItemClick(int position, LocalDate date);
    }
}