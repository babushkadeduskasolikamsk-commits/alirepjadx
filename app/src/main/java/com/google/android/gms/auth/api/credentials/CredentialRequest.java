package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import sz.C21650d;

@SafeParcelable.Class
@Deprecated
/* loaded from: classes5.dex */
public final class CredentialRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CredentialRequest> CREATOR = new C21650d();

    /* renamed from: a */
    public final int f27934a;

    /* renamed from: b */
    public final boolean f27935b;

    /* renamed from: c */
    public final String[] f27936c;

    /* renamed from: d */
    public final CredentialPickerConfig f27937d;

    /* renamed from: e */
    public final CredentialPickerConfig f27938e;

    /* renamed from: f */
    public final boolean f27939f;

    /* renamed from: g */
    public final String f27940g;

    /* renamed from: h */
    public final String f27941h;

    /* renamed from: i */
    public final boolean f27942i;

    public CredentialRequest(int i11, boolean z11, String[] strArr, CredentialPickerConfig credentialPickerConfig, CredentialPickerConfig credentialPickerConfig2, boolean z12, String str, String str2, boolean z13) {
        this.f27934a = i11;
        this.f27935b = z11;
        this.f27936c = (String[]) AbstractC13910m.m49335l(strArr);
        this.f27937d = credentialPickerConfig == null ? new CredentialPickerConfig.C8895a().m33854a() : credentialPickerConfig;
        this.f27938e = credentialPickerConfig2 == null ? new CredentialPickerConfig.C8895a().m33854a() : credentialPickerConfig2;
        if (i11 < 3) {
            this.f27939f = true;
            this.f27940g = null;
            this.f27941h = null;
        } else {
            this.f27939f = z12;
            this.f27940g = str;
            this.f27941h = str2;
        }
        this.f27942i = z13;
    }

    /* renamed from: Q0 */
    public boolean m33855Q0() {
        return this.f27939f;
    }

    /* renamed from: Y0 */
    public boolean m33856Y0() {
        return this.f27935b;
    }

    /* renamed from: d0 */
    public String m33857d0() {
        return this.f27941h;
    }

    /* renamed from: i */
    public String[] m33858i() {
        return this.f27936c;
    }

    /* renamed from: k */
    public CredentialPickerConfig m33859k() {
        return this.f27938e;
    }

    /* renamed from: t */
    public CredentialPickerConfig m33860t() {
        return this.f27937d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49834c(parcel, 1, m33856Y0());
        AbstractC14106a.m49854w(parcel, 2, m33858i(), false);
        AbstractC14106a.m49851t(parcel, 3, m33860t(), i11, false);
        AbstractC14106a.m49851t(parcel, 4, m33859k(), i11, false);
        AbstractC14106a.m49834c(parcel, 5, m33855Q0());
        AbstractC14106a.m49853v(parcel, 6, m33861x0(), false);
        AbstractC14106a.m49853v(parcel, 7, m33857d0(), false);
        AbstractC14106a.m49834c(parcel, 8, this.f27942i);
        AbstractC14106a.m49844m(parcel, 1000, this.f27934a);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public String m33861x0() {
        return this.f27940g;
    }
}
