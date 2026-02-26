package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: classes5.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new C10882a();

    /* renamed from: a */
    public final Calendar f33335a;

    /* renamed from: b */
    public final int f33336b;

    /* renamed from: c */
    public final int f33337c;

    /* renamed from: d */
    public final int f33338d;

    /* renamed from: e */
    public final int f33339e;

    /* renamed from: f */
    public final long f33340f;

    /* renamed from: g */
    public String f33341g;

    /* renamed from: com.google.android.material.datepicker.Month$a */
    public class C10882a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.m38655b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i11) {
            return new Month[i11];
        }
    }

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM38757f = AbstractC10907t.m38757f(calendar);
        this.f33335a = calendarM38757f;
        this.f33336b = calendarM38757f.get(2);
        this.f33337c = calendarM38757f.get(1);
        this.f33338d = calendarM38757f.getMaximum(7);
        this.f33339e = calendarM38757f.getActualMaximum(5);
        this.f33340f = calendarM38757f.getTimeInMillis();
    }

    /* renamed from: b */
    public static Month m38655b(int i11, int i12) {
        Calendar calendarM38769r = AbstractC10907t.m38769r();
        calendarM38769r.set(1, i11);
        calendarM38769r.set(2, i12);
        return new Month(calendarM38769r);
    }

    /* renamed from: c */
    public static Month m38656c(long j11) {
        Calendar calendarM38769r = AbstractC10907t.m38769r();
        calendarM38769r.setTimeInMillis(j11);
        return new Month(calendarM38769r);
    }

    /* renamed from: e */
    public static Month m38657e() {
        return new Month(AbstractC10907t.m38767p());
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.f33335a.compareTo(month.f33335a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f33336b == month.f33336b && this.f33337c == month.f33337c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f33336b), Integer.valueOf(this.f33337c)});
    }

    /* renamed from: i */
    public int m38659i(int i11) {
        int i12 = this.f33335a.get(7);
        if (i11 <= 0) {
            i11 = this.f33335a.getFirstDayOfWeek();
        }
        int i13 = i12 - i11;
        return i13 < 0 ? i13 + this.f33338d : i13;
    }

    /* renamed from: j */
    public long m38660j(int i11) {
        Calendar calendarM38757f = AbstractC10907t.m38757f(this.f33335a);
        calendarM38757f.set(5, i11);
        return calendarM38757f.getTimeInMillis();
    }

    /* renamed from: k */
    public int m38661k(long j11) {
        Calendar calendarM38757f = AbstractC10907t.m38757f(this.f33335a);
        calendarM38757f.setTimeInMillis(j11);
        return calendarM38757f.get(5);
    }

    /* renamed from: l */
    public String m38662l() {
        if (this.f33341g == null) {
            this.f33341g = AbstractC10896i.m38714l(this.f33335a.getTimeInMillis());
        }
        return this.f33341g;
    }

    /* renamed from: m */
    public long m38663m() {
        return this.f33335a.getTimeInMillis();
    }

    /* renamed from: n */
    public Month m38664n(int i11) {
        Calendar calendarM38757f = AbstractC10907t.m38757f(this.f33335a);
        calendarM38757f.add(2, i11);
        return new Month(calendarM38757f);
    }

    /* renamed from: o */
    public int m38665o(Month month) {
        if (this.f33335a instanceof GregorianCalendar) {
            return ((month.f33337c - this.f33337c) * 12) + (month.f33336b - this.f33336b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f33337c);
        parcel.writeInt(this.f33336b);
    }
}
