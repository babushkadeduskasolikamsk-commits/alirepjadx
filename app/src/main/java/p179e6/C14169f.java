package p179e6;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import p010a6.C0123d;
import p052c6.InterfaceC3614a;

/* renamed from: e6.f */
/* loaded from: classes3.dex */
public class C14169f {

    /* renamed from: a */
    public final C0123d f41899a;

    /* renamed from: b */
    public InterfaceC3614a f41900b;

    /* renamed from: c */
    public final String f41901c;

    /* renamed from: d */
    public volatile AtomicBoolean f41902d = new AtomicBoolean();

    /* renamed from: e */
    public volatile InterfaceRunnableC14167d f41903e = null;

    /* renamed from: f */
    public volatile Future f41904f = null;

    public C14169f(C0123d c0123d, InterfaceC3614a interfaceC3614a) {
        this.f41899a = c0123d;
        this.f41901c = c0123d.f260i;
        this.f41900b = interfaceC3614a;
    }

    /* renamed from: a */
    public void m50117a() {
        if (this.f41903e != null) {
            this.f41903e.cancel();
            this.f41903e = null;
        }
    }

    /* renamed from: b */
    public void m50118b() {
        Future future = this.f41904f;
        if (future != null) {
            future.cancel(true);
            this.f41904f = null;
        }
    }
}
