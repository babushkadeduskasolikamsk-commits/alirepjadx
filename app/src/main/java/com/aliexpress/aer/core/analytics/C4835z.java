package com.aliexpress.aer.core.analytics;

import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.analytics.crashlytics.GcpWasOpenedException;
import com.aliexpress.aer.core.analytics.crashlytics.TryingToOpenGcpException;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p364kf.C17759a;
import pe.C20167d;
import s30.C21415i;

/* renamed from: com.aliexpress.aer.core.analytics.z */
/* loaded from: classes4.dex */
public final class C4835z {

    /* renamed from: a */
    public static final C4835z f17307a = new C4835z();

    /* renamed from: a */
    public static final boolean m20183a(String type, String str, Runnable onBlockAction) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(onBlockAction, "onBlockAction");
        if (str == null || !StringsKt.contains$default((CharSequence) str, (CharSequence) "/wow/gcp/", false, 2, (Object) null)) {
            return false;
        }
        boolean zM57806E0 = C17759a.m57806E0();
        String strM75819getNameimpl = C20167d.m75819getNameimpl(AbstractC4750c.m19865a().m19817g());
        if (strM75819getNameimpl == null) {
            strM75819getNameimpl = "Unknown";
        }
        if (!zM57806E0) {
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new GcpWasOpenedException(type, strM75819getNameimpl, str), null, 2, null);
            return false;
        }
        C21415i c21415iM68740b2 = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b2, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b2, new TryingToOpenGcpException(type, strM75819getNameimpl, str), null, 2, null);
        onBlockAction.run();
        return true;
    }
}
