package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.taobao.windvane.extra.p020uc.WVUCWebView;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kp.AbstractC18750n;
import p043bu.AbstractC3454b;

/* renamed from: com.aliexpress.app.init.tasks.j0 */
/* loaded from: classes4.dex */
public final class C7751j0 extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23835f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.j0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7751j0() {
        super("WindVaneSdkChild");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        AbstractC3454b.m15349c(application, application instanceof AEApp ? ((AEApp) application).m29101N() : EnvConfig.ONLINE);
        if (AbstractC18750n.m60373c()) {
            WVUCWebView.initUCCore(application != null ? application.getApplicationContext() : null);
        }
    }
}
