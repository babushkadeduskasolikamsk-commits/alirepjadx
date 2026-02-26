package com.google.firebase.perf;

import androidx.annotation.Keep;
import com.google.firebase.AbstractC12157n;
import com.google.firebase.C12096f;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.Qualified;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.remoteconfig.C12264r;
import e50.AbstractC14162h;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import l40.InterfaceC18858g;
import p797yy.InterfaceC23277i;
import r40.C20658b;
import t40.AbstractC21753a;
import u40.C21995a;

@Keep
/* loaded from: classes.dex */
public class FirebasePerfRegistrar implements ComponentRegistrar {
    private static final String EARLY_LIBRARY_NAME = "fire-perf-early";
    private static final String LIBRARY_NAME = "fire-perf";

    /* renamed from: b */
    public static /* synthetic */ C20658b m43674b(Qualified qualified, InterfaceC11934e interfaceC11934e) {
        return new C20658b((C12096f) interfaceC11934e.mo42959a(C12096f.class), (AbstractC12157n) interfaceC11934e.mo42965g(AbstractC12157n.class).get(), (Executor) interfaceC11934e.mo42963e(qualified));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static FirebasePerformance providesFirebasePerformance(InterfaceC11934e interfaceC11934e) {
        interfaceC11934e.mo42959a(C20658b.class);
        return AbstractC21753a.m69592a().m69594b(new C21995a((C12096f) interfaceC11934e.mo42959a(C12096f.class), (InterfaceC18858g) interfaceC11934e.mo42959a(InterfaceC18858g.class), interfaceC11934e.mo42965g(C12264r.class), interfaceC11934e.mo42965g(InterfaceC23277i.class))).m69593a().mo69595a();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C11932c> getComponents() {
        final Qualified qualifiedM42953a = Qualified.m42953a(UiThread.class, Executor.class);
        return Arrays.asList(C11932c.m42972e(FirebasePerformance.class).m42993h(LIBRARY_NAME).m42987b(C11947r.m43045l(C12096f.class)).m42987b(C11947r.m43047n(C12264r.class)).m42987b(C11947r.m43045l(InterfaceC18858g.class)).m42987b(C11947r.m43047n(InterfaceC23277i.class)).m42987b(C11947r.m43045l(C20658b.class)).m42991f(new InterfaceC11937h() { // from class: r40.c
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return FirebasePerfRegistrar.providesFirebasePerformance(interfaceC11934e);
            }
        }).m42989d(), C11932c.m42972e(C20658b.class).m42993h(EARLY_LIBRARY_NAME).m42987b(C11947r.m43045l(C12096f.class)).m42987b(C11947r.m43043j(AbstractC12157n.class)).m42987b(C11947r.m43044k(qualifiedM42953a)).m42990e().m42991f(new InterfaceC11937h() { // from class: r40.d
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return FirebasePerfRegistrar.m43674b(qualifiedM42953a, interfaceC11934e);
            }
        }).m42989d(), AbstractC14162h.m50096b(LIBRARY_NAME, "21.0.5"));
    }
}
