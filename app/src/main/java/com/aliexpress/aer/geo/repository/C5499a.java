package com.aliexpress.aer.geo.repository;

import android.content.Context;
import com.aliexpress.aer.geo.dto.GeoInfo;
import com.google.gson.Gson;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import p337jl.C17527a;

/* renamed from: com.aliexpress.aer.geo.repository.a */
/* loaded from: classes.dex */
public final class C5499a {

    /* renamed from: a */
    public final Context f18880a;

    /* renamed from: b */
    public final Gson f18881b;

    /* renamed from: c */
    public final String f18882c;

    public C5499a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f18880a = context;
        this.f18881b = new Gson();
        this.f18882c = "last_auto_geo_info";
    }

    /* renamed from: a */
    public final GeoInfo m22185a() {
        String string = new C17527a(this.f18880a).m57261a().getString(this.f18882c, null);
        if (string != null) {
            return m22187c(string);
        }
        return null;
    }

    /* renamed from: b */
    public final void m22186b(GeoInfo autoGeoInfo) {
        Intrinsics.checkNotNullParameter(autoGeoInfo, "autoGeoInfo");
        new C17527a(this.f18880a).m57261a().edit().putString(this.f18882c, m22188d(autoGeoInfo)).apply();
    }

    /* renamed from: c */
    public final GeoInfo m22187c(String str) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl((GeoInfo) this.f18881b.m44585n(str, GeoInfo.class));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        return (GeoInfo) objM74317constructorimpl;
    }

    /* renamed from: d */
    public final String m22188d(GeoInfo geoInfo) {
        return this.f18881b.m44593w(geoInfo);
    }
}
