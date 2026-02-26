package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import e50.AbstractC14162h;
import java.util.Arrays;
import java.util.List;
import n30.C19373a;
import p30.InterfaceC20048a;

@Keep
/* loaded from: classes.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    /* renamed from: a */
    public static /* synthetic */ C19373a m42948a(InterfaceC11934e interfaceC11934e) {
        return new C19373a((Context) interfaceC11934e.mo42959a(Context.class), interfaceC11934e.mo42965g(InterfaceC20048a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C11932c> getComponents() {
        return Arrays.asList(C11932c.m42972e(C19373a.class).m42993h(LIBRARY_NAME).m42987b(C11947r.m43045l(Context.class)).m42987b(C11947r.m43043j(InterfaceC20048a.class)).m42991f(new InterfaceC11937h() { // from class: n30.b
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return AbtRegistrar.m42948a(interfaceC11934e);
            }
        }).m42989d(), AbstractC14162h.m50096b(LIBRARY_NAME, "21.1.1"));
    }
}
