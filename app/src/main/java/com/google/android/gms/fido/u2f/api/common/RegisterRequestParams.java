package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import t00.C21663f;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public class RegisterRequestParams extends RequestParams {

    @NonNull
    public static final Parcelable.Creator<RegisterRequestParams> CREATOR = new C21663f();

    /* renamed from: a */
    public final Integer f28532a;

    /* renamed from: b */
    public final Double f28533b;

    /* renamed from: c */
    public final Uri f28534c;

    /* renamed from: d */
    public final List f28535d;

    /* renamed from: e */
    public final List f28536e;

    /* renamed from: f */
    public final ChannelIdValue f28537f;

    /* renamed from: g */
    public final String f28538g;

    /* renamed from: h */
    public Set f28539h;

    public RegisterRequestParams(Integer num, Double d11, Uri uri, List list, List list2, ChannelIdValue channelIdValue, String str) {
        this.f28532a = num;
        this.f28533b = d11;
        this.f28534c = uri;
        AbstractC13910m.m49325b((list == null || list.isEmpty()) ? false : true, "empty list of register requests is provided");
        this.f28535d = list;
        this.f28536e = list2;
        this.f28537f = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RegisterRequest registerRequest = (RegisterRequest) it.next();
            AbstractC13910m.m49325b((uri == null && registerRequest.m34309i() == null) ? false : true, "register request has null appId and no request appId is provided");
            if (registerRequest.m34309i() != null) {
                hashSet.add(Uri.parse(registerRequest.m34309i()));
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it2.next();
            AbstractC13910m.m49325b((uri == null && registeredKey.m34321i() == null) ? false : true, "registered key has null appId and no request appId is provided");
            if (registeredKey.m34321i() != null) {
                hashSet.add(Uri.parse(registeredKey.m34321i()));
            }
        }
        this.f28539h = hashSet;
        AbstractC13910m.m49325b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.f28538g = str;
    }

    /* renamed from: Q0 */
    public Integer m34312Q0() {
        return this.f28532a;
    }

    /* renamed from: Y0 */
    public Double m34313Y0() {
        return this.f28533b;
    }

    /* renamed from: d0 */
    public List m34314d0() {
        return this.f28535d;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequestParams)) {
            return false;
        }
        RegisterRequestParams registerRequestParams = (RegisterRequestParams) obj;
        return AbstractC13904k.m49313a(this.f28532a, registerRequestParams.f28532a) && AbstractC13904k.m49313a(this.f28533b, registerRequestParams.f28533b) && AbstractC13904k.m49313a(this.f28534c, registerRequestParams.f28534c) && AbstractC13904k.m49313a(this.f28535d, registerRequestParams.f28535d) && (((list = this.f28536e) == null && registerRequestParams.f28536e == null) || (list != null && (list2 = registerRequestParams.f28536e) != null && list.containsAll(list2) && registerRequestParams.f28536e.containsAll(this.f28536e))) && AbstractC13904k.m49313a(this.f28537f, registerRequestParams.f28537f) && AbstractC13904k.m49313a(this.f28538g, registerRequestParams.f28538g);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28532a, this.f28534c, this.f28533b, this.f28535d, this.f28536e, this.f28537f, this.f28538g);
    }

    /* renamed from: i */
    public Uri m34315i() {
        return this.f28534c;
    }

    /* renamed from: k */
    public ChannelIdValue m34316k() {
        return this.f28537f;
    }

    /* renamed from: t */
    public String m34317t() {
        return this.f28538g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49847p(parcel, 2, m34312Q0(), false);
        AbstractC14106a.m49840i(parcel, 3, m34313Y0(), false);
        AbstractC14106a.m49851t(parcel, 4, m34315i(), i11, false);
        AbstractC14106a.m49857z(parcel, 5, m34314d0(), false);
        AbstractC14106a.m49857z(parcel, 6, m34318x0(), false);
        AbstractC14106a.m49851t(parcel, 7, m34316k(), i11, false);
        AbstractC14106a.m49853v(parcel, 8, m34317t(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public List m34318x0() {
        return this.f28536e;
    }
}
