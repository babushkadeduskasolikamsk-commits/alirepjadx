package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.fido.AbstractC9142i;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Arrays;
import s00.C21353n;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class TokenBinding extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TokenBinding> CREATOR = new C21353n();

    /* renamed from: c */
    public static final TokenBinding f28489c = new TokenBinding(TokenBindingStatus.SUPPORTED.toString(), null);

    /* renamed from: d */
    public static final TokenBinding f28490d = new TokenBinding(TokenBindingStatus.NOT_SUPPORTED.toString(), null);

    /* renamed from: a */
    public final TokenBindingStatus f28491a;

    /* renamed from: b */
    public final String f28492b;

    public enum TokenBindingStatus implements Parcelable {
        PRESENT("present"),
        SUPPORTED("supported"),
        NOT_SUPPORTED("not-supported");


        @NonNull
        public static final Parcelable.Creator<TokenBindingStatus> CREATOR = new C8950e();

        @NonNull
        private final String zzb;

        TokenBindingStatus(@NonNull String str) {
            this.zzb = str;
        }

        @NonNull
        public static TokenBindingStatus fromString(@NonNull String str) throws UnsupportedTokenBindingStatusException {
            for (TokenBindingStatus tokenBindingStatus : values()) {
                if (str.equals(tokenBindingStatus.zzb)) {
                    return tokenBindingStatus;
                }
            }
            throw new UnsupportedTokenBindingStatusException(str);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.zzb;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i11) {
            parcel.writeString(this.zzb);
        }
    }

    public static class UnsupportedTokenBindingStatusException extends Exception {
        public UnsupportedTokenBindingStatusException(@NonNull String str) {
            super(String.format("TokenBindingStatus %s not supported", str));
        }
    }

    public TokenBinding(String str, String str2) {
        AbstractC13910m.m49335l(str);
        try {
            this.f28491a = TokenBindingStatus.fromString(str);
            this.f28492b = str2;
        } catch (UnsupportedTokenBindingStatusException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TokenBinding)) {
            return false;
        }
        TokenBinding tokenBinding = (TokenBinding) obj;
        return AbstractC9142i.m34644a(this.f28491a, tokenBinding.f28491a) && AbstractC9142i.m34644a(this.f28492b, tokenBinding.f28492b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f28491a, this.f28492b});
    }

    /* renamed from: i */
    public String m34292i() {
        return this.f28492b;
    }

    /* renamed from: k */
    public String m34293k() {
        return this.f28491a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, m34293k(), false);
        AbstractC14106a.m49853v(parcel, 3, m34292i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
