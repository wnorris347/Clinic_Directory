package com.example.cyhealthfrontend.calendar;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cyhealthfrontend.R;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Em Bradley-DeHaan
 */
/**
 * RecyclerView ViewHolder for Calendar data. Displays Calendar data for either the
 * monthly or weekly Calendar views.
 *
 */
public class CalendarViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    /**
     * TextView displaying the date for this CalendarViewHolder.
     */
    public final TextView dayOfMonth;
    /**
     * Parent View to display dates for this CalendarViewHolder.
     */
    public final View parentView;
    /**
     * ArrayList of dates to display for this CalendarViewHolder.
     */
    private final ArrayList<LocalDate> days;
    /**
     * Item click event listener of the CalendarAdapter.
     */
    private final CalendarAdapter.OnItemListener onItemListener;

    /**
     * @author Em Bradley-DeHaan
     *
     * Constructor for a CalendarViewHolder
     *
     * @param itemView                  View for calendar cells
     * @param onItemListener            Listener for item click events
     * @param days                      ArrayList of dates to be displayed
     */
    public CalendarViewHolder(@NonNull View itemView, CalendarAdapter.OnItemListener onItemListener, ArrayList<LocalDate> days) {
        super(itemView);
        dayOfMonth = itemView.findViewById(R.id.cellDayText);
        parentView = itemView.findViewById(R.id.parentView);
        this.onItemListener = onItemListener;
        itemView.setOnClickListener(this);
        this.days = days;
    }

    /**
     * @author Em Bradley-DeHaan
     *
     * Handles a click event of an item within the CalendarViewHolder.
     *
     * @param view                      The view that was clicked.
     */
    @Override
    public void onClick(View view) {
        onItemListener.onItemClick(getAdapterPosition(), days.get(getAdapterPosition()));
    }
}