package p179e6;

import anetwork.channel.cache.Cache;

/* renamed from: e6.a */
/* loaded from: classes3.dex */
public class C14164a implements InterfaceRunnableC14167d {

    /* renamed from: a */
    public C14169f f41854a;

    /* renamed from: b */
    public Cache f41855b;

    /* renamed from: c */
    public volatile boolean f41856c = false;

    public C14164a(C14169f c14169f, Cache cache) {
        this.f41854a = null;
        this.f41855b = null;
        this.f41854a = c14169f;
        this.f41855b = cache;
    }

    @Override // p383l5.InterfaceC18866a
    public void cancel() {
        this.f41856c = true;
        this.f41854a.f41899a.f257f.ret = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p179e6.C14164a.run():void");
    }
}
