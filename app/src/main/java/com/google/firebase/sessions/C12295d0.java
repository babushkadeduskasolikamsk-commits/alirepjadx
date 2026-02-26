package com.google.firebase.sessions;

import com.google.firebase.AbstractC12115l;
import com.google.firebase.C11927c;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.google.firebase.sessions.d0 */
/* loaded from: classes5.dex */
public final class C12295d0 {

    /* renamed from: f */
    public static final a f37010f = new a(null);

    /* renamed from: a */
    public final InterfaceC12309k0 f37011a;

    /* renamed from: b */
    public final InterfaceC12313m0 f37012b;

    /* renamed from: c */
    public final String f37013c;

    /* renamed from: d */
    public int f37014d;

    /* renamed from: e */
    public C12340y f37015e;

    /* renamed from: com.google.firebase.sessions.d0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C12295d0 m44444a() {
            return ((FirebaseSessionsComponent) AbstractC12115l.m43625a(C11927c.f36052a).m43497j(FirebaseSessionsComponent.class)).mo44333a();
        }

        public a() {
        }
    }

    public C12295d0(InterfaceC12309k0 timeProvider, InterfaceC12313m0 uuidGenerator) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.f37011a = timeProvider;
        this.f37012b = uuidGenerator;
        this.f37013c = m44442b();
        this.f37014d = -1;
    }

    /* renamed from: a */
    public final C12340y m44441a() {
        int i11 = this.f37014d + 1;
        this.f37014d = i11;
        this.f37015e = new C12340y(i11 == 0 ? this.f37013c : m44442b(), this.f37013c, this.f37014d, this.f37011a.mo44473a());
        return m44443c();
    }

    /* renamed from: b */
    public final String m44442b() {
        String string = this.f37012b.next().toString();
        Intrinsics.checkNotNullExpressionValue(string, "uuidGenerator.next().toString()");
        String lowerCase = StringsKt.replace$default(string, "-", "", false, 4, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* renamed from: c */
    public final C12340y m44443c() {
        C12340y c12340y = this.f37015e;
        if (c12340y != null) {
            return c12340y;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentSession");
        return null;
    }
}
