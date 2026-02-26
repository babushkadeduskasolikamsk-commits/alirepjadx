package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import l00.C18825a;

@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new C18825a();

    /* renamed from: a */
    public final int f28344a;

    /* renamed from: b */
    public final HashMap f28345b;

    /* renamed from: c */
    public final String f28346c;

    public zan(int i11, ArrayList arrayList, String str) {
        this.f28344a = i11;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            zal zalVar = (zal) arrayList.get(i12);
            String str2 = zalVar.f28339b;
            HashMap map2 = new HashMap();
            int size2 = ((ArrayList) AbstractC13910m.m49335l(zalVar.f28340c)).size();
            for (int i13 = 0; i13 < size2; i13++) {
                zam zamVar = (zam) zalVar.f28340c.get(i13);
                map2.put(zamVar.f28342b, zamVar.f28343c);
            }
            map.put(str2, map2);
        }
        this.f28345b = map;
        this.f28346c = (String) AbstractC13910m.m49335l(str);
        m34195i();
    }

    /* renamed from: i */
    public final void m34195i() {
        HashMap map = this.f28345b;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            Map map2 = (Map) map.get((String) it.next());
            Iterator it2 = map2.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map2.get((String) it2.next())).m34185Y1(this);
            }
        }
    }

    /* renamed from: k */
    public final Map m34196k(String str) {
        return (Map) this.f28345b.get(str);
    }

    /* renamed from: t */
    public final String m34197t() {
        return this.f28346c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        HashMap map = this.f28345b;
        for (String str : map.keySet()) {
            sb2.append(str);
            sb2.append(":\n");
            Map map2 = (Map) map.get(str);
            for (String str2 : map2.keySet()) {
                sb2.append("  ");
                sb2.append(str2);
                sb2.append(": ");
                sb2.append(map2.get(str2));
            }
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28344a);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.f28345b;
        for (String str : map.keySet()) {
            arrayList.add(new zal(str, (Map) map.get(str)));
        }
        AbstractC14106a.m49857z(parcel, 2, arrayList, false);
        AbstractC14106a.m49853v(parcel, 3, this.f28346c, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
