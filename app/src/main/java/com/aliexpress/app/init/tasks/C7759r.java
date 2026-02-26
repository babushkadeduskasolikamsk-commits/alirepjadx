package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.res.Resources;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.utils.AbstractC8192k;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p791yr.AbstractC23258c;

/* renamed from: com.aliexpress.app.init.tasks.r */
/* loaded from: classes.dex */
public final class C7759r extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23845f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.r$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7759r() {
        super("accsInitialize");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) throws Resources.NotFoundException {
        boolean z11 = application instanceof AEApp;
        AbstractC23258c.m73629h(application, z11 ? ((AEApp) application).m29101N() : EnvConfig.ONLINE, z11 ? ((AEApp) application).m29098K().mo30726d() : false, AbstractC8192k.m30874a(application));
    }
}
