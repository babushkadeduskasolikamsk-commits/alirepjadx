package com.aliexpress.aer.login.p077ui.social;

import android.app.Activity;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.social.o */
/* loaded from: classes4.dex */
public abstract class AbstractC6768o {
    /* renamed from: a */
    public static final void m25967a(ProcessStateRequestBody.ProcessType processType, LoginMethod.Social method, String str, boolean z11, InterfaceC6767n listener, Activity activity) {
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.startActivity(LoginBySocialActivity.INSTANCE.m25806a(activity, processType, AbstractC5773e.m23273d(method), str, z11, new C6770q(listener, method)));
    }

    /* renamed from: b */
    public static /* synthetic */ void m25968b(ProcessStateRequestBody.ProcessType processType, LoginMethod.Social social, String str, boolean z11, InterfaceC6767n interfaceC6767n, Activity activity, int i11, Object obj) {
        Activity activity2;
        InterfaceC6767n interfaceC6767n2;
        boolean z12;
        if ((i11 & 1) != 0) {
            processType = ProcessStateRequestBody.ProcessType.ENTRY_BY_SNS;
        }
        if ((i11 & 8) != 0) {
            activity2 = activity;
            interfaceC6767n2 = interfaceC6767n;
            z12 = false;
        } else {
            activity2 = activity;
            interfaceC6767n2 = interfaceC6767n;
            z12 = z11;
        }
        m25967a(processType, social, str, z12, interfaceC6767n2, activity2);
    }
}
