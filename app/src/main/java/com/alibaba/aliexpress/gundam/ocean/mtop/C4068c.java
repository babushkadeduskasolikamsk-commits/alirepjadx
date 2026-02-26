package com.alibaba.aliexpress.gundam.ocean.mtop;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import mtopsdk.mtop.common.InterfaceC19218b;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.mtop.c */
/* loaded from: classes3.dex */
public class C4068c {

    /* renamed from: a */
    public ConcurrentHashMap f13882a;

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.mtop.c$a */
    public static class a {

        /* renamed from: a */
        public static final C4068c f13883a = new C4068c();
    }

    /* renamed from: a */
    public static final C4068c m17100a() {
        return a.f13883a;
    }

    /* renamed from: b */
    public InterfaceC19218b m17101b(GdmOceanNetScene gdmOceanNetScene) {
        if (gdmOceanNetScene == null) {
            return null;
        }
        return (InterfaceC19218b) this.f13882a.get(gdmOceanNetScene.getCombineRequestKey());
    }

    /* renamed from: c */
    public void m17102c(GdmOceanNetScene gdmOceanNetScene, InterfaceC19218b interfaceC19218b) {
        if (gdmOceanNetScene == null || interfaceC19218b == null) {
            return;
        }
        this.f13882a.put(gdmOceanNetScene.getCombineRequestKey(), interfaceC19218b);
    }

    /* renamed from: d */
    public void m17103d(GdmOceanNetScene gdmOceanNetScene) {
        if (gdmOceanNetScene == null) {
            return;
        }
        this.f13882a.remove(gdmOceanNetScene.getCombineRequestKey());
    }

    public C4068c() {
        this.f13882a = new ConcurrentHashMap();
    }
}
