package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.C12096f;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.Qualified;
import com.google.firebase.concurrent.FirebaseExecutors;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import e50.AbstractC14162h;
import i40.AbstractC15312g;
import i40.InterfaceC15313h;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import l40.InterfaceC18858g;

@Keep
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* renamed from: a */
    public static /* synthetic */ InterfaceC18858g m43521a(InterfaceC11934e interfaceC11934e) {
        return new C12101a((C12096f) interfaceC11934e.mo42959a(C12096f.class), interfaceC11934e.mo42965g(InterfaceC15313h.class), (ExecutorService) interfaceC11934e.mo42963e(Qualified.m42953a(Background.class, ExecutorService.class)), FirebaseExecutors.m43087b((Executor) interfaceC11934e.mo42963e(Qualified.m42953a(Blocking.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C11932c> getComponents() {
        return Arrays.asList(C11932c.m42972e(InterfaceC18858g.class).m42993h(LIBRARY_NAME).m42987b(C11947r.m43045l(C12096f.class)).m42987b(C11947r.m43043j(InterfaceC15313h.class)).m42987b(C11947r.m43044k(Qualified.m42953a(Background.class, ExecutorService.class))).m42987b(C11947r.m43044k(Qualified.m42953a(Blocking.class, Executor.class))).m42991f(new InterfaceC11937h() { // from class: l40.h
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return FirebaseInstallationsRegistrar.m43521a(interfaceC11934e);
            }
        }).m42989d(), AbstractC15312g.m53276a(), AbstractC14162h.m50096b(LIBRARY_NAME, "18.0.0"));
    }
}
