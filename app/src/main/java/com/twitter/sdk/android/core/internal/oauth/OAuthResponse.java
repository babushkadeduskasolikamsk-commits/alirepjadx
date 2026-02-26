package com.twitter.sdk.android.core.internal.oauth;

import android.os.Parcel;
import android.os.Parcelable;
import com.twitter.sdk.android.core.TwitterAuthToken;

/* loaded from: classes5.dex */
public class OAuthResponse implements Parcelable {
    public static final Parcelable.Creator<OAuthResponse> CREATOR = new C13036a();

    /* renamed from: a */
    public final TwitterAuthToken f38652a;

    /* renamed from: b */
    public final String f38653b;

    /* renamed from: c */
    public final long f38654c;

    /* renamed from: com.twitter.sdk.android.core.internal.oauth.OAuthResponse$a */
    public static class C13036a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OAuthResponse createFromParcel(Parcel parcel) {
            return new OAuthResponse(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OAuthResponse[] newArray(int i11) {
            return new OAuthResponse[i11];
        }
    }

    public /* synthetic */ OAuthResponse(Parcel parcel, C13036a c13036a) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "authToken=" + this.f38652a + ",userName=" + this.f38653b + ",userId=" + this.f38654c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f38652a, i11);
        parcel.writeString(this.f38653b);
        parcel.writeLong(this.f38654c);
    }

    public OAuthResponse(TwitterAuthToken twitterAuthToken, String str, long j11) {
        this.f38652a = twitterAuthToken;
        this.f38653b = str;
        this.f38654c = j11;
    }

    public OAuthResponse(Parcel parcel) {
        this.f38652a = (TwitterAuthToken) parcel.readParcelable(TwitterAuthToken.class.getClassLoader());
        this.f38653b = parcel.readString();
        this.f38654c = parcel.readLong();
    }
}
