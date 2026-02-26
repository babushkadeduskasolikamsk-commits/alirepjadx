package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Qa */
/* loaded from: classes6.dex */
public final class C15888Qa implements Parcelable {
    public static final Parcelable.Creator<C15888Qa> CREATOR = new C15864Pa();

    /* renamed from: a */
    public final ResultReceiver f46734a;

    /* renamed from: b */
    public final List f46735b;

    /* renamed from: c */
    public final HashMap f46736c;

    public C15888Qa(ResultReceiverC15541C6 resultReceiverC15541C6, List list, Map map) {
        this.f46735b = list;
        this.f46734a = resultReceiverC15541C6;
        this.f46736c = map == null ? new HashMap() : new HashMap(map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.internal.CounterConfiguration.receiver", this.f46734a);
        if (this.f46735b != null) {
            bundle.putStringArrayList("io.appmetrica.analytics.internal.CounterConfiguration.identifiersList", new ArrayList<>(this.f46735b));
        }
        HashMap map = this.f46736c;
        if (map != null) {
            bundle.putString("io.appmetrica.analytics.internal.CounterConfiguration.clidsForVerification", AbstractC15899Ql.m54160a((Map) map));
        }
        parcel.writeBundle(bundle);
    }

    public C15888Qa(Parcel parcel) {
        Bundle bundle = parcel.readBundle(ResultReceiverC15541C6.class.getClassLoader());
        if (bundle != null) {
            this.f46734a = (ResultReceiver) bundle.getParcelable("io.appmetrica.analytics.internal.CounterConfiguration.receiver");
            this.f46735b = bundle.getStringArrayList("io.appmetrica.analytics.internal.CounterConfiguration.identifiersList");
            this.f46736c = AbstractC15899Ql.m54161a(bundle.getString("io.appmetrica.analytics.internal.CounterConfiguration.clidsForVerification"));
            return;
        }
        this.f46736c = new HashMap();
    }
}
