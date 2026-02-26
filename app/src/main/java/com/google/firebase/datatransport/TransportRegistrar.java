package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import bz.C3490u;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.Qualified;
import com.google.firebase.datatransport.TransportRegistrar;
import e50.AbstractC14162h;
import java.util.Arrays;
import java.util.List;
import p797yy.InterfaceC23277i;
import p831zy.C23454a;

@Keep
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* renamed from: a */
    public static /* synthetic */ InterfaceC23277i m43445a(InterfaceC11934e interfaceC11934e) {
        C3490u.m15452f((Context) interfaceC11934e.mo42959a(Context.class));
        return C3490u.m15450c().m15455g(C23454a.f69881g);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC23277i m43446b(InterfaceC11934e interfaceC11934e) {
        C3490u.m15452f((Context) interfaceC11934e.mo42959a(Context.class));
        return C3490u.m15450c().m15455g(C23454a.f69882h);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC23277i m43447c(InterfaceC11934e interfaceC11934e) {
        C3490u.m15452f((Context) interfaceC11934e.mo42959a(Context.class));
        return C3490u.m15450c().m15455g(C23454a.f69882h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<C11932c> getComponents() {
        return Arrays.asList(C11932c.m42972e(InterfaceC23277i.class).m42993h(LIBRARY_NAME).m42987b(C11947r.m43045l(Context.class)).m42991f(new InterfaceC11937h() { // from class: c40.a
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return TransportRegistrar.m43447c(interfaceC11934e);
            }
        }).m42989d(), C11932c.m42970c(Qualified.m42953a(LegacyTransportBackend.class, InterfaceC23277i.class)).m42987b(C11947r.m43045l(Context.class)).m42991f(new InterfaceC11937h() { // from class: c40.b
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return TransportRegistrar.m43446b(interfaceC11934e);
            }
        }).m42989d(), C11932c.m42970c(Qualified.m42953a(TransportBackend.class, InterfaceC23277i.class)).m42987b(C11947r.m43045l(Context.class)).m42991f(new InterfaceC11937h() { // from class: c40.c
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return TransportRegistrar.m43445a(interfaceC11934e);
            }
        }).m42989d(), AbstractC14162h.m50096b(LIBRARY_NAME, "19.0.0"));
    }
}
