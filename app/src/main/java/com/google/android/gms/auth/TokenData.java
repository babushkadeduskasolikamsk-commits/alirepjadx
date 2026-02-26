package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.List;
import p501pz.C20313k;

@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes5.dex */
public class TokenData extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<TokenData> CREATOR = new C20313k();

    /* renamed from: a */
    public final int f27880a;

    /* renamed from: b */
    public final String f27881b;

    /* renamed from: c */
    public final Long f27882c;

    /* renamed from: d */
    public final boolean f27883d;

    /* renamed from: e */
    public final boolean f27884e;

    /* renamed from: f */
    public final List f27885f;

    /* renamed from: g */
    public final String f27886g;

    public TokenData(int i11, String str, Long l11, boolean z11, boolean z12, List list, String str2) {
        this.f27880a = i11;
        this.f27881b = AbstractC13910m.m49329f(str);
        this.f27882c = l11;
        this.f27883d = z11;
        this.f27884e = z12;
        this.f27885f = list;
        this.f27886g = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.f27881b, tokenData.f27881b) && AbstractC13904k.m49313a(this.f27882c, tokenData.f27882c) && this.f27883d == tokenData.f27883d && this.f27884e == tokenData.f27884e && AbstractC13904k.m49313a(this.f27885f, tokenData.f27885f) && AbstractC13904k.m49313a(this.f27886g, tokenData.f27886g);
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(this.f27881b, this.f27882c, Boolean.valueOf(this.f27883d), Boolean.valueOf(this.f27884e), this.f27885f, this.f27886g);
    }

    /* renamed from: i */
    public final String m33837i() {
        return this.f27881b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f27880a);
        AbstractC14106a.m49853v(parcel, 2, this.f27881b, false);
        AbstractC14106a.m49849r(parcel, 3, this.f27882c, false);
        AbstractC14106a.m49834c(parcel, 4, this.f27883d);
        AbstractC14106a.m49834c(parcel, 5, this.f27884e);
        AbstractC14106a.m49855x(parcel, 6, this.f27885f, false);
        AbstractC14106a.m49853v(parcel, 7, this.f27886g, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
