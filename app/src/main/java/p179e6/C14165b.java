package p179e6;

import android.text.TextUtils;
import anet.channel.InterfaceC3020g;
import anet.channel.session.AbstractC3033b;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import java.util.Map;
import p033b5.C3288a;
import p383l5.C18868c;
import p383l5.InterfaceC18866a;
import p601s5.AbstractC21432e;
import p601s5.AbstractC21441n;
import p770y5.AbstractC23142a;

/* renamed from: e6.b */
/* loaded from: classes3.dex */
public class C14165b implements InterfaceRunnableC14167d {

    /* renamed from: c */
    public C14169f f41859c;

    /* renamed from: f */
    public C18868c f41862f;

    /* renamed from: a */
    public volatile boolean f41857a = false;

    /* renamed from: b */
    public volatile InterfaceC18866a f41858b = null;

    /* renamed from: d */
    public int f41860d = 0;

    /* renamed from: e */
    public int f41861e = 0;

    /* renamed from: e6.b$a */
    public class a implements InterfaceC3020g {
        public a() {
        }

        @Override // anet.channel.InterfaceC3020g
        public void onDataReceive(C3288a c3288a, boolean z11) {
            if (C14165b.this.f41859c.f41902d.get()) {
                return;
            }
            C14165b.m50102e(C14165b.this);
            if (C14165b.this.f41859c.f41900b != null) {
                C14165b.this.f41859c.f41900b.onDataReceiveSize(C14165b.this.f41861e, C14165b.this.f41860d, c3288a);
            }
        }

        @Override // anet.channel.InterfaceC3020g
        public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
            if (C14165b.this.f41859c.f41902d.getAndSet(true)) {
                return;
            }
            if (ALog.m14361g(2)) {
                ALog.m14360f("anet.DegradeTask", "[onFinish]", C14165b.this.f41859c.f41901c, "code", Integer.valueOf(i11), "msg", str);
            }
            C14165b.this.f41859c.m50118b();
            requestStatistic.isDone.set(true);
            if (C14165b.this.f41859c.f41900b != null) {
                C14165b.this.f41859c.f41900b.onFinish(new DefaultFinishEvent(i11, str, C14165b.this.f41862f));
            }
        }

        @Override // anet.channel.InterfaceC3020g
        public void onResponseCode(int i11, Map map) {
            if (C14165b.this.f41859c.f41902d.get()) {
                return;
            }
            C14165b.this.f41859c.m50118b();
            AbstractC23142a.m73298d(C14165b.this.f41859c.f41899a.m409f(), map);
            C14165b.this.f41860d = AbstractC21432e.m68807e(map);
            if (C14165b.this.f41859c.f41900b != null) {
                C14165b.this.f41859c.f41900b.onResponseCode(i11, map);
            }
        }
    }

    public C14165b(C14169f c14169f) {
        this.f41859c = c14169f;
        this.f41862f = c14169f.f41899a.m405b();
    }

    /* renamed from: e */
    public static /* synthetic */ int m50102e(C14165b c14165b) {
        int i11 = c14165b.f41861e;
        c14165b.f41861e = i11 + 1;
        return i11;
    }

    @Override // p383l5.InterfaceC18866a
    public void cancel() {
        this.f41857a = true;
        if (this.f41858b != null) {
            this.f41858b.cancel();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f41857a) {
            return;
        }
        if (this.f41859c.f41899a.m415l()) {
            String strM73296b = AbstractC23142a.m73296b(this.f41859c.f41899a.m409f());
            if (!TextUtils.isEmpty(strM73296b)) {
                C18868c.b bVarM60620s = this.f41862f.m60620s();
                String str = (String) this.f41862f.m60608g().get("Cookie");
                if (!TextUtils.isEmpty(str)) {
                    strM73296b = AbstractC21441n.m68856e(str, "; ", strM73296b);
                }
                bVarM60620s.m60656G("Cookie", strM73296b);
                this.f41862f = bVarM60620s.m60658I();
            }
        }
        this.f41862f.f55027r.degraded = 2;
        this.f41862f.f55027r.sendBeforeTime = System.currentTimeMillis() - this.f41862f.f55027r.reqStart;
        AbstractC3033b.m14264b(this.f41862f, new a());
    }
}
