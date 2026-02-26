package com.google.firebase.sessions;

import k40.InterfaceC17676b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import p797yy.AbstractC23272d;
import p797yy.C23271c;
import p797yy.InterfaceC23275g;
import p797yy.InterfaceC23277i;

/* renamed from: com.google.firebase.sessions.g */
/* loaded from: classes5.dex */
public final class C12300g implements InterfaceC12302h {

    /* renamed from: b */
    public static final a f37029b = new a(null);

    /* renamed from: a */
    public final InterfaceC17676b f37030a;

    /* renamed from: com.google.firebase.sessions.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C12300g(InterfaceC17676b transportFactoryProvider) {
        Intrinsics.checkNotNullParameter(transportFactoryProvider, "transportFactoryProvider");
        this.f37030a = transportFactoryProvider;
    }

    @Override // com.google.firebase.sessions.InterfaceC12302h
    /* renamed from: a */
    public void mo44459a(C12341z sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        ((InterfaceC23277i) this.f37030a.get()).mo15443a("FIREBASE_APPQUALITY_SESSION", C12341z.class, C23271c.m73650b("json"), new InterfaceC23275g() { // from class: com.google.firebase.sessions.f
            @Override // p797yy.InterfaceC23275g
            public final Object apply(Object obj) {
                return this.f37021a.m44460c((C12341z) obj);
            }
        }).mo15446a(AbstractC23272d.m73652f(sessionEvent));
    }

    /* renamed from: c */
    public final byte[] m44460c(C12341z c12341z) {
        String strMo50071b = C12287a0.f36926a.m44406c().mo50071b(c12341z);
        Intrinsics.checkNotNullExpressionValue(strMo50071b, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        c12341z.m44565b().name();
        byte[] bytes = strMo50071b.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }
}
