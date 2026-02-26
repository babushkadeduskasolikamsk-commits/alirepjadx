package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.C12096f;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.Qualified;
import e50.AbstractC14162h;
import h50.InterfaceC15049a;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import l40.InterfaceC18858g;
import n30.C19373a;
import p30.InterfaceC20048a;

@Keep
/* loaded from: classes.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* renamed from: a */
    public static /* synthetic */ C12264r m44140a(Qualified qualified, InterfaceC11934e interfaceC11934e) {
        return new C12264r((Context) interfaceC11934e.mo42959a(Context.class), (ScheduledExecutorService) interfaceC11934e.mo42963e(qualified), (C12096f) interfaceC11934e.mo42959a(C12096f.class), (InterfaceC18858g) interfaceC11934e.mo42959a(InterfaceC18858g.class), ((C19373a) interfaceC11934e.mo42959a(C19373a.class)).m62103b("frc"), interfaceC11934e.mo42965g(InterfaceC20048a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C11932c> getComponents() {
        final Qualified qualifiedM42953a = Qualified.m42953a(Blocking.class, ScheduledExecutorService.class);
        return Arrays.asList(C11932c.m42973f(C12264r.class, InterfaceC15049a.class).m42993h(LIBRARY_NAME).m42987b(C11947r.m43045l(Context.class)).m42987b(C11947r.m43044k(qualifiedM42953a)).m42987b(C11947r.m43045l(C12096f.class)).m42987b(C11947r.m43045l(InterfaceC18858g.class)).m42987b(C11947r.m43045l(C19373a.class)).m42987b(C11947r.m43043j(InterfaceC20048a.class)).m42991f(new InterfaceC11937h() { // from class: com.google.firebase.remoteconfig.t
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return RemoteConfigRegistrar.m44140a(qualifiedM42953a, interfaceC11934e);
            }
        }).m42990e().m42989d(), AbstractC14162h.m50096b(LIBRARY_NAME, "22.1.2"));
    }
}
