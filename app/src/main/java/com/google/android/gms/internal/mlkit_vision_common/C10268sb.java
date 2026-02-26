package com.google.android.gms.internal.mlkit_vision_common;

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

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.sb */
/* loaded from: classes5.dex */
public final class C10268sb implements InterfaceC10099fb {

    /* renamed from: a */
    public InterfaceC17676b f31049a;

    /* renamed from: b */
    public final InterfaceC17676b f31050b;

    /* renamed from: c */
    public final AbstractC10125hb f31051c;

    public C10268sb(Context context, AbstractC10125hb abstractC10125hb) {
        this.f31051c = abstractC10125hb;
        C23454a c23454a = C23454a.f69881g;
        C3490u.m15452f(context);
        final InterfaceC23277i interfaceC23277iM15455g = C3490u.m15450c().m15455g(c23454a);
        if (c23454a.mo15419a().contains(C23271c.m73650b("json"))) {
            this.f31049a = new C11950u(new InterfaceC17676b() { // from class: com.google.android.gms.internal.mlkit_vision_common.pb
                @Override // k40.InterfaceC17676b
                public final Object get() {
                    return interfaceC23277iM15455g.mo15443a("FIREBASE_ML_SDK", byte[].class, C23271c.m73650b("json"), new InterfaceC23275g() { // from class: com.google.android.gms.internal.mlkit_vision_common.rb
                        @Override // p797yy.InterfaceC23275g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f31050b = new C11950u(new InterfaceC17676b() { // from class: com.google.android.gms.internal.mlkit_vision_common.qb
            @Override // k40.InterfaceC17676b
            public final Object get() {
                return interfaceC23277iM15455g.mo15443a("FIREBASE_ML_SDK", byte[].class, C23271c.m73650b("proto"), new InterfaceC23275g() { // from class: com.google.android.gms.internal.mlkit_vision_common.ob
                    @Override // p797yy.InterfaceC23275g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    /* renamed from: b */
    public static AbstractC23272d m36586b(AbstractC10125hb abstractC10125hb, InterfaceC10086eb interfaceC10086eb) {
        return AbstractC23272d.m73654h(interfaceC10086eb.mo36529b(abstractC10125hb.mo36522a(), false));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.InterfaceC10099fb
    /* renamed from: a */
    public final void mo36545a(InterfaceC10086eb interfaceC10086eb) {
        if (this.f31051c.mo36522a() != 0) {
            ((InterfaceC23276h) this.f31050b.get()).mo15446a(m36586b(this.f31051c, interfaceC10086eb));
            return;
        }
        InterfaceC17676b interfaceC17676b = this.f31049a;
        if (interfaceC17676b != null) {
            ((InterfaceC23276h) interfaceC17676b.get()).mo15446a(m36586b(this.f31051c, interfaceC10086eb));
        }
    }
}
