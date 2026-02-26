package com.aliexpress.aer.core.cookie;

import android.util.Log;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.aliexpress.aer.core.cookie.InterfaceC4860j;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import p426n7.AbstractC19397a;
import p626tq.C21917a;
import p655uq.AbstractC22274a;
import p682vp.C22568b;

/* renamed from: com.aliexpress.aer.core.cookie.k */
/* loaded from: classes.dex */
public final class C4861k implements InterfaceC4860j {

    /* renamed from: a */
    public final String f17356a = "SSOCookieCreate";

    @Override // com.aliexpress.aer.core.cookie.InterfaceC4860j
    /* renamed from: a */
    public Object mo20256a(Continuation continuation) {
        try {
            C21917a c21917a = new C21917a();
            c21917a.m69974g(C22568b.f67111a.mo71947b());
            c21917a.m69975h(AbstractC22274a.m70956a());
            c21917a.m69976i(C7940a.f24493a.mo29931b().getCountry().getIsoCode());
            String strRequest = c21917a.request();
            if (AbstractC8194m.m30883d(strRequest)) {
                return InterfaceC4860j.a.AbstractC23546a.c.f17354a;
            }
            Object objM62158b = AbstractC19397a.m62158b(strRequest, Map.class);
            Intrinsics.checkNotNull(objM62158b, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.collections.Map<kotlin.String, kotlin.collections.Map<kotlin.String, kotlin.String>>>");
            Object obj = ((Map) objM62158b).get(AgooConstants.MESSAGE_BODY);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.collections.Map<kotlin.String, kotlin.String>>");
            return new InterfaceC4860j.a.b((Map) obj);
        } catch (GdmOceanServerHeaderException e11) {
            return new InterfaceC4860j.a.AbstractC23546a.C23547a(e11.getMessage());
        } catch (GdmRequestException e12) {
            return new InterfaceC4860j.a.AbstractC23546a.b(e12.getMessage());
        } catch (Throwable th2) {
            Log.e(this.f17356a, "ssocookie.create failed", th2);
            return InterfaceC4860j.a.AbstractC23546a.c.f17354a;
        }
    }
}
