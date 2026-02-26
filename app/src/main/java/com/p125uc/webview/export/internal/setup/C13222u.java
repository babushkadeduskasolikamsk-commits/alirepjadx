package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.setup.C13153af;
import com.p125uc.webview.export.internal.utility.C13261m;
import com.p125uc.webview.export.internal.utility.Log;
import java.util.ArrayList;

/* renamed from: com.uc.webview.export.internal.setup.u */
/* loaded from: classes5.dex */
final class C13222u implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13216o f39360a;

    public C13222u(C13216o c13216o) {
        this.f39360a = c13216o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        ValueCallback<UCSetupException> valueCallback = SDKFactory.f38990n;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(abstractC13213l2.getException());
        }
        if (abstractC13213l2.getException() != null) {
            this.f39360a.f39337i = abstractC13213l2.getException();
            this.f39360a.f39338j = abstractC13213l2;
        }
        if (C13261m.m47358b()) {
            C13261m.m47365d(this.f39360a.getContext());
        }
        Integer num = (Integer) this.f39360a.mOptions.get(UCCore.OPTION_DELETE_CORE_POLICY);
        if (num != null && num.intValue() != 0 && (abstractC13213l2 instanceof AbstractC13171ax) && ((abstractC13213l2.getException().errCode() == 1008 && (num.intValue() & 1) != 0) || ((abstractC13213l2.getException().errCode() == 1011 && (num.intValue() & 8) != 0) || ((abstractC13213l2.getException().errCode() == 3007 && (num.intValue() & 2) != 0) || ((abstractC13213l2.getException().errCode() == 3005 && (num.intValue() & 16) != 0) || ((abstractC13213l2.getException().errCode() == 4005 && (num.intValue() & 4) != 0) || (num.intValue() & 32) != 0)))))) {
            if (this.f39360a.f39341m == null) {
                this.f39360a.f39341m = new ArrayList();
            }
            this.f39360a.f39341m.add((AbstractC13171ax) abstractC13213l2);
        }
        Log.m47241d("SdkSetupTask", "mExceptionCB mExceptionTasks: " + C13216o.f39330b);
        if (C13216o.f39330b.size() > 0) {
            if (((UCSetupTask) C13216o.f39330b.pop()) != null) {
                ((UCSetupTask) C13216o.f39330b.pop()).start();
            } else {
                Log.m47248w("SdkSetupTask", "init exception, fallback to system webview", this.f39360a.f39337i);
                this.f39360a.m47126b((AbstractC13213l) new C13175ba()).start();
            }
        } else if (this.f39360a.f39331c != null) {
            ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) this.f39360a.f39331c.setParent(this.f39360a)).onEvent("success", this.f39360a.f39343o)).onEvent(UCCore.EVENT_EXCEPTION, this.f39360a.f39344p)).start();
            C13216o.m47134f(this.f39360a);
        } else {
            this.f39360a.setException(abstractC13213l2.getException());
        }
        C13153af.m47017a(C13153af.a.INIT_EXCEPTION, this.f39360a.f39337i);
    }
}
