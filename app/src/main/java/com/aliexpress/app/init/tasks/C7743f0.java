package com.aliexpress.app.init.tasks;

import android.app.Application;
import bs.AbstractC3448b;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.C7743f0;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p364kf.C17759a;

/* renamed from: com.aliexpress.app.init.tasks.f0 */
/* loaded from: classes.dex */
public final class C7743f0 extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23825f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.f0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7743f0() {
        super("UTAnalytics");
        shouldRunImmediately(true);
    }

    /* renamed from: g */
    public static final String m29218g() {
        return C4886a.m20334a();
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        if (C17759a.m57799B()) {
            AbstractC3448b.m15336c(application, application instanceof AEApp ? ((AEApp) application).m29101N() : EnvConfig.ONLINE);
            TrackUtil.setTrackAppLanguageInfo(new TrackUtil.InterfaceC4081a() { // from class: kp.o
                @Override // com.alibaba.aliexpress.masonry.track.TrackUtil.InterfaceC4081a
                /* renamed from: a */
                public final String mo17144a() {
                    return C7743f0.m29218g();
                }
            });
        }
    }
}
