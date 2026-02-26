package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public class Counter implements Parcelable {
    public static final Parcelable.Creator<Counter> CREATOR = new C12187a();

    /* renamed from: a */
    public final String f36673a;

    /* renamed from: b */
    public final AtomicLong f36674b;

    /* renamed from: com.google.firebase.perf.metrics.Counter$a */
    public class C12187a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Counter createFromParcel(Parcel parcel) {
            return new Counter(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Counter[] newArray(int i11) {
            return new Counter[i11];
        }
    }

    public /* synthetic */ Counter(Parcel parcel, C12187a c12187a) {
        this(parcel);
    }

    /* renamed from: a */
    public long m43807a() {
        return this.f36674b.get();
    }

    /* renamed from: b */
    public void m43808b(long j11) {
        this.f36674b.addAndGet(j11);
    }

    /* renamed from: c */
    public void m43809c(long j11) {
        this.f36674b.set(j11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.f36673a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f36673a);
        parcel.writeLong(this.f36674b.get());
    }

    public Counter(String str) {
        this.f36673a = str;
        this.f36674b = new AtomicLong(0L);
    }

    public Counter(Parcel parcel) {
        this.f36673a = parcel.readString();
        this.f36674b = new AtomicLong(parcel.readLong());
    }
}
