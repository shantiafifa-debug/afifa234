package crms;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class ExpirableItem extends AidItem {
    protected LocalDate expiryDate;

    public ExpirableItem(String id, String name, int quantity, int priorityLevel, LocalDate expiryDate) {
        super(id, name, quantity, priorityLevel);
        this.expiryDate = expiryDate;
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(expiryDate);
    }

    public long getRemainingDays() {
        if (isExpired()) return 0;
        return ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
    }

    @Override
    public String getInfo() {
        return "ID: " + id + ", الاسم: " + name + ", الكمية: " + quantity + ", تاريخ الانتهاء: " + expiryDate;
    }
}