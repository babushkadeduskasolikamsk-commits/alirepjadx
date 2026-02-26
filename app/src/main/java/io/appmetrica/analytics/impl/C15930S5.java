package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;

/* renamed from: io.appmetrica.analytics.impl.S5 */
/* loaded from: classes6.dex */
public final class C15930S5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        EnumC16377k9 enumC16377k9;
        Bundle bundle = parcel.readBundle(ResultReceiverC15541C6.class.getClassLoader());
        if (bundle.containsKey("CounterReport.Source")) {
            int i11 = bundle.getInt("CounterReport.Source");
            EnumC16377k9[] enumC16377k9ArrValues = EnumC16377k9.values();
            int length = enumC16377k9ArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    enumC16377k9 = EnumC16377k9.NATIVE;
                    break;
                }
                enumC16377k9 = enumC16377k9ArrValues[i12];
                if (enumC16377k9.f48045a == i11) {
                    break;
                }
                i12++;
            }
        } else {
            enumC16377k9 = null;
        }
        C15954T5 c15954t5 = new C15954T5("", "", 0);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5.f46870d = bundle.getInt("CounterReport.Type", -1);
        c15954t5.f46871e = bundle.getInt("CounterReport.CustomType");
        c15954t5.f46868b = StringUtils.ifIsNullToDef(bundle.getString("CounterReport.Value"), "");
        c15954t5.f46869c = bundle.getString("CounterReport.Environment");
        c15954t5.f46867a = bundle.getString("CounterReport.Event");
        c15954t5.f46872f = C15954T5.m54246a(bundle);
        c15954t5.f46873g = bundle.getInt("CounterReport.TRUNCATED");
        c15954t5.f46874h = bundle.getString("CounterReport.ProfileID");
        c15954t5.f46875i = bundle.getLong("CounterReport.CreationElapsedRealtime");
        c15954t5.f46876j = bundle.getLong("CounterReport.CreationTimestamp");
        c15954t5.f46877k = EnumC16030W9.m54382a(Integer.valueOf(bundle.getInt("CounterReport.UniquenessStatus")));
        c15954t5.f46878l = enumC16377k9;
        c15954t5.f46879m = bundle.getBundle("CounterReport.Payload");
        c15954t5.f46880n = bundle.containsKey("CounterReport.AttributionIdChanged") ? Boolean.valueOf(bundle.getBoolean("CounterReport.AttributionIdChanged")) : null;
        c15954t5.f46881o = bundle.containsKey("CounterReport.OpenId") ? Integer.valueOf(bundle.getInt("CounterReport.OpenId")) : null;
        c15954t5.f46882p = CollectionUtils.bundleToMap(bundle.getBundle("CounterReport.Extras"));
        return c15954t5;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        return new C15954T5[i11];
    }
}
