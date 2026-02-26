package com.aliexpress.aer.legacy.channel;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.Map;

/* renamed from: com.aliexpress.aer.legacy.channel.f */
/* loaded from: classes.dex */
public class C5634f implements InterfaceC5643o, InterfaceC5630b {

    /* renamed from: c */
    public static final Handler f19268c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public static C5634f f19269d = null;

    /* renamed from: a */
    public final C5631c f19270a;

    /* renamed from: b */
    public final C5636h f19271b = new C5636h();

    /* renamed from: com.aliexpress.aer.legacy.channel.f$a */
    public class a implements InterfaceC5638j {

        /* renamed from: com.aliexpress.aer.legacy.channel.f$a$a, reason: collision with other inner class name */
        public class RunnableC23566a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f19273a;

            /* renamed from: b */
            public final /* synthetic */ Map f19274b;

            public RunnableC23566a(String str, Map map) {
                this.f19273a = str;
                this.f19274b = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    TrackUtil.onCommitEvent(this.f19273a, this.f19274b);
                } catch (Exception e11) {
                    C5632d.m22644b("ChannelTrackProxy", e11, new Object[0]);
                }
            }
        }

        public a() {
        }

        @Override // com.aliexpress.aer.legacy.channel.InterfaceC5638j
        /* renamed from: a */
        public void mo22662a(String str, Map map) {
            C5634f.f19268c.post(new RunnableC23566a(str, map));
        }
    }

    /* renamed from: com.aliexpress.aer.legacy.channel.f$b */
    public class b implements InterfaceC5633e {
        public b() {
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: a */
        public void mo22650a(String str, String str2, Object... objArr) {
            AbstractC8190i.m30870h(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: b */
        public void mo22651b(String str, String str2, Object... objArr) {
            AbstractC8190i.m30867e(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: c */
        public void mo22652c(String str, String str2, Throwable th2, Object... objArr) {
            AbstractC8190i.m30869g(str, str2, th2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: d */
        public void mo22653d(String str, String str2, Throwable th2, Object... objArr) {
            AbstractC8190i.m30864b(str, str2, th2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: e */
        public void mo22654e(String str, Throwable th2, Object... objArr) {
            AbstractC8190i.m30866d(str, th2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: f */
        public void mo22655f(String str, String str2, Object... objArr) {
            AbstractC8190i.m30863a(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: g */
        public void mo22656g(String str, String str2, Object... objArr) {
            AbstractC8190i.m30865c(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: h */
        public void mo22657h(String str, String str2, Object... objArr) {
            AbstractC8190i.m30868f(str, str2, objArr);
        }
    }

    public C5634f(Context context) {
        this.f19270a = C5631c.m22641c(context);
        C5637i.m22669b().m22672d(new a());
        C5632d.m22645d().m22649f(new b());
    }

    /* renamed from: d */
    public static C5634f m22659d(Context context) {
        if (f19269d == null) {
            synchronized (C5634f.class) {
                try {
                    if (f19269d == null) {
                        if (context == null) {
                            throw new NullPointerException("context can not be null");
                        }
                        f19269d = new C5634f(context);
                    }
                } finally {
                }
            }
        }
        return f19269d;
    }

    @Override // com.aliexpress.aer.legacy.channel.InterfaceC5630b
    /* renamed from: a */
    public void mo22639a(String str) {
        C5632d.m22646e("ChannelSdk", "onChannelChanged subChannel: " + str, new Object[0]);
        this.f19271b.mo22639a(str);
    }

    /* renamed from: c */
    public InterfaceC5630b m22660c() {
        return this;
    }

    @Override // com.aliexpress.aer.legacy.channel.InterfaceC5643o
    /* renamed from: e */
    public String mo22661e() {
        C5632d.m22646e("ChannelSdk", "getChannel", new Object[0]);
        String strMo22661e = this.f19271b.mo22661e();
        C5632d.m22646e("ChannelSdk", "final channel: " + strMo22661e, new Object[0]);
        return strMo22661e;
    }
}
