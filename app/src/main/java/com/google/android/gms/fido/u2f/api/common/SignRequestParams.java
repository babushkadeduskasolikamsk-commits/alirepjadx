package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import t00.C21666i;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public class SignRequestParams extends RequestParams {

    @NonNull
    public static final Parcelable.Creator<SignRequestParams> CREATOR = new C21666i();

    /* renamed from: a */
    public final Integer f28546a;

    /* renamed from: b */
    public final Double f28547b;

    /* renamed from: c */
    public final Uri f28548c;

    /* renamed from: d */
    public final byte[] f28549d;

    /* renamed from: e */
    public final List f28550e;

    /* renamed from: f */
    public final ChannelIdValue f28551f;

    /* renamed from: g */
    public final String f28552g;

    /* renamed from: h */
    public final Set f28553h;

    public SignRequestParams(Integer num, Double d11, Uri uri, byte[] bArr, List list, ChannelIdValue channelIdValue, String str) {
        this.f28546a = num;
        this.f28547b = d11;
        this.f28548c = uri;
        this.f28549d = bArr;
        AbstractC13910m.m49325b((list == null || list.isEmpty()) ? false : true, "registeredKeys must not be null or empty");
        this.f28550e = list;
        this.f28551f = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it.next();
            AbstractC13910m.m49325b((registeredKey.m34321i() == null && uri == null) ? false : true, "registered key has null appId and no request appId is provided");
            registeredKey.m34322k();
            AbstractC13910m.m49325b(true, "register request has null challenge and no default challenge isprovided");
            if (registeredKey.m34321i() != null) {
                hashSet.add(Uri.parse(registeredKey.m34321i()));
            }
        }
        this.f28553h = hashSet;
        AbstractC13910m.m49325b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.f28552g = str;
    }

    /* renamed from: Q0 */
    public Integer m34324Q0() {
        return this.f28546a;
    }

    /* renamed from: Y0 */
    public Double m34325Y0() {
        return this.f28547b;
    }

    /* renamed from: d0 */
    public String m34326d0() {
        return this.f28552g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignRequestParams)) {
            return false;
        }
        SignRequestParams signRequestParams = (SignRequestParams) obj;
        return AbstractC13904k.m49313a(this.f28546a, signRequestParams.f28546a) && AbstractC13904k.m49313a(this.f28547b, signRequestParams.f28547b) && AbstractC13904k.m49313a(this.f28548c, signRequestParams.f28548c) && Arrays.equals(this.f28549d, signRequestParams.f28549d) && this.f28550e.containsAll(signRequestParams.f28550e) && signRequestParams.f28550e.containsAll(this.f28550e) && AbstractC13904k.m49313a(this.f28551f, signRequestParams.f28551f) && AbstractC13904k.m49313a(this.f28552g, signRequestParams.f28552g);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28546a, this.f28548c, this.f28547b, this.f28550e, this.f28551f, this.f28552g, Integer.valueOf(Arrays.hashCode(this.f28549d)));
    }

    /* renamed from: i */
    public Uri m34327i() {
        return this.f28548c;
    }

    /* renamed from: k */
    public ChannelIdValue m34328k() {
        return this.f28551f;
    }

    /* renamed from: t */
    public byte[] m34329t() {
        return this.f28549d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49847p(parcel, 2, m34324Q0(), false);
        AbstractC14106a.m49840i(parcel, 3, m34325Y0(), false);
        AbstractC14106a.m49851t(parcel, 4, m34327i(), i11, false);
        AbstractC14106a.m49837f(parcel, 5, m34329t(), false);
        AbstractC14106a.m49857z(parcel, 6, m34330x0(), false);
        AbstractC14106a.m49851t(parcel, 7, m34328k(), i11, false);
        AbstractC14106a.m49853v(parcel, 8, m34326d0(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public List m34330x0() {
        return this.f28550e;
    }
}
