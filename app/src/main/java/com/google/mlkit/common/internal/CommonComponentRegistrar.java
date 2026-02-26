package com.google.mlkit.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzao;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.mlkit.common.internal.model.zzg;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.RemoteModelManager;
import com.google.mlkit.common.sdkinternal.C12456a;
import com.google.mlkit.common.sdkinternal.C12457b;
import com.google.mlkit.common.sdkinternal.C12459d;
import com.google.mlkit.common.sdkinternal.C12462g;
import com.google.mlkit.common.sdkinternal.C12463h;
import com.google.mlkit.common.sdkinternal.C12465j;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import java.util.List;

@KeepForSdk
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return zzao.zzk(C12465j.f37445b, C11932c.m42972e(ModelFileHelper.class).m42987b(C11947r.m43045l(C12462g.class)).m42991f(new InterfaceC11937h() { // from class: o50.a
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return new ModelFileHelper((C12462g) interfaceC11934e.mo42959a(C12462g.class));
            }
        }).m42989d(), C11932c.m42972e(C12463h.class).m42991f(new InterfaceC11937h() { // from class: o50.b
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return new C12463h();
            }
        }).m42989d(), C11932c.m42972e(RemoteModelManager.class).m42987b(C11947r.m43048o(RemoteModelManager.RemoteModelManagerRegistration.class)).m42991f(new InterfaceC11937h() { // from class: o50.c
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return new RemoteModelManager(interfaceC11934e.mo42964f(RemoteModelManager.RemoteModelManagerRegistration.class));
            }
        }).m42989d(), C11932c.m42972e(C12459d.class).m42987b(C11947r.m43047n(C12463h.class)).m42991f(new InterfaceC11937h() { // from class: o50.d
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return new C12459d(interfaceC11934e.mo42965g(C12463h.class));
            }
        }).m42989d(), C11932c.m42972e(C12456a.class).m42991f(new InterfaceC11937h() { // from class: o50.e
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return C12456a.m44879a();
            }
        }).m42989d(), C11932c.m42972e(C12457b.class).m42987b(C11947r.m43045l(C12456a.class)).m42991f(new InterfaceC11937h() { // from class: o50.f
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return new C12457b((C12456a) interfaceC11934e.mo42959a(C12456a.class));
            }
        }).m42989d(), C11932c.m42972e(zzg.class).m42987b(C11947r.m43045l(C12462g.class)).m42991f(new InterfaceC11937h() { // from class: o50.g
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return new zzg((C12462g) interfaceC11934e.mo42959a(C12462g.class));
            }
        }).m42989d(), C11932c.m42975m(RemoteModelManager.RemoteModelManagerRegistration.class).m42987b(C11947r.m43047n(zzg.class)).m42991f(new InterfaceC11937h() { // from class: o50.h
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return new RemoteModelManager.RemoteModelManagerRegistration(CustomRemoteModel.class, interfaceC11934e.mo42965g(zzg.class));
            }
        }).m42989d());
    }
}
