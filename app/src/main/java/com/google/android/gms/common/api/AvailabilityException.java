package com.google.android.gms.common.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.C1377a;
import b00.C3133b;
import com.google.android.gms.common.ConnectionResult;
import d00.AbstractC13910m;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class AvailabilityException extends Exception {
    private final C1377a zaa;

    public AvailabilityException(@NonNull C1377a c1377a) {
        this.zaa = c1377a;
    }

    @NonNull
    public ConnectionResult getConnectionResult(@NonNull AbstractC8909c abstractC8909c) {
        C1377a c1377a = this.zaa;
        C3133b c3133bMo34040a = abstractC8909c.mo34040a();
        Object obj = c1377a.get(c3133bMo34040a);
        String strM14599b = c3133bMo34040a.m14599b();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM14599b).length() + 58);
        sb2.append("The given API (");
        sb2.append(strM14599b);
        sb2.append(") was not part of the availability request.");
        AbstractC13910m.m49325b(obj != null, sb2.toString());
        return (ConnectionResult) AbstractC13910m.m49335l((ConnectionResult) c1377a.get(c3133bMo34040a));
    }

    @Override // java.lang.Throwable
    @NonNull
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        C1377a c1377a = this.zaa;
        boolean z11 = true;
        for (C3133b c3133b : c1377a.keySet()) {
            ConnectionResult connectionResult = (ConnectionResult) AbstractC13910m.m49335l((ConnectionResult) c1377a.get(c3133b));
            z11 &= !connectionResult.m33989x0();
            String strM14599b = c3133b.m14599b();
            String strValueOf = String.valueOf(connectionResult);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM14599b).length() + 2 + strValueOf.length());
            sb2.append(strM14599b);
            sb2.append(": ");
            sb2.append(strValueOf);
            arrayList.add(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder();
        if (z11) {
            sb3.append("None of the queried APIs are available. ");
        } else {
            sb3.append("Some of the queried APIs are unavailable. ");
        }
        sb3.append(TextUtils.join("; ", arrayList));
        return sb3.toString();
    }

    @NonNull
    public ConnectionResult getConnectionResult(@NonNull InterfaceC8911e interfaceC8911e) {
        C1377a c1377a = this.zaa;
        C3133b c3133bMo34040a = interfaceC8911e.mo34040a();
        Object obj = c1377a.get(c3133bMo34040a);
        String strM14599b = c3133bMo34040a.m14599b();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM14599b).length() + 58);
        sb2.append("The given API (");
        sb2.append(strM14599b);
        sb2.append(") was not part of the availability request.");
        AbstractC13910m.m49325b(obj != null, sb2.toString());
        return (ConnectionResult) AbstractC13910m.m49335l((ConnectionResult) c1377a.get(c3133bMo34040a));
    }
}
