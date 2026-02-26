package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import l00.C18827c;
import n00.AbstractC19268b;
import n00.AbstractC19269c;
import n00.AbstractC19279m;
import n00.AbstractC19280n;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes5.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new C18827c();

    /* renamed from: a */
    public final int f28331a;

    /* renamed from: b */
    public final Parcel f28332b;

    /* renamed from: c */
    public final int f28333c = 2;

    /* renamed from: d */
    public final zan f28334d;

    /* renamed from: e */
    public final String f28335e;

    /* renamed from: f */
    public int f28336f;

    /* renamed from: g */
    public int f28337g;

    public SafeParcelResponse(int i11, Parcel parcel, zan zanVar) {
        this.f28331a = i11;
        this.f28332b = (Parcel) AbstractC13910m.m49335l(parcel);
        this.f28334d = zanVar;
        this.f28335e = zanVar == null ? null : zanVar.m34197t();
        this.f28336f = 2;
    }

    /* renamed from: j */
    public static final void m34191j(StringBuilder sb2, int i11, Object obj) {
        switch (i11) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb2.append(obj);
                return;
            case 7:
                sb2.append("\"");
                sb2.append(AbstractC19279m.m61930a(AbstractC13910m.m49335l(obj).toString()));
                sb2.append("\"");
                return;
            case 8:
                sb2.append("\"");
                sb2.append(AbstractC19269c.m61910b((byte[]) obj));
                sb2.append("\"");
                return;
            case 9:
                sb2.append("\"");
                sb2.append(AbstractC19269c.m61911c((byte[]) obj));
                sb2.append("\"");
                return;
            case 10:
                AbstractC19280n.m61931a(sb2, (HashMap) AbstractC13910m.m49335l(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 15);
                sb3.append("Unknown type = ");
                sb3.append(i11);
                throw new IllegalArgumentException(sb3.toString());
        }
    }

    /* renamed from: k */
    public static final void m34192k(StringBuilder sb2, FastJsonResponse.Field field, Object obj) {
        if (!field.f28322c) {
            m34191j(sb2, field.f28321b, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb2.append("[");
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            m34191j(sb2, field.f28321b, arrayList.get(i11));
        }
        sb2.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public final Map mo33841a() {
        zan zanVar = this.f28334d;
        if (zanVar == null) {
            return null;
        }
        return zanVar.m34196k((String) AbstractC13910m.m49335l(this.f28335e));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: c */
    public final Object mo34175c(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: e */
    public final boolean mo34176e(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    /* renamed from: h */
    public final Parcel m34193h() {
        int i11 = this.f28336f;
        if (i11 == 0) {
            Parcel parcel = this.f28332b;
            int iM49832a = AbstractC14106a.m49832a(parcel);
            this.f28337g = iM49832a;
            AbstractC14106a.m49833b(parcel, iM49832a);
            this.f28336f = 2;
        } else if (i11 == 1) {
            AbstractC14106a.m49833b(this.f28332b, this.f28337g);
            this.f28336f = 2;
        }
        return this.f28332b;
    }

    /* renamed from: i */
    public final void m34194i(StringBuilder sb2, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).m34184Y0(), entry);
        }
        sb2.append('{');
        int iM34128M = SafeParcelReader.m34128M(parcel);
        boolean z11 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(SafeParcelReader.m34153w(iM34119D));
            if (entry2 != null) {
                if (z11) {
                    sb2.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                if (field.m34183B1()) {
                    int i11 = field.f28323d;
                    switch (i11) {
                        case 0:
                            m34192k(sb2, field, FastJsonResponse.m34173f(field, Integer.valueOf(SafeParcelReader.m34121F(parcel, iM34119D))));
                            break;
                        case 1:
                            m34192k(sb2, field, FastJsonResponse.m34173f(field, SafeParcelReader.m34133c(parcel, iM34119D)));
                            break;
                        case 2:
                            m34192k(sb2, field, FastJsonResponse.m34173f(field, Long.valueOf(SafeParcelReader.m34123H(parcel, iM34119D))));
                            break;
                        case 3:
                            m34192k(sb2, field, FastJsonResponse.m34173f(field, Float.valueOf(SafeParcelReader.m34117B(parcel, iM34119D))));
                            break;
                        case 4:
                            m34192k(sb2, field, FastJsonResponse.m34173f(field, Double.valueOf(SafeParcelReader.m34156z(parcel, iM34119D))));
                            break;
                        case 5:
                            m34192k(sb2, field, FastJsonResponse.m34173f(field, SafeParcelReader.m34131a(parcel, iM34119D)));
                            break;
                        case 6:
                            m34192k(sb2, field, FastJsonResponse.m34173f(field, Boolean.valueOf(SafeParcelReader.m34154x(parcel, iM34119D))));
                            break;
                        case 7:
                            m34192k(sb2, field, FastJsonResponse.m34173f(field, SafeParcelReader.m34147q(parcel, iM34119D)));
                            break;
                        case 8:
                        case 9:
                            m34192k(sb2, field, FastJsonResponse.m34173f(field, SafeParcelReader.m34137g(parcel, iM34119D)));
                            break;
                        case 10:
                            Bundle bundleM34136f = SafeParcelReader.m34136f(parcel, iM34119D);
                            HashMap map2 = new HashMap();
                            for (String str2 : bundleM34136f.keySet()) {
                                map2.put(str2, (String) AbstractC13910m.m49335l(bundleM34136f.getString(str2)));
                            }
                            m34192k(sb2, field, FastJsonResponse.m34173f(field, map2));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 25);
                            sb3.append("Unknown field out type = ");
                            sb3.append(i11);
                            throw new IllegalArgumentException(sb3.toString());
                    }
                } else if (field.f28324e) {
                    sb2.append("[");
                    switch (field.f28323d) {
                        case 0:
                            AbstractC19268b.m61904e(sb2, SafeParcelReader.m34141k(parcel, iM34119D));
                            break;
                        case 1:
                            AbstractC19268b.m61906g(sb2, SafeParcelReader.m34134d(parcel, iM34119D));
                            break;
                        case 2:
                            AbstractC19268b.m61905f(sb2, SafeParcelReader.m34143m(parcel, iM34119D));
                            break;
                        case 3:
                            AbstractC19268b.m61903d(sb2, SafeParcelReader.m34140j(parcel, iM34119D));
                            break;
                        case 4:
                            AbstractC19268b.m61902c(sb2, SafeParcelReader.m34139i(parcel, iM34119D));
                            break;
                        case 5:
                            AbstractC19268b.m61906g(sb2, SafeParcelReader.m34132b(parcel, iM34119D));
                            break;
                        case 6:
                            AbstractC19268b.m61907h(sb2, SafeParcelReader.m34135e(parcel, iM34119D));
                            break;
                        case 7:
                            AbstractC19268b.m61908i(sb2, SafeParcelReader.m34148r(parcel, iM34119D));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] parcelArrM34145o = SafeParcelReader.m34145o(parcel, iM34119D);
                            int length = parcelArrM34145o.length;
                            for (int i12 = 0; i12 < length; i12++) {
                                if (i12 > 0) {
                                    sb2.append(",");
                                }
                                parcelArrM34145o[i12].setDataPosition(0);
                                m34194i(sb2, field.m34187f2(), parcelArrM34145o[i12]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb2.append("]");
                } else {
                    switch (field.f28323d) {
                        case 0:
                            sb2.append(SafeParcelReader.m34121F(parcel, iM34119D));
                            break;
                        case 1:
                            sb2.append(SafeParcelReader.m34133c(parcel, iM34119D));
                            break;
                        case 2:
                            sb2.append(SafeParcelReader.m34123H(parcel, iM34119D));
                            break;
                        case 3:
                            sb2.append(SafeParcelReader.m34117B(parcel, iM34119D));
                            break;
                        case 4:
                            sb2.append(SafeParcelReader.m34156z(parcel, iM34119D));
                            break;
                        case 5:
                            sb2.append(SafeParcelReader.m34131a(parcel, iM34119D));
                            break;
                        case 6:
                            sb2.append(SafeParcelReader.m34154x(parcel, iM34119D));
                            break;
                        case 7:
                            String strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                            sb2.append("\"");
                            sb2.append(AbstractC19279m.m61930a(strM34147q));
                            sb2.append("\"");
                            break;
                        case 8:
                            byte[] bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
                            sb2.append("\"");
                            sb2.append(AbstractC19269c.m61910b(bArrM34137g));
                            sb2.append("\"");
                            break;
                        case 9:
                            byte[] bArrM34137g2 = SafeParcelReader.m34137g(parcel, iM34119D);
                            sb2.append("\"");
                            sb2.append(AbstractC19269c.m61911c(bArrM34137g2));
                            sb2.append("\"");
                            break;
                        case 10:
                            Bundle bundleM34136f2 = SafeParcelReader.m34136f(parcel, iM34119D);
                            Set<String> setKeySet = bundleM34136f2.keySet();
                            sb2.append("{");
                            boolean z12 = true;
                            for (String str3 : setKeySet) {
                                if (!z12) {
                                    sb2.append(",");
                                }
                                sb2.append("\"");
                                sb2.append(str3);
                                sb2.append("\":\"");
                                sb2.append(AbstractC19279m.m61930a(bundleM34136f2.getString(str3)));
                                sb2.append("\"");
                                z12 = false;
                            }
                            sb2.append("}");
                            break;
                        case 11:
                            Parcel parcelM34144n = SafeParcelReader.m34144n(parcel, iM34119D);
                            parcelM34144n.setDataPosition(0);
                            m34194i(sb2, field.m34187f2(), parcelM34144n);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z11 = true;
            }
        }
        if (parcel.dataPosition() == iM34128M) {
            sb2.append('}');
            return;
        }
        StringBuilder sb4 = new StringBuilder(String.valueOf(iM34128M).length() + 26);
        sb4.append("Overread allowed size end=");
        sb4.append(iM34128M);
        throw new SafeParcelReader.ParseException(sb4.toString(), parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        zan zanVar = this.f28334d;
        AbstractC13910m.m49336m(zanVar, "Cannot convert to JSON on client side.");
        Parcel parcelM34193h = m34193h();
        parcelM34193h.setDataPosition(0);
        StringBuilder sb2 = new StringBuilder(100);
        m34194i(sb2, (Map) AbstractC13910m.m49335l(zanVar.m34196k((String) AbstractC13910m.m49335l(this.f28335e))), parcelM34193h);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28331a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49850s(parcel, 2, m34193h(), false);
        int i13 = this.f28333c;
        AbstractC14106a.m49851t(parcel, 3, i13 != 0 ? i13 != 1 ? this.f28334d : this.f28334d : null, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
