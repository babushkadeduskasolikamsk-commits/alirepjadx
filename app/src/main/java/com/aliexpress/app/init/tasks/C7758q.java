package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.painter.cache.dns.C4093a;
import com.aliexpress.app.init.tasks.C7758q;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.utils.NetWorkUtil;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;

/* renamed from: com.aliexpress.app.init.tasks.q */
/* loaded from: classes.dex */
public final class C7758q extends AeTaggedTask {

    /* renamed from: g */
    public static final a f23842g = new a(null);

    /* renamed from: f */
    public final Lazy f23843f;

    /* renamed from: com.aliexpress.app.init.tasks.q$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.app.init.tasks.q$b */
    public static final class b implements AbstractC20524f.a {

        /* renamed from: a */
        public static final b f23844a = new b();

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Void mo552a(AbstractC20524f.b bVar) {
            C4093a.m17195n().m17208p();
            return null;
        }
    }

    public C7758q() {
        super("NetWorkUtil");
        this.f23843f = LazyKt.lazy(new Function0() { // from class: kp.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7758q.m29237j();
            }
        });
    }

    /* renamed from: j */
    public static final Handler m29237j() {
        return new Handler(Looper.getMainLooper());
    }

    /* renamed from: k */
    public static final void m29238k(NetWorkUtil.ConnectType connectType, NetWorkUtil.MobileNetworkType mobileNetworkType) {
        C4093a.m17195n().m17199f();
        AbstractC20523e.m65574b().m65568c(b.f23844a);
    }

    /* renamed from: l */
    public static final void m29239l(Application application) {
        NetWorkUtil.m30814s(application);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(final Application application, HashMap map) {
        NetWorkUtil.m30798c(new NetWorkUtil.InterfaceC8181g() { // from class: kp.d
            @Override // com.aliexpress.service.utils.NetWorkUtil.InterfaceC8181g
            /* renamed from: a */
            public final void mo30816a(NetWorkUtil.ConnectType connectType, NetWorkUtil.MobileNetworkType mobileNetworkType) {
                C7758q.m29238k(connectType, mobileNetworkType);
            }
        });
        m29240i().postDelayed(new Runnable() { // from class: kp.e
            @Override // java.lang.Runnable
            public final void run() {
                C7758q.m29239l(application);
            }
        }, 6000L);
    }

    /* renamed from: i */
    public final Handler m29240i() {
        return (Handler) this.f23843f.getValue();
    }
}
