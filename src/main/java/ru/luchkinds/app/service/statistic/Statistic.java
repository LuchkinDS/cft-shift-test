package ru.luchkinds.app.service.statistic;

public abstract class Statistic<T> {

    protected long count = 0;

    public final void accept(T value) {
        count++;
        update(value);
    }

    protected abstract void update(T value);

    public long getCount() {
        return count;
    }

    public abstract String fullReport();
}