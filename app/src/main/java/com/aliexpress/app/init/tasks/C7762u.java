package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p825zr.AbstractC23436a;

/* renamed from: com.aliexpress.app.init.tasks.u */
/* loaded from: classes.dex */
public final class C7762u extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23848f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.u$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7762u() {
        super("OrangeMainThread");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        boolean z11 = application instanceof AEApp;
        AbstractC23436a.m74178b(application, z11 ? ((AEApp) application).m29101N() : EnvConfig.ONLINE, z11 ? ((AEApp) application).m29098K().mo30726d() : false);
    }
}
