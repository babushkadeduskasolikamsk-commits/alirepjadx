package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.List;
import tz.C21955b;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class AuthorizationResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationResult> CREATOR = new C21955b();

    /* renamed from: a */
    public final String f27961a;

    /* renamed from: b */
    public final String f27962b;

    /* renamed from: c */
    public final String f27963c;

    /* renamed from: d */
    public final List f27964d;

    /* renamed from: e */
    public final GoogleSignInAccount f27965e;

    /* renamed from: f */
    public final PendingIntent f27966f;

    public AuthorizationResult(String str, String str2, String str3, List list, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent) {
        this.f27961a = str;
        this.f27962b = str2;
        this.f27963c = str3;
        this.f27964d = (List) AbstractC13910m.m49335l(list);
        this.f27966f = pendingIntent;
        this.f27965e = googleSignInAccount;
    }

    /* renamed from: d0 */
    public String m33876d0() {
        return this.f27961a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationResult)) {
            return false;
        }
        AuthorizationResult authorizationResult = (AuthorizationResult) obj;
        return AbstractC13904k.m49313a(this.f27961a, authorizationResult.f27961a) && AbstractC13904k.m49313a(this.f27962b, authorizationResult.f27962b) && AbstractC13904k.m49313a(this.f27963c, authorizationResult.f27963c) && AbstractC13904k.m49313a(this.f27964d, authorizationResult.f27964d) && AbstractC13904k.m49313a(this.f27966f, authorizationResult.f27966f) && AbstractC13904k.m49313a(this.f27965e, authorizationResult.f27965e);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f27961a, this.f27962b, this.f27963c, this.f27964d, this.f27966f, this.f27965e);
    }

    /* renamed from: i */
    public String m33877i() {
        return this.f27962b;
    }

    /* renamed from: k */
    public List m33878k() {
        return this.f27964d;
    }

    /* renamed from: t */
    public PendingIntent m33879t() {
        return this.f27966f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, m33876d0(), false);
        AbstractC14106a.m49853v(parcel, 2, m33877i(), false);
        AbstractC14106a.m49853v(parcel, 3, this.f27963c, false);
        AbstractC14106a.m49855x(parcel, 4, m33878k(), false);
        AbstractC14106a.m49851t(parcel, 5, m33880x0(), i11, false);
        AbstractC14106a.m49851t(parcel, 6, m33879t(), i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public GoogleSignInAccount m33880x0() {
        return this.f27965e;
    }
}
