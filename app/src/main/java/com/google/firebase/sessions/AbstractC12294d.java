package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.C12096f;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import com.google.firebase.sessions.settings.C12328c;
import com.google.firebase.sessions.settings.C12329d;
import com.google.firebase.sessions.settings.C12330e;
import com.google.firebase.sessions.settings.C12332g;
import com.google.firebase.sessions.settings.C12333h;
import com.google.firebase.sessions.settings.SessionsSettings;
import ia0.InterfaceC15348a;
import k40.InterfaceC17676b;
import k50.AbstractC17681d;
import k50.C17678a;
import k50.C17680c;
import k50.InterfaceC17679b;
import kotlin.coroutines.CoroutineContext;
import l40.InterfaceC18858g;

/* renamed from: com.google.firebase.sessions.d */
/* loaded from: classes5.dex */
public abstract class AbstractC12294d {

    /* renamed from: com.google.firebase.sessions.d$b */
    public static final class b implements FirebaseSessionsComponent.InterfaceC12273a {

        /* renamed from: a */
        public Context f36982a;

        /* renamed from: b */
        public CoroutineContext f36983b;

        /* renamed from: c */
        public CoroutineContext f36984c;

        /* renamed from: d */
        public C12096f f36985d;

        /* renamed from: e */
        public InterfaceC18858g f36986e;

        /* renamed from: f */
        public InterfaceC17676b f36987f;

        public b() {
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent.InterfaceC12273a
        public FirebaseSessionsComponent build() {
            AbstractC17681d.m57603a(this.f36982a, Context.class);
            AbstractC17681d.m57603a(this.f36983b, CoroutineContext.class);
            AbstractC17681d.m57603a(this.f36984c, CoroutineContext.class);
            AbstractC17681d.m57603a(this.f36985d, C12096f.class);
            AbstractC17681d.m57603a(this.f36986e, InterfaceC18858g.class);
            AbstractC17681d.m57603a(this.f36987f, InterfaceC17676b.class);
            return new c(this.f36982a, this.f36983b, this.f36984c, this.f36985d, this.f36986e, this.f36987f);
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent.InterfaceC12273a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public b mo44348f(Context context) {
            this.f36982a = (Context) AbstractC17681d.m57604b(context);
            return this;
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent.InterfaceC12273a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public b mo44345c(CoroutineContext coroutineContext) {
            this.f36983b = (CoroutineContext) AbstractC17681d.m57604b(coroutineContext);
            return this;
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent.InterfaceC12273a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public b mo44347e(CoroutineContext coroutineContext) {
            this.f36984c = (CoroutineContext) AbstractC17681d.m57604b(coroutineContext);
            return this;
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent.InterfaceC12273a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public b mo44346d(C12096f c12096f) {
            this.f36985d = (C12096f) AbstractC17681d.m57604b(c12096f);
            return this;
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent.InterfaceC12273a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public b mo44344b(InterfaceC18858g interfaceC18858g) {
            this.f36986e = (InterfaceC18858g) AbstractC17681d.m57604b(interfaceC18858g);
            return this;
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent.InterfaceC12273a
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public b mo44343a(InterfaceC17676b interfaceC17676b) {
            this.f36987f = (InterfaceC17676b) AbstractC17681d.m57604b(interfaceC17676b);
            return this;
        }
    }

    /* renamed from: com.google.firebase.sessions.d$c */
    public static final class c implements FirebaseSessionsComponent {

        /* renamed from: a */
        public final c f36988a;

        /* renamed from: b */
        public InterfaceC15348a f36989b;

        /* renamed from: c */
        public InterfaceC15348a f36990c;

        /* renamed from: d */
        public InterfaceC15348a f36991d;

        /* renamed from: e */
        public InterfaceC15348a f36992e;

        /* renamed from: f */
        public InterfaceC15348a f36993f;

        /* renamed from: g */
        public InterfaceC15348a f36994g;

        /* renamed from: h */
        public InterfaceC15348a f36995h;

        /* renamed from: i */
        public InterfaceC15348a f36996i;

        /* renamed from: j */
        public InterfaceC15348a f36997j;

        /* renamed from: k */
        public InterfaceC15348a f36998k;

        /* renamed from: l */
        public InterfaceC15348a f36999l;

        /* renamed from: m */
        public InterfaceC15348a f37000m;

        /* renamed from: n */
        public InterfaceC15348a f37001n;

        /* renamed from: o */
        public InterfaceC15348a f37002o;

        /* renamed from: p */
        public InterfaceC15348a f37003p;

        /* renamed from: q */
        public InterfaceC15348a f37004q;

        /* renamed from: r */
        public InterfaceC15348a f37005r;

        /* renamed from: s */
        public InterfaceC15348a f37006s;

        /* renamed from: t */
        public InterfaceC15348a f37007t;

        /* renamed from: u */
        public InterfaceC15348a f37008u;

        /* renamed from: v */
        public InterfaceC15348a f37009v;

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent
        /* renamed from: a */
        public C12295d0 mo44333a() {
            return (C12295d0) this.f37009v.get();
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent
        /* renamed from: b */
        public SessionsSettings mo44334b() {
            return (SessionsSettings) this.f36999l.get();
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent
        /* renamed from: c */
        public InterfaceC12291b0 mo44335c() {
            return (InterfaceC12291b0) this.f37006s.get();
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent
        /* renamed from: d */
        public FirebaseSessions mo44336d() {
            return (FirebaseSessions) this.f37001n.get();
        }

        @Override // com.google.firebase.sessions.FirebaseSessionsComponent
        /* renamed from: e */
        public InterfaceC12338w mo44337e() {
            return (InterfaceC12338w) this.f37003p.get();
        }

        /* renamed from: f */
        public final void m44440f(Context context, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, C12096f c12096f, InterfaceC18858g interfaceC18858g, InterfaceC17676b interfaceC17676b) {
            this.f36989b = C17680c.m57602a(c12096f);
            InterfaceC17679b interfaceC17679bM57602a = C17680c.m57602a(context);
            this.f36990c = interfaceC17679bM57602a;
            this.f36991d = C17678a.m57600b(C12328c.m44524a(interfaceC17679bM57602a));
            this.f36992e = C17680c.m57602a(coroutineContext);
            this.f36993f = C17680c.m57602a(interfaceC18858g);
            InterfaceC15348a interfaceC15348aM57600b = C17678a.m57600b(C12308k.m44471b(this.f36989b));
            this.f36994g = interfaceC15348aM57600b;
            this.f36995h = C17678a.m57600b(C12329d.m44527a(interfaceC15348aM57600b, this.f36992e));
            InterfaceC15348a interfaceC15348aM57600b2 = C17678a.m57600b(C12310l.m44474a(this.f36990c));
            this.f36996i = interfaceC15348aM57600b2;
            InterfaceC15348a interfaceC15348aM57600b3 = C17678a.m57600b(C12333h.m44541a(interfaceC15348aM57600b2));
            this.f36997j = interfaceC15348aM57600b3;
            InterfaceC15348a interfaceC15348aM57600b4 = C17678a.m57600b(C12330e.m44530a(this.f36992e, this.f36993f, this.f36994g, this.f36995h, interfaceC15348aM57600b3));
            this.f36998k = interfaceC15348aM57600b4;
            this.f36999l = C17678a.m57600b(C12332g.m44538a(this.f36991d, interfaceC15348aM57600b4));
            InterfaceC15348a interfaceC15348aM57600b5 = C17678a.m57600b(C12305i0.m44466a(this.f36990c));
            this.f37000m = interfaceC15348aM57600b5;
            this.f37001n = C17678a.m57600b(C12320s.m44489a(this.f36989b, this.f36999l, this.f36992e, interfaceC15348aM57600b5));
            InterfaceC15348a interfaceC15348aM57600b6 = C17678a.m57600b(C12312m.m44477a(this.f36990c));
            this.f37002o = interfaceC15348aM57600b6;
            this.f37003p = C17678a.m57600b(C12339x.m44557a(this.f36992e, interfaceC15348aM57600b6));
            InterfaceC17679b interfaceC17679bM57602a2 = C17680c.m57602a(interfaceC17676b);
            this.f37004q = interfaceC17679bM57602a2;
            InterfaceC15348a interfaceC15348aM57600b7 = C17678a.m57600b(C12304i.m44463a(interfaceC17679bM57602a2));
            this.f37005r = interfaceC15348aM57600b7;
            this.f37006s = C17678a.m57600b(C12293c0.m44430a(this.f36989b, this.f36993f, this.f36999l, interfaceC15348aM57600b7, this.f36992e));
            this.f37007t = C17678a.m57600b(C12314n.m44480a());
            InterfaceC15348a interfaceC15348aM57600b8 = C17678a.m57600b(C12316o.m44484a());
            this.f37008u = interfaceC15348aM57600b8;
            this.f37009v = C17678a.m57600b(C12297e0.m44448a(this.f37007t, interfaceC15348aM57600b8));
        }

        public c(Context context, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, C12096f c12096f, InterfaceC18858g interfaceC18858g, InterfaceC17676b interfaceC17676b) {
            this.f36988a = this;
            m44440f(context, coroutineContext, coroutineContext2, c12096f, interfaceC18858g, interfaceC17676b);
        }
    }

    /* renamed from: a */
    public static FirebaseSessionsComponent.InterfaceC12273a m44433a() {
        return new b();
    }
}
