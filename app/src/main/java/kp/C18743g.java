package kp;

import android.app.Application;
import android.content.res.Resources;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.taobao.android.launcher.biz.task.TaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p791yr.AbstractC23258c;

/* renamed from: kp.g */
/* loaded from: classes4.dex */
public final class C18743g extends TaggedTask {

    /* renamed from: a */
    public static final a f54317a = new a(null);

    /* renamed from: kp.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C18743g() {
        super("InitNetwork4Child");
    }

    @Override // com.taobao.android.launcher.biz.task.TaggedRunnable
    public void run(Application application, HashMap map) throws Resources.NotFoundException {
        boolean z11 = application instanceof AEApp;
        AbstractC23258c.m73629h(application, z11 ? ((AEApp) application).m29101N() : EnvConfig.ONLINE, z11 ? ((AEApp) application).m29098K().mo30726d() : false, true);
    }
}
