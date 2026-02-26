package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p326j9.AbstractC17461k;
import p374ku.C18780e;

/* renamed from: com.aliexpress.app.init.tasks.d */
/* loaded from: classes.dex */
public final class C7738d extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23820f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7738d() {
        super("ConfigHelper");
        shouldRunImmediately(true);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        AEApp aEApp = application instanceof AEApp ? (AEApp) application : null;
        if (aEApp != null) {
            C18780e.m60429b().m60432d(aEApp.m29097J(), aEApp.m29098K());
            AbstractC17461k.m57049f("gateway_switch", "ocean domain = " + C18780e.m60429b().m60431c().mo60415b());
        }
    }
}
