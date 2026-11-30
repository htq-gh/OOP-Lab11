import exceptions.*;

public class TimeSpan {

    private int hours;
    private int minutes;

    public TimeSpan() {
        this.hours = this.minutes = 0;
    }

    public TimeSpan(int minutes) {
        if (minutes < 0)
            throw new IllegalInputTimeSpanException("Time span can't be created: the argument can't be negative.");

        this.hours = minutes / 60;
        this.minutes = minutes % 60;
    }

    public TimeSpan(int hours, int minutes) {
        if (hours < 0 || minutes < 0)
            throw new IllegalInputTimeSpanException("Time span can't be created: the arguments can't be negative.");

        this.hours = hours + minutes / 60;
        this.minutes = minutes % 60;
    }

    public TimeSpan(TimeSpan span) {
        this.hours = span.hours;
        this.minutes = span.minutes;
    }

    public String getTime() {
        return "Time: " + hours + ":" + minutes;
    }

    public String getHours() {
        return "Hours: " + hours;
    }

    public String getMinutes() {
        return "Minutes: " + minutes;
    }

    public void add(int minutes) {
        if (minutes <= 0)
            throw new IllegalInputTimeSpanException("Nothing changed.");
        else {
            this.minutes += minutes;
            this.hours += this.minutes / 60;
            this.minutes %= 60;
        }
    }

    public void add(int hours, int minutes) {
        if (hours < 0 || minutes < 0 || minutes > 59)
            throw new IllegalInputTimeSpanException("The action can't be done: the arguments can't be negative.");
        else if (hours * 60 + minutes == 0)
            throw new IllegalInputTimeSpanException("Nothing changed.");
        else {
            minutes += hours * 60;
            this.minutes += this.hours * 60 + minutes;
            this.hours = this.minutes / 60;
            this.minutes %= 60;
        }
    }

    public void add(TimeSpan span) {
        if (span.hours == 0 && span.minutes == 0)
            throw new IllegalInputTimeSpanException("Nothing changed.");
        else {
            this.minutes += span.minutes;
            this.hours += span.hours + this.minutes / 60;
            this.minutes %= 60;
        }
    }

    public void subtract(int minutes) {
        if (minutes < 0)
            throw new IllegalInputTimeSpanException("The action can't be done: the argument can't be negative.");
        else if (minutes == 0 || minutes > this.hours * 60 + this.minutes)
            throw new NegativeTimeSpanException("Nothing changed.");
        else {
            this.minutes += this.hours * 60 - minutes;
            this.hours = this.minutes / 60;
            this.minutes %= 60;
        }
    }

    public void subtract(int hours, int minutes) {
        if (hours < 0 || minutes < 0 || minutes > 59)
            throw new IllegalInputTimeSpanException("The action can't be done: the arguments can't be negative.");
        else if (hours * 60 + minutes > this.hours * 60 + this.minutes)
            throw new NegativeTimeSpanException("Nothing changed.");
        else {
            minutes += hours * 60;
            this.minutes += this.hours * 60 - minutes;
            this.hours = this.minutes / 60;
            this.minutes %= 60;
        }
    }

    public void subtract(TimeSpan span) {
        if (span.hours * 60 + span.minutes > this.hours * 60 + this.minutes)
            throw new NegativeTimeSpanException("Nothing changed.");
        else {
            int minutes = span.hours * 60 + span.minutes;
            this.minutes += this.hours * 60 - minutes;
            this.hours = this.minutes / 60;
            this.minutes %= 60;
        }
    }

    public double getTotalHours() {
        return (this.hours * 60 + this.minutes) / 60.0;
    }

    public int getTotalMinutes() {
        return this.hours * 60 + this.minutes;
    }

    public void scale(int factor) {
        if (factor < 0)
            throw new IllegalScaleFactorException("Time span can't be scaled: the argument can't be negative.");

        this.minutes += this.hours * 60;
        this.minutes *= factor;
        this.hours = this.minutes / 60;
        this.minutes %= 60;
    }
}