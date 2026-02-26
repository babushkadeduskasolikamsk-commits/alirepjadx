package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import p763xz.C23053a;
import p763xz.C23074v;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class SignInConfiguration extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new C23074v();

    /* renamed from: a */
    public final String f28090a;

    /* renamed from: b */
    public final GoogleSignInOptions f28091b;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        this.f28090a = AbstractC13910m.m49329f(str);
        this.f28091b = googleSignInOptions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f28090a.equals(signInConfiguration.f28090a)) {
            GoogleSignInOptions googleSignInOptions = this.f28091b;
            GoogleSignInOptions googleSignInOptions2 = signInConfiguration.f28091b;
            if (googleSignInOptions == null) {
                if (googleSignInOptions2 == null) {
                    return true;
                }
            } else if (googleSignInOptions.equals(googleSignInOptions2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return new C23053a().m73024a(this.f28090a).m73024a(this.f28091b).m73025b();
    }

    /* renamed from: i */
    public final GoogleSignInOptions m33969i() {
        return this.f28091b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, this.f28090a, false);
        AbstractC14106a.m49851t(parcel, 5, this.f28091b, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
