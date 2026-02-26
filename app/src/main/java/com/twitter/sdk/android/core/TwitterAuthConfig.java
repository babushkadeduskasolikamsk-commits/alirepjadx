package com.twitter.sdk.android.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.wireless.security.SecExceptionCode;

/* loaded from: classes5.dex */
public class TwitterAuthConfig implements Parcelable {
    public static final Parcelable.Creator<TwitterAuthConfig> CREATOR = new C13011a();

    /* renamed from: a */
    public final String f38591a;

    /* renamed from: b */
    public final String f38592b;

    /* renamed from: com.twitter.sdk.android.core.TwitterAuthConfig$a */
    public static class C13011a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TwitterAuthConfig createFromParcel(Parcel parcel) {
            return new TwitterAuthConfig(parcel, (C13011a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TwitterAuthConfig[] newArray(int i11) {
            return new TwitterAuthConfig[i11];
        }
    }

    public /* synthetic */ TwitterAuthConfig(Parcel parcel, C13011a c13011a) {
        this(parcel);
    }

    /* renamed from: d */
    public static String m46652d(String str) {
        if (str != null) {
            return str.trim();
        }
        return null;
    }

    /* renamed from: a */
    public String m46653a() {
        return this.f38591a;
    }

    /* renamed from: b */
    public String m46654b() {
        return this.f38592b;
    }

    /* renamed from: c */
    public int m46655c() {
        return SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f38591a);
        parcel.writeString(this.f38592b);
    }

    public TwitterAuthConfig(String str, String str2) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("TwitterAuthConfig must not be created with null consumer key or secret.");
        }
        this.f38591a = m46652d(str);
        this.f38592b = m46652d(str2);
    }

    public TwitterAuthConfig(Parcel parcel) {
        this.f38591a = parcel.readString();
        this.f38592b = parcel.readString();
    }
}
