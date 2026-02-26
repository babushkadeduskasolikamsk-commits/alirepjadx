package com.google.firebase.crashlytics;

import com.google.firebase.C12096f;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.Qualified;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.api.SessionSubscriber;
import e50.AbstractC14162h;
import h50.InterfaceC15049a;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import l40.InterfaceC18858g;
import p30.InterfaceC20048a;
import s30.C21415i;
import t30.C21734g;
import t30.InterfaceC21728a;

/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* renamed from: a */
    public final Qualified f36191a = Qualified.m42953a(Background.class, ExecutorService.class);

    /* renamed from: b */
    public final Qualified f36192b = Qualified.m42953a(Blocking.class, ExecutorService.class);

    /* renamed from: c */
    public final Qualified f36193c = Qualified.m42953a(Lightweight.class, ExecutorService.class);

    static {
        FirebaseSessionsDependencies.m44408a(SessionSubscriber.Name.CRASHLYTICS);
    }

    /* renamed from: b */
    public final C21415i m43113b(InterfaceC11934e interfaceC11934e) {
        CrashlyticsWorkers.m43375f(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C21415i c21415iM68741c = C21415i.m68741c((C12096f) interfaceC11934e.mo42959a(C12096f.class), (InterfaceC18858g) interfaceC11934e.mo42959a(InterfaceC18858g.class), interfaceC11934e.mo42967i(InterfaceC21728a.class), interfaceC11934e.mo42967i(InterfaceC20048a.class), interfaceC11934e.mo42967i(InterfaceC15049a.class), (ExecutorService) interfaceC11934e.mo42963e(this.f36191a), (ExecutorService) interfaceC11934e.mo42963e(this.f36192b), (ExecutorService) interfaceC11934e.mo42963e(this.f36193c));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            C21734g.m69545f().m69547b("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return c21415iM68741c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(C11932c.m42972e(C21415i.class).m42993h("fire-cls").m42987b(C11947r.m43045l(C12096f.class)).m42987b(C11947r.m43045l(InterfaceC18858g.class)).m42987b(C11947r.m43044k(this.f36191a)).m42987b(C11947r.m43044k(this.f36192b)).m42987b(C11947r.m43044k(this.f36193c)).m42987b(C11947r.m43039a(InterfaceC21728a.class)).m42987b(C11947r.m43039a(InterfaceC20048a.class)).m42987b(C11947r.m43039a(InterfaceC15049a.class)).m42991f(new InterfaceC11937h() { // from class: s30.f
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return this.f63401a.m43113b(interfaceC11934e);
            }
        }).m42990e().m42989d(), AbstractC14162h.m50096b("fire-cls", "19.4.4"));
    }
}
