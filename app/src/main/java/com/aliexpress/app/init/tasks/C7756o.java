package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.C7756o;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p548r9.C20695d;
import p548r9.C20696e;

/* renamed from: com.aliexpress.app.init.tasks.o */
/* loaded from: classes.dex */
public final class C7756o extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23840f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7756o() {
        super("LoadModules");
        shouldRunImmediately(true);
    }

    /* renamed from: g */
    public static final Unit m29233g(Application application, AbstractC20524f.b bVar) {
        boolean zMo30726d = application instanceof AEApp ? ((AEApp) application).m29098K().mo30726d() : false;
        ILaunchRuntime launchRuntime = LaunchRuntimeProvider.getInstance().getLaunchRuntime();
        Intrinsics.checkNotNullExpressionValue(launchRuntime, "getLaunchRuntime(...)");
        C20695d.m66198f().m66212o(new C20696e.b().m66224k(launchRuntime.getStartTime()).m66223j(zMo30726d).m66222i());
        C20695d.m66198f().m66201b(application);
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(final Application application, HashMap map) {
        if (application != null) {
            AbstractC20523e.m65574b().m65568c(new AbstractC20524f.a() { // from class: kp.b
                @Override // p532qu.AbstractC20524f.a
                /* renamed from: a */
                public final Object mo552a(AbstractC20524f.b bVar) {
                    return C7756o.m29233g(application, bVar);
                }
            });
        }
    }
}
