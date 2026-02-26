package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.AbstractC1609d;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.Arrays;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new C10857a();

    /* renamed from: a */
    public final Month f33236a;

    /* renamed from: b */
    public final Month f33237b;

    /* renamed from: c */
    public final DateValidator f33238c;

    /* renamed from: d */
    public Month f33239d;

    /* renamed from: e */
    public final int f33240e;

    /* renamed from: f */
    public final int f33241f;

    /* renamed from: g */
    public final int f33242g;

    public interface DateValidator extends Parcelable {
        /* renamed from: v0 */
        boolean mo38569v0(long j11);
    }

    /* renamed from: com.google.android.material.datepicker.CalendarConstraints$a */
    public class C10857a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i11) {
            return new CalendarConstraints[i11];
        }
    }

    /* renamed from: com.google.android.material.datepicker.CalendarConstraints$b */
    public static final class C10858b {

        /* renamed from: f */
        public static final long f33243f = AbstractC10907t.m38752a(Month.m38655b(SecExceptionCode.SEC_ERROR_AVMP, 0).f33340f);

        /* renamed from: g */
        public static final long f33244g = AbstractC10907t.m38752a(Month.m38655b(2100, 11).f33340f);

        /* renamed from: a */
        public long f33245a;

        /* renamed from: b */
        public long f33246b;

        /* renamed from: c */
        public Long f33247c;

        /* renamed from: d */
        public int f33248d;

        /* renamed from: e */
        public DateValidator f33249e;

        public C10858b(CalendarConstraints calendarConstraints) {
            this.f33245a = f33243f;
            this.f33246b = f33244g;
            this.f33249e = DateValidatorPointForward.m38590a(Long.MIN_VALUE);
            this.f33245a = calendarConstraints.f33236a.f33340f;
            this.f33246b = calendarConstraints.f33237b.f33340f;
            this.f33247c = Long.valueOf(calendarConstraints.f33239d.f33340f);
            this.f33248d = calendarConstraints.f33240e;
            this.f33249e = calendarConstraints.f33238c;
        }

        /* renamed from: a */
        public CalendarConstraints m38572a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f33249e);
            Month monthM38656c = Month.m38656c(this.f33245a);
            Month monthM38656c2 = Month.m38656c(this.f33246b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l11 = this.f33247c;
            return new CalendarConstraints(monthM38656c, monthM38656c2, dateValidator, l11 == null ? null : Month.m38656c(l11.longValue()), this.f33248d, null);
        }

        /* renamed from: b */
        public C10858b m38573b(long j11) {
            this.f33247c = Long.valueOf(j11);
            return this;
        }
    }

    public /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i11, C10857a c10857a) {
        this(month, month2, dateValidator, month3, i11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f33236a.equals(calendarConstraints.f33236a) && this.f33237b.equals(calendarConstraints.f33237b) && AbstractC1609d.m7151a(this.f33239d, calendarConstraints.f33239d) && this.f33240e == calendarConstraints.f33240e && this.f33238c.equals(calendarConstraints.f33238c);
    }

    /* renamed from: f */
    public Month m38560f(Month month) {
        return month.compareTo(this.f33236a) < 0 ? this.f33236a : month.compareTo(this.f33237b) > 0 ? this.f33237b : month;
    }

    /* renamed from: g */
    public DateValidator m38561g() {
        return this.f33238c;
    }

    /* renamed from: h */
    public Month m38562h() {
        return this.f33237b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f33236a, this.f33237b, this.f33239d, Integer.valueOf(this.f33240e), this.f33238c});
    }

    /* renamed from: i */
    public int m38563i() {
        return this.f33240e;
    }

    /* renamed from: j */
    public int m38564j() {
        return this.f33242g;
    }

    /* renamed from: k */
    public Month m38565k() {
        return this.f33239d;
    }

    /* renamed from: l */
    public Month m38566l() {
        return this.f33236a;
    }

    /* renamed from: m */
    public int m38567m() {
        return this.f33241f;
    }

    /* renamed from: n */
    public boolean m38568n(long j11) {
        if (this.f33236a.m38660j(1) > j11) {
            return false;
        }
        Month month = this.f33237b;
        return j11 <= month.m38660j(month.f33339e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f33236a, 0);
        parcel.writeParcelable(this.f33237b, 0);
        parcel.writeParcelable(this.f33239d, 0);
        parcel.writeParcelable(this.f33238c, 0);
        parcel.writeInt(this.f33240e);
    }

    public CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i11) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f33236a = month;
        this.f33237b = month2;
        this.f33239d = month3;
        this.f33240e = i11;
        this.f33238c = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i11 < 0 || i11 > AbstractC10907t.m38769r().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f33242g = month.m38665o(month2) + 1;
        this.f33241f = (month2.f33337c - month.f33337c) + 1;
    }
}
