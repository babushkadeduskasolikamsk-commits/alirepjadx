package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import sz.C21649c;

@SafeParcelable.Class
@Deprecated
/* loaded from: classes5.dex */
public final class CredentialPickerConfig extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<CredentialPickerConfig> CREATOR = new C21649c();

    /* renamed from: a */
    public final int f27927a;

    /* renamed from: b */
    public final boolean f27928b;

    /* renamed from: c */
    public final boolean f27929c;

    /* renamed from: d */
    public final int f27930d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Prompt {
    }

    /* renamed from: com.google.android.gms.auth.api.credentials.CredentialPickerConfig$a */
    public static class C8895a {

        /* renamed from: a */
        public boolean f27931a = false;

        /* renamed from: b */
        public boolean f27932b = true;

        /* renamed from: c */
        public int f27933c = 1;

        /* renamed from: a */
        public CredentialPickerConfig m33854a() {
            return new CredentialPickerConfig(2, this.f27931a, this.f27932b, false, this.f27933c);
        }
    }

    public CredentialPickerConfig(int i11, boolean z11, boolean z12, boolean z13, int i12) {
        this.f27927a = i11;
        this.f27928b = z11;
        this.f27929c = z12;
        if (i11 < 2) {
            this.f27930d = true == z13 ? 3 : 1;
        } else {
            this.f27930d = i12;
        }
    }

    /* renamed from: i */
    public boolean m33851i() {
        return this.f27930d == 3;
    }

    /* renamed from: k */
    public boolean m33852k() {
        return this.f27928b;
    }

    /* renamed from: t */
    public boolean m33853t() {
        return this.f27929c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49834c(parcel, 1, m33852k());
        AbstractC14106a.m49834c(parcel, 2, m33853t());
        AbstractC14106a.m49834c(parcel, 3, m33851i());
        AbstractC14106a.m49844m(parcel, 4, this.f27930d);
        AbstractC14106a.m49844m(parcel, 1000, this.f27927a);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
