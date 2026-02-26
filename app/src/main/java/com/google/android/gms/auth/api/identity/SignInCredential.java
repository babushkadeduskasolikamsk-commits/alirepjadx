package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import tz.C21963j;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class SignInCredential extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInCredential> CREATOR = new C21963j();

    /* renamed from: a */
    public final String f28011a;

    /* renamed from: b */
    public final String f28012b;

    /* renamed from: c */
    public final String f28013c;

    /* renamed from: d */
    public final String f28014d;

    /* renamed from: e */
    public final Uri f28015e;

    /* renamed from: f */
    public final String f28016f;

    /* renamed from: g */
    public final String f28017g;

    /* renamed from: h */
    public final String f28018h;

    /* renamed from: i */
    public final PublicKeyCredential f28019i;

    public SignInCredential(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, PublicKeyCredential publicKeyCredential) {
        this.f28011a = AbstractC13910m.m49329f(str);
        this.f28012b = str2;
        this.f28013c = str3;
        this.f28014d = str4;
        this.f28015e = uri;
        this.f28016f = str5;
        this.f28017g = str6;
        this.f28018h = str7;
        this.f28019i = publicKeyCredential;
    }

    /* renamed from: Q0 */
    public String m33917Q0() {
        return this.f28016f;
    }

    /* renamed from: Y0 */
    public Uri m33918Y0() {
        return this.f28015e;
    }

    /* renamed from: d0 */
    public String m33919d0() {
        return this.f28017g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return AbstractC13904k.m49313a(this.f28011a, signInCredential.f28011a) && AbstractC13904k.m49313a(this.f28012b, signInCredential.f28012b) && AbstractC13904k.m49313a(this.f28013c, signInCredential.f28013c) && AbstractC13904k.m49313a(this.f28014d, signInCredential.f28014d) && AbstractC13904k.m49313a(this.f28015e, signInCredential.f28015e) && AbstractC13904k.m49313a(this.f28016f, signInCredential.f28016f) && AbstractC13904k.m49313a(this.f28017g, signInCredential.f28017g) && AbstractC13904k.m49313a(this.f28018h, signInCredential.f28018h) && AbstractC13904k.m49313a(this.f28019i, signInCredential.f28019i);
    }

    public String getPhoneNumber() {
        return this.f28018h;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28011a, this.f28012b, this.f28013c, this.f28014d, this.f28015e, this.f28016f, this.f28017g, this.f28018h, this.f28019i);
    }

    /* renamed from: i */
    public String m33920i() {
        return this.f28012b;
    }

    /* renamed from: k */
    public String m33921k() {
        return this.f28014d;
    }

    /* renamed from: t */
    public String m33922t() {
        return this.f28013c;
    }

    /* renamed from: u1 */
    public PublicKeyCredential m33923u1() {
        return this.f28019i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, m33924x0(), false);
        AbstractC14106a.m49853v(parcel, 2, m33920i(), false);
        AbstractC14106a.m49853v(parcel, 3, m33922t(), false);
        AbstractC14106a.m49853v(parcel, 4, m33921k(), false);
        AbstractC14106a.m49851t(parcel, 5, m33918Y0(), i11, false);
        AbstractC14106a.m49853v(parcel, 6, m33917Q0(), false);
        AbstractC14106a.m49853v(parcel, 7, m33919d0(), false);
        AbstractC14106a.m49853v(parcel, 8, getPhoneNumber(), false);
        AbstractC14106a.m49851t(parcel, 9, m33923u1(), i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public String m33924x0() {
        return this.f28011a;
    }
}
