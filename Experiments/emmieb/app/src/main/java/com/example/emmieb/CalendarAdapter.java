package com.example.emmieb;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author emmie
 *
 * Experiment for the interactive events calendar to be used in the CyHealth
 * app. Consists of a larger set of data, but only displays some of the data
 * at a time.
 *
 */
public class CalendarAdapter extends RecyclerView.Adapter<CalendarViewHolder> {

    /**
     * ArrayList containing all days of the month; for use with CalendarViewHolder.
     */
    private final ArrayList<LocalDate> days;
    private final OnItemListener onItemListener;

    /**
     *
     * @author emmieb
     *
     * Constructor for a CalendarAdapter
     * @param days       ArrayList of Strings of the day of the month
     * @param onItemListener    Receiver for item events
     */
    public CalendarAdapter(ArrayList<LocalDate> days, OnItemListener onItemListener)    {
        this.days = days;
        this.onItemListener = onItemListener;
    }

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
            layoutParams.height = (int) parent.getHeight();

        return new CalendarViewHolder(view, onItemListener, days);
    }

    /**
     *
     * @author emmieb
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
     * @author emmieb
     *
     * Returns the size of the days LocalDate ArrayList
     *
     * @return number of days in the currently displayed month
     */
    @Override
    public int getItemCount() {
        return days.size();
    }

    public interface OnItemListener {
        void onItemClick(int position, LocalDate date);
    }
}