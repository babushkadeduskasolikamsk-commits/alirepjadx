package com.google.android.gms.internal.mlkit_common;

import android.os.SystemClock;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.C12465j;
import com.google.mlkit.common.sdkinternal.ModelType;
import d00.C13892g;

/* renamed from: com.google.android.gms.internal.mlkit_common.zc */
/* loaded from: classes5.dex */
public abstract class AbstractC10019zc {

    /* renamed from: a */
    public static final C13892g f30415a = new C13892g("RemoteModelUtils", "");

    /* renamed from: a */
    public static C10001y8 m36478a(RemoteModel remoteModel, C12465j c12465j, AbstractC9879pc abstractC9879pc) {
        ModelType modelTypeMo36322b = abstractC9879pc.mo36322b();
        String modelHash = remoteModel.getModelHash();
        C9685c9 c9685c9 = new C9685c9();
        C10015z8 c10015z8 = new C10015z8();
        c10015z8.m36475c(remoteModel.getModelNameForBackend());
        c10015z8.m36476d(zzkm.CLOUD);
        c10015z8.m36473a(AbstractC9705e.m36329b(modelHash));
        int iOrdinal = modelTypeMo36322b.ordinal();
        c10015z8.m36474b(iOrdinal != 2 ? iOrdinal != 4 ? iOrdinal != 5 ? zzkl.TYPE_UNKNOWN : zzkl.BASE_DIGITAL_INK : zzkl.CUSTOM : zzkl.BASE_TRANSLATE);
        c9685c9.m36300b(c10015z8.m36477g());
        C9730f9 c9730f9M36301c = c9685c9.m36301c();
        C9973w8 c9973w8 = new C9973w8();
        c9973w8.m36432d(abstractC9879pc.mo36323c());
        c9973w8.m36431c(abstractC9879pc.mo36324d());
        c9973w8.m36430b(Long.valueOf(abstractC9879pc.mo36321a()));
        c9973w8.m36434f(c9730f9M36301c);
        if (abstractC9879pc.mo36327g()) {
            long jM44904g = c12465j.m44904g(remoteModel);
            if (jM44904g == 0) {
                f30415a.m49288g("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                long jM44905h = c12465j.m44905h(remoteModel);
                if (jM44905h == 0) {
                    jM44905h = SystemClock.elapsedRealtime();
                    c12465j.m44909l(remoteModel, jM44905h);
                }
                c9973w8.m36435g(Long.valueOf(jM44905h - jM44904g));
            }
        }
        if (abstractC9879pc.mo36326f()) {
            long jM44904g2 = c12465j.m44904g(remoteModel);
            if (jM44904g2 == 0) {
                f30415a.m49288g("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                c9973w8.m36433e(Long.valueOf(SystemClock.elapsedRealtime() - jM44904g2));
            }
        }
        return c9973w8.m36436i();
    }
}
