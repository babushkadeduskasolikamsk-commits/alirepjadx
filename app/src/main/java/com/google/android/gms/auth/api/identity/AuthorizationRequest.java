package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.List;
import tz.C21954a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class AuthorizationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new C21954a();

    /* renamed from: a */
    public final List f27953a;

    /* renamed from: b */
    public final String f27954b;

    /* renamed from: c */
    public final boolean f27955c;

    /* renamed from: d */
    public final boolean f27956d;

    /* renamed from: e */
    public final Account f27957e;

    /* renamed from: f */
    public final String f27958f;

    /* renamed from: g */
    public final String f27959g;

    /* renamed from: h */
    public final boolean f27960h;

    public AuthorizationRequest(List list, String str, boolean z11, boolean z12, Account account, String str2, String str3, boolean z13) {
        boolean z14 = false;
        if (list != null && !list.isEmpty()) {
            z14 = true;
        }
        AbstractC13910m.m49325b(z14, "requestedScopes cannot be null or empty");
        this.f27953a = list;
        this.f27954b = str;
        this.f27955c = z11;
        this.f27956d = z12;
        this.f27957e = account;
        this.f27958f = str2;
        this.f27959g = str3;
        this.f27960h = z13;
    }

    /* renamed from: Q0 */
    public boolean m33870Q0() {
        return this.f27955c;
    }

    /* renamed from: d0 */
    public String m33871d0() {
        return this.f27954b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        return this.f27953a.size() == authorizationRequest.f27953a.size() && this.f27953a.containsAll(authorizationRequest.f27953a) && this.f27955c == authorizationRequest.f27955c && this.f27960h == authorizationRequest.f27960h && this.f27956d == authorizationRequest.f27956d && AbstractC13904k.m49313a(this.f27954b, authorizationRequest.f27954b) && AbstractC13904k.m49313a(this.f27957e, authorizationRequest.f27957e) && AbstractC13904k.m49313a(this.f27958f, authorizationRequest.f27958f) && AbstractC13904k.m49313a(this.f27959g, authorizationRequest.f27959g);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f27953a, this.f27954b, Boolean.valueOf(this.f27955c), Boolean.valueOf(this.f27960h), Boolean.valueOf(this.f27956d), this.f27957e, this.f27958f, this.f27959g);
    }

    /* renamed from: i */
    public Account m33872i() {
        return this.f27957e;
    }

    /* renamed from: k */
    public String m33873k() {
        return this.f27958f;
    }

    /* renamed from: t */
    public List m33874t() {
        return this.f27953a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, m33874t(), false);
        AbstractC14106a.m49853v(parcel, 2, m33871d0(), false);
        AbstractC14106a.m49834c(parcel, 3, m33870Q0());
        AbstractC14106a.m49834c(parcel, 4, this.f27956d);
        AbstractC14106a.m49851t(parcel, 5, m33872i(), i11, false);
        AbstractC14106a.m49853v(parcel, 6, m33873k(), false);
        AbstractC14106a.m49853v(parcel, 7, this.f27959g, false);
        AbstractC14106a.m49834c(parcel, 8, m33875x0());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public boolean m33875x0() {
        return this.f27960h;
    }
}
