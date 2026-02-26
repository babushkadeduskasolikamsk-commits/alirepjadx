package com.aliexpress.app.tasks;

import android.app.Application;
import android.graphics.Bitmap;
import com.alibaba.aliexpress.painter.cache.dns.C4093a;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.framework.init.image.C7930a;
import com.aliexpress.framework.init.image.C7931b;
import com.aliexpress.framework.init.image.OkHttpClient3Factory;
import com.aliexpress.service.utils.NetWorkUtil;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p139cs.C13833b;
import p670v7.C22424e;
import tr.C21919b;

/* renamed from: com.aliexpress.app.tasks.s */
/* loaded from: classes.dex */
public final class C7846s extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23971c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7846s(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23971c = application;
    }

    /* renamed from: e */
    public static final void m29418e(int i11) {
        if (i11 <= 1500) {
            C22424e.m71564s().m71571G(1);
            C22424e.m71564s().m71573I(Bitmap.Config.RGB_565);
        }
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        C22424e.m71562o(this.f23971c, new C7930a(), new OkHttpClient3Factory());
        ComponentCallbacks2C8299c.m31203c(this.f23971c);
        NetWorkUtil.m30808m(new NetWorkUtil.InterfaceC8180f() { // from class: com.aliexpress.app.tasks.r
            @Override // com.aliexpress.service.utils.NetWorkUtil.InterfaceC8180f
            /* renamed from: a */
            public final void mo29416a(int i11) {
                C7846s.m29418e(i11);
            }
        });
        C21919b.m69978d(this.f23971c, C7931b.m29869j());
        C4093a.m17195n().m17209r(new C13833b());
        return Unit.INSTANCE;
    }
}
