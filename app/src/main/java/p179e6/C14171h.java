package p179e6;

import android.os.Looper;
import android.text.TextUtils;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p009a5.AbstractC0115a;
import p010a6.C0122c;
import p010a6.C0123d;
import p052c6.AbstractC3616c;
import p052c6.InterfaceC3614a;
import p052c6.InterfaceC3615b;
import p322j5.C17433b;
import p383l5.C18867b;
import p383l5.C18868c;
import p544r5.AbstractC20664b;
import p601s5.AbstractC21430c;
import p698w5.AbstractC22676a;
import p733x5.AbstractC22916b;

/* renamed from: e6.h */
/* loaded from: classes3.dex */
public class C14171h {

    /* renamed from: a */
    public C14169f f41906a;

    /* renamed from: e6.h$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C14171h.this.f41906a.f41903e.run();
        }
    }

    /* renamed from: e6.h$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C14171h c14171h = C14171h.this;
            c14171h.new d(0, c14171h.f41906a.f41899a.m405b(), C14171h.this.f41906a.f41900b).mo15749d(C14171h.this.f41906a.f41899a.m405b(), C14171h.this.f41906a.f41900b);
        }
    }

    /* renamed from: e6.h$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14171h.this.f41906a.f41902d.compareAndSet(false, true)) {
                RequestStatistic requestStatistic = C14171h.this.f41906a.f41899a.f257f;
                if (requestStatistic.isDone.compareAndSet(false, true)) {
                    requestStatistic.statusCode = -202;
                    requestStatistic.msg = AbstractC21430c.m68800b(-202);
                    requestStatistic.rspEnd = System.currentTimeMillis();
                    ALog.m14359e("anet.UnifiedRequestTask", "task time out", C14171h.this.f41906a.f41901c, "rs", requestStatistic);
                    AbstractC0115a.m388b().mo392c(new ExceptionStatistic(-202, null, requestStatistic, null));
                }
                C14171h.this.f41906a.m50117a();
                C14171h.this.f41906a.f41900b.onFinish(new DefaultFinishEvent(-202, null, C14171h.this.f41906a.f41899a.m405b()));
            }
        }
    }

    /* renamed from: e6.h$d */
    public class d implements InterfaceC3615b.a {

        /* renamed from: a */
        public int f41910a;

        /* renamed from: b */
        public C18868c f41911b;

        /* renamed from: c */
        public InterfaceC3614a f41912c;

        public d(int i11, C18868c c18868c, InterfaceC3614a interfaceC3614a) {
            this.f41910a = i11;
            this.f41911b = c18868c;
            this.f41912c = interfaceC3614a;
        }

        @Override // p052c6.InterfaceC3615b.a
        /* renamed from: b */
        public C18868c mo15747b() {
            return this.f41911b;
        }

        @Override // p052c6.InterfaceC3615b.a
        /* renamed from: c */
        public InterfaceC3614a mo15748c() {
            return this.f41912c;
        }

        @Override // p052c6.InterfaceC3615b.a
        /* renamed from: d */
        public Future mo15749d(C18868c c18868c, InterfaceC3614a interfaceC3614a) {
            if (C14171h.this.f41906a.f41902d.get()) {
                ALog.m14360f("anet.UnifiedRequestTask", "request canneled or timeout in processing interceptor", c18868c.m60615n(), new Object[0]);
                return null;
            }
            if (this.f41910a < AbstractC3616c.m15752c()) {
                return AbstractC3616c.m15751b(this.f41910a).intercept(C14171h.this.new d(this.f41910a + 1, c18868c, interfaceC3614a));
            }
            C14171h.this.f41906a.f41899a.m419p(c18868c);
            C14171h.this.f41906a.f41900b = interfaceC3614a;
            Cache cacheM72235c = AbstractC22916b.m72611j() ? AbstractC22676a.m72235c(C14171h.this.f41906a.f41899a.m409f(), C14171h.this.f41906a.f41899a.m406c()) : null;
            C14169f c14169f = C14171h.this.f41906a;
            c14169f.f41903e = cacheM72235c != null ? new C14164a(c14169f, cacheM72235c) : new C14168e(c14169f, null, null);
            C14171h.this.f41906a.f41903e.run();
            C14171h.this.m50123c();
            return null;
        }
    }

    public C14171h(C0123d c0123d, C0122c c0122c) {
        c0122c.m403g(c0123d.f260i);
        this.f41906a = new C14169f(c0123d, c0122c);
    }

    /* renamed from: b */
    public void m50122b() {
        if (this.f41906a.f41902d.compareAndSet(false, true)) {
            ALog.m14359e("anet.UnifiedRequestTask", "task cancelled", this.f41906a.f41901c, "URL", this.f41906a.f41899a.m407d().m68828l());
            RequestStatistic requestStatistic = this.f41906a.f41899a.f257f;
            if (requestStatistic.isDone.compareAndSet(false, true)) {
                requestStatistic.ret = 2;
                requestStatistic.statusCode = -204;
                requestStatistic.msg = AbstractC21430c.m68800b(-204);
                requestStatistic.rspEnd = System.currentTimeMillis();
                AbstractC0115a.m388b().mo392c(new ExceptionStatistic(-204, null, requestStatistic, null));
                if (requestStatistic.recDataSize > 102400) {
                    C17433b.m56968f().m56970h(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.recDataSize);
                }
            }
            this.f41906a.m50117a();
            this.f41906a.m50118b();
            this.f41906a.f41900b.onFinish(new DefaultFinishEvent(-204, null, this.f41906a.f41899a.m405b()));
        }
    }

    /* renamed from: c */
    public final void m50123c() {
        this.f41906a.f41904f = AbstractC20664b.m66112h(new c(), this.f41906a.f41899a.m410g(), TimeUnit.MILLISECONDS);
    }

    /* renamed from: d */
    public Future m50124d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f41906a.f41899a.f257f.reqServiceTransmissionEnd = jCurrentTimeMillis;
        this.f41906a.f41899a.f257f.start = jCurrentTimeMillis;
        C0123d c0123d = this.f41906a.f41899a;
        c0123d.f257f.isReqSync = c0123d.m416m();
        this.f41906a.f41899a.f257f.isReqMain = Looper.myLooper() == Looper.getMainLooper();
        try {
            C0123d c0123d2 = this.f41906a.f41899a;
            c0123d2.f257f.netReqStart = Long.valueOf(c0123d2.m408e("f-netReqStart")).longValue();
        } catch (Exception unused) {
        }
        String strM408e = this.f41906a.f41899a.m408e("f-traceId");
        if (!TextUtils.isEmpty(strM408e)) {
            this.f41906a.f41899a.f257f.traceId = strM408e;
        }
        C14169f c14169f = this.f41906a;
        ALog.m14359e("anet.UnifiedRequestTask", "[traceId:" + strM408e + "]start", c14169f.f41901c, "url", c14169f.f41899a.m409f());
        if (!AbstractC22916b.m72619r(this.f41906a.f41899a.m407d())) {
            AbstractC20664b.m66110f(new b(), AbstractC20664b.c.f60845a);
            return new FutureC14166c(this);
        }
        C14165b c14165b = new C14165b(this.f41906a);
        this.f41906a.f41903e = c14165b;
        c14165b.f41858b = new C18867b(AbstractC20664b.m66107c(new a()), this.f41906a.f41899a.m405b().m60615n());
        m50123c();
        return new FutureC14166c(this);
    }
}
