package com.aliexpress.aer.module.onboarding;

import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import p465ol.AbstractC19824d;

/* renamed from: com.aliexpress.aer.module.onboarding.a */
/* loaded from: classes4.dex */
public interface InterfaceC7046a {

    /* renamed from: com.aliexpress.aer.module.onboarding.a$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ AbstractC19824d m26881a(InterfaceC7046a interfaceC7046a, String str, InterfaceC5141d interfaceC5141d, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOnboardingStepByKey");
            }
            if ((i11 & 4) != 0) {
                obj = null;
            }
            return interfaceC7046a.mo26880a(str, interfaceC5141d, obj);
        }
    }

    /* renamed from: a */
    AbstractC19824d mo26880a(String str, InterfaceC5141d interfaceC5141d, Object obj);
}
