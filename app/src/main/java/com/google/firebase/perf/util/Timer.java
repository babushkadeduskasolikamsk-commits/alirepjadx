package com.google.firebase.perf.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class Timer implements Parcelable {
    public static final Parcelable.Creator<Timer> CREATOR = new C12197a();

    /* renamed from: a */
    public long f36694a;

    /* renamed from: b */
    public long f36695b;

    /* renamed from: com.google.firebase.perf.util.Timer$a */
    public class C12197a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Timer createFromParcel(Parcel parcel) {
            return new Timer(parcel, (C12197a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Timer[] newArray(int i11) {
            return new Timer[i11];
        }
    }

    public /* synthetic */ Timer(Parcel parcel, C12197a c12197a) {
        this(parcel);
    }

    /* renamed from: a */
    public static long m43857a() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }

    /* renamed from: f */
    public static Timer m43858f(long j11) {
        long micros = TimeUnit.MILLISECONDS.toMicros(j11);
        return new Timer(m43859h() + (micros - m43857a()), micros);
    }

    /* renamed from: h */
    public static long m43859h() {
        return TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
    }

    /* renamed from: b */
    public long m43860b() {
        return this.f36694a + m43861c();
    }

    /* renamed from: c */
    public long m43861c() {
        return m43862d(new Timer());
    }

    /* renamed from: d */
    public long m43862d(Timer timer) {
        return timer.f36695b - this.f36695b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public long m43863e() {
        return this.f36694a;
    }

    /* renamed from: g */
    public void m43864g() {
        this.f36694a = m43859h();
        this.f36695b = m43857a();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.f36694a);
        parcel.writeLong(this.f36695b);
    }

    public Timer() {
        this(m43859h(), m43857a());
    }

    public Timer(long j11, long j12) {
        this.f36694a = j11;
        this.f36695b = j12;
    }

    public Timer(Parcel parcel) {
        this(parcel.readLong(), parcel.readLong());
    }
}
