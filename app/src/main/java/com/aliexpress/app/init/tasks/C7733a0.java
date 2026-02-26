package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.Context;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.app.init.C7692a;
import com.aliexpress.app.init.C7727q;
import com.aliexpress.app.init.tasks.C7733a0;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.taobao.orange.OrangeConfig;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p414mb.C19084d;
import p414mb.InterfaceC19082b;
import p628tu.C21934f;
import p721wu.InterfaceC22831a;
import p822zo.C23430a;
import vu.C22589b;

/* renamed from: com.aliexpress.app.init.tasks.a0 */
/* loaded from: classes.dex */
public final class C7733a0 extends AeTaggedTask {

    /* renamed from: f */
    public static final b f23814f = new b(null);

    /* renamed from: com.aliexpress.app.init.tasks.a0$a */
    public static final class a implements InterfaceC19082b {

        /* renamed from: a */
        public final Context f23815a;

        public a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f23815a = context;
        }

        @Override // p414mb.InterfaceC19082b
        public String getValue(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return Intrinsics.areEqual(key, "instagramRedirectUrl") ? "https://snsauth.aliexpress.com/ins-auth2-callback" : SecurityGuardManager.getInstance(this.f23815a).getStaticDataStoreComp().getExtraData(key);
        }
    }

    /* renamed from: com.aliexpress.app.init.tasks.a0$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static final String m29215c(String str, String str2, String str3) {
            return OrangeConfig.getInstance().getConfig(str, str2, str3);
        }

        /* renamed from: b */
        public final void m29216b(Application app) {
            Intrinsics.checkNotNullParameter(app, "app");
            C19084d.m61183b(new a(app));
            C22589b.m71982b().m71988g(new InterfaceC22831a() { // from class: kp.m
                @Override // p721wu.InterfaceC22831a
                public final String getConfig(String str, String str2, String str3) {
                    return C7733a0.b.m29215c(str, str2, str3);
                }
            });
            C21934f.m70024e(app, new C7727q(), new C7692a(), new C23430a());
            C7039f.f22165a.m26854n();
        }

        public b() {
        }
    }

    public C7733a0() {
        super("Sky");
        shouldRunImmediately(true);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        if (application != null && C5291c.m21522e().m21498c()) {
            f23814f.m29216b(application);
        }
    }
}
