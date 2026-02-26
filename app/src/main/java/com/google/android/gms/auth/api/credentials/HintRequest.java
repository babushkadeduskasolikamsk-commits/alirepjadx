package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import sz.C21651e;

@SafeParcelable.Class
@Deprecated
/* loaded from: classes5.dex */
public final class HintRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<HintRequest> CREATOR = new C21651e();

    /* renamed from: a */
    public final int f27943a;

    /* renamed from: b */
    public final CredentialPickerConfig f27944b;

    /* renamed from: c */
    public final boolean f27945c;

    /* renamed from: d */
    public final boolean f27946d;

    /* renamed from: e */
    public final String[] f27947e;

    /* renamed from: f */
    public final boolean f27948f;

    /* renamed from: g */
    public final String f27949g;

    /* renamed from: h */
    public final String f27950h;

    public HintRequest(int i11, CredentialPickerConfig credentialPickerConfig, boolean z11, boolean z12, String[] strArr, boolean z13, String str, String str2) {
        this.f27943a = i11;
        this.f27944b = (CredentialPickerConfig) AbstractC13910m.m49335l(credentialPickerConfig);
        this.f27945c = z11;
        this.f27946d = z12;
        this.f27947e = (String[]) AbstractC13910m.m49335l(strArr);
        if (i11 < 2) {
            this.f27948f = true;
            this.f27949g = null;
            this.f27950h = null;
        } else {
            this.f27948f = z13;
            this.f27949g = str;
            this.f27950h = str2;
        }
    }

    /* renamed from: Q0 */
    public boolean m33862Q0() {
        return this.f27948f;
    }

    /* renamed from: d0 */
    public String m33863d0() {
        return this.f27949g;
    }

    /* renamed from: i */
    public String[] m33864i() {
        return this.f27947e;
    }

    /* renamed from: k */
    public CredentialPickerConfig m33865k() {
        return this.f27944b;
    }

    /* renamed from: t */
    public String m33866t() {
        return this.f27950h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, m33865k(), i11, false);
        AbstractC14106a.m49834c(parcel, 2, m33867x0());
        AbstractC14106a.m49834c(parcel, 3, this.f27946d);
        AbstractC14106a.m49854w(parcel, 4, m33864i(), false);
        AbstractC14106a.m49834c(parcel, 5, m33862Q0());
        AbstractC14106a.m49853v(parcel, 6, m33863d0(), false);
        AbstractC14106a.m49853v(parcel, 7, m33866t(), false);
        AbstractC14106a.m49844m(parcel, 1000, this.f27943a);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public boolean m33867x0() {
        return this.f27945c;
    }
}
