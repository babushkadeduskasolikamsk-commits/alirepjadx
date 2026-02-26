package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.identifiers.internal.AdvIdentifiersProvider;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: io.appmetrica.analytics.impl.Yf */
/* loaded from: classes6.dex */
public final class C16084Yf implements InterfaceC15584E {

    /* renamed from: a */
    public final String f47145a;

    /* renamed from: b */
    public final C16060Xf f47146b;

    public C16084Yf(@NonNull String str) {
        this(str, new C16060Xf());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15584E
    @NonNull
    /* renamed from: a */
    public final AdTrackingInfoResult mo53758a(@NonNull Context context) {
        return mo53759a(context, new C16631ud());
    }

    /* renamed from: b */
    public final AdTrackingInfoResult m54497b(Context context) throws NoSuchMethodException, SecurityException {
        int i11 = AdvIdentifiersProvider.f45852a;
        Method method = AdvIdentifiersProvider.class.getMethod("requestIdentifiers", Context.class, Bundle.class);
        Bundle bundle = new Bundle();
        bundle.putString("io.appmetrica.analytics.identifiers.extra.PROVIDER", this.f47145a);
        C16060Xf c16060Xf = this.f47146b;
        Object[] objArr = {context, bundle};
        AdTrackingInfo adTrackingInfo = null;
        Bundle bundle2 = (Bundle) method.invoke(null, objArr);
        c16060Xf.getClass();
        if (bundle2 == null) {
            return null;
        }
        Bundle bundle3 = bundle2.getBundle("io.appmetrica.analytics.identifiers.extra.TRACKING_INFO");
        if (bundle3 != null) {
            Object obj = AbstractC15515B5.f45915a.get(bundle3.getString("io.appmetrica.analytics.identifiers.extra.PROVIDER"));
            if (obj == null) {
                throw new IllegalArgumentException(("Provider " + bundle3.getString("io.appmetrica.analytics.identifiers.extra.PROVIDER") + " is invalid").toString());
            }
            adTrackingInfo = new AdTrackingInfo((AdTrackingInfo.Provider) obj, bundle3.getString("io.appmetrica.analytics.identifiers.extra.ID"), bundle3.containsKey("io.appmetrica.analytics.identifiers.extra.LIMITED") ? Boolean.valueOf(bundle3.getBoolean("io.appmetrica.analytics.identifiers.extra.LIMITED")) : null);
        }
        return new AdTrackingInfoResult(adTrackingInfo, IdentifierStatus.INSTANCE.from(bundle2.getString("io.appmetrica.analytics.identifiers.extra.STATUS")), bundle2.getString("io.appmetrica.analytics.identifiers.extra.ERROR_MESSAGE"));
    }

    public C16084Yf(String str, C16060Xf c16060Xf) {
        this.f47145a = str;
        this.f47146b = c16060Xf;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15584E
    @NonNull
    /* renamed from: a */
    public final AdTrackingInfoResult mo53759a(@NonNull Context context, @NonNull InterfaceC16211di interfaceC16211di) throws InterruptedException {
        AdTrackingInfoResult adTrackingInfoResult;
        AdTrackingInfoResult adTrackingInfoResult2;
        if (ReflectionUtils.detectClassExists("io.appmetrica.analytics.identifiers.internal.AdvIdentifiersProvider")) {
            C15707Im c15707Im = (C15707Im) interfaceC16211di;
            c15707Im.f46300c = 0;
            adTrackingInfoResult = null;
            while (c15707Im.m53913b()) {
                try {
                    return m54497b(context);
                } catch (InvocationTargetException e11) {
                    String message = e11.getTargetException() != null ? e11.getTargetException().getMessage() : null;
                    adTrackingInfoResult2 = new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "exception while fetching " + this.f47145a + " adv_id: " + message);
                    adTrackingInfoResult = adTrackingInfoResult2;
                    try {
                        Thread.sleep(((C15707Im) interfaceC16211di).f46299b);
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th2) {
                    adTrackingInfoResult2 = new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "exception while fetching " + this.f47145a + " adv_id: " + th2.getMessage());
                    adTrackingInfoResult = adTrackingInfoResult2;
                    Thread.sleep(((C15707Im) interfaceC16211di).f46299b);
                }
            }
        } else {
            adTrackingInfoResult = new AdTrackingInfoResult(null, IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, "Module io.appmetrica.analytics:analytics-identifiers does not exist");
        }
        return adTrackingInfoResult == null ? new AdTrackingInfoResult() : adTrackingInfoResult;
    }
}
