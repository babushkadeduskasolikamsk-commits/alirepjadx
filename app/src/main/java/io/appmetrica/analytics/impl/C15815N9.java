package io.appmetrica.analytics.impl;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.N9 */
/* loaded from: classes6.dex */
public final class C15815N9 {

    /* renamed from: a */
    public final C16189cl f46581a = new C16189cl();

    /* renamed from: b */
    public C15863P9 f46582b = new C15863P9();

    /* renamed from: a */
    public final synchronized void m54076a(C15863P9 c15863p9) {
        this.f46582b = c15863p9;
    }

    /* renamed from: a */
    public final synchronized void m54077a(List list, HashMap map) {
        Boolean bool;
        String str;
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual((String) it.next(), "appmetrica_lib_ssl_enabled") && (bool = this.f46582b.f46659a) != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    C15863P9 c15863p9 = this.f46582b;
                    IdentifierStatus identifierStatus = c15863p9.f46660b;
                    String str2 = c15863p9.f46661c;
                    if (zBooleanValue) {
                        str = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
                    } else {
                        if (zBooleanValue) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str = "false";
                    }
                    map.put("appmetrica_lib_ssl_enabled", this.f46581a.m54678a(new IdentifiersResult(str, identifierStatus, str2)));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
