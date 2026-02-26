package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.graphics.Bitmap;
import com.alibaba.aliexpress.painter.cache.dns.C4093a;
import com.aliexpress.app.init.tasks.C7763v;
import com.aliexpress.framework.init.image.C7930a;
import com.aliexpress.framework.init.image.C7931b;
import com.aliexpress.framework.init.image.OkHttpClient3Factory;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.utils.NetWorkUtil;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p139cs.C13833b;
import p670v7.C22424e;
import tr.C21919b;

/* renamed from: com.aliexpress.app.init.tasks.v */
/* loaded from: classes.dex */
public final class C7763v extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23849f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.v$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7763v() {
        super("Painter");
    }

    /* renamed from: g */
    public static final void m29245g(int i11) {
        if (i11 <= 1500) {
            C22424e.m71564s().m71571G(1);
            C22424e.m71564s().m71573I(Bitmap.Config.RGB_565);
        }
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        C22424e.m71562o(application, new C7930a(), new OkHttpClient3Factory());
        if (application != null) {
            ComponentCallbacks2C8299c.m31203c(application);
        }
        NetWorkUtil.m30808m(new NetWorkUtil.InterfaceC8180f() { // from class: kp.h
            @Override // com.aliexpress.service.utils.NetWorkUtil.InterfaceC8180f
            /* renamed from: a */
            public final void mo29416a(int i11) {
                C7763v.m29245g(i11);
            }
        });
        C21919b.m69978d(application, C7931b.m29869j());
        C4093a.m17195n().m17209r(new C13833b());
    }
}
