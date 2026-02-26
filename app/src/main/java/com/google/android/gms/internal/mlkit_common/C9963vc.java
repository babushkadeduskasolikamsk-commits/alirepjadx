package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import bz.C3490u;
import com.google.firebase.components.C11950u;
import k40.InterfaceC17676b;
import p797yy.AbstractC23272d;
import p797yy.C23271c;
import p797yy.InterfaceC23275g;
import p797yy.InterfaceC23276h;
import p797yy.InterfaceC23277i;
import p831zy.C23454a;

/* renamed from: com.google.android.gms.internal.mlkit_common.vc */
/* loaded from: classes5.dex */
public final class C9963vc implements InterfaceC9733fc {

    /* renamed from: a */
    public InterfaceC17676b f30278a;

    /* renamed from: b */
    public final InterfaceC17676b f30279b;

    /* renamed from: c */
    public final AbstractC9763hc f30280c;

    public C9963vc(Context context, AbstractC9763hc abstractC9763hc) {
        this.f30280c = abstractC9763hc;
        C23454a c23454a = C23454a.f69881g;
        C3490u.m15452f(context);
        final InterfaceC23277i interfaceC23277iM15455g = C3490u.m15450c().m15455g(c23454a);
        if (c23454a.mo15419a().contains(C23271c.m73650b("json"))) {
            this.f30278a = new C11950u(new InterfaceC17676b() { // from class: com.google.android.gms.internal.mlkit_common.sc
                @Override // k40.InterfaceC17676b
                public final Object get() {
                    return interfaceC23277iM15455g.mo15443a("FIREBASE_ML_SDK", byte[].class, C23271c.m73650b("json"), new InterfaceC23275g() { // from class: com.google.android.gms.internal.mlkit_common.uc
                        @Override // p797yy.InterfaceC23275g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f30279b = new C11950u(new InterfaceC17676b() { // from class: com.google.android.gms.internal.mlkit_common.tc
            @Override // k40.InterfaceC17676b
            public final Object get() {
                return interfaceC23277iM15455g.mo15443a("FIREBASE_ML_SDK", byte[].class, C23271c.m73650b("proto"), new InterfaceC23275g() { // from class: com.google.android.gms.internal.mlkit_common.rc
                    @Override // p797yy.InterfaceC23275g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    /* renamed from: b */
    public static AbstractC23272d m36417b(AbstractC9763hc abstractC9763hc, InterfaceC9718ec interfaceC9718ec) {
        return AbstractC23272d.m73654h(interfaceC9718ec.mo36332b(abstractC9763hc.mo36252a(), false));
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC9733fc
    /* renamed from: a */
    public final void mo36338a(InterfaceC9718ec interfaceC9718ec) {
        if (this.f30280c.mo36252a() != 0) {
            ((InterfaceC23276h) this.f30279b.get()).mo15446a(m36417b(this.f30280c, interfaceC9718ec));
            return;
        }
        InterfaceC17676b interfaceC17676b = this.f30278a;
        if (interfaceC17676b != null) {
            ((InterfaceC23276h) interfaceC17676b.get()).mo15446a(m36417b(this.f30280c, interfaceC9718ec));
        }
    }
}
