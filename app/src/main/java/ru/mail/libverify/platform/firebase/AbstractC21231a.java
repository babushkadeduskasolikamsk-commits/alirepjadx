package ru.mail.libverify.platform.firebase;

import android.content.Context;
import android.content.Intent;
import java.util.Map;
import jg0.InterfaceC17502a;
import jg0.InterfaceC17503b;
import jg0.InterfaceC17505d;
import jg0.InterfaceC17506e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import lg0.C18924b;
import mg0.C19169c;
import ng0.C19463c;
import og0.C19662a;
import ru.mail.libverify.platform.firebase.AbstractC21231a;
import ru.mail.libverify.platform.firebase.FirebaseCoreService;

/* renamed from: ru.mail.libverify.platform.firebase.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21231a {

    /* renamed from: a */
    public static InterfaceC17503b f63041a;

    /* renamed from: c */
    public static InterfaceC17502a f63043c;

    /* renamed from: e */
    public static InterfaceC17505d f63045e;

    /* renamed from: b */
    public static final Lazy f63042b = LazyKt.lazy(b.f63051a);

    /* renamed from: d */
    public static final a f63044d = new a();

    /* renamed from: f */
    public static final InterfaceC17505d f63046f = new InterfaceC17505d() { // from class: kg0.a
        @Override // jg0.InterfaceC17505d
        /* renamed from: a */
        public final void mo52100a(Context context, Intent intent) {
            AbstractC21231a.m68294a(context, intent);
        }
    };

    /* renamed from: g */
    public static final C19662a f63047g = new C19662a();

    /* renamed from: h */
    public static final Lazy f63048h = LazyKt.lazy(c.f63052a);

    /* renamed from: i */
    public static final Lazy f63049i = LazyKt.lazy(e.f63054a);

    /* renamed from: j */
    public static final Lazy f63050j = LazyKt.lazy(d.f63053a);

    /* renamed from: ru.mail.libverify.platform.firebase.a$a */
    public static final class a implements InterfaceC17502a {
        @Override // jg0.InterfaceC17502a
        /* renamed from: a */
        public final void mo52123a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // jg0.InterfaceC17502a
        /* renamed from: b */
        public final void mo52124b(Context context, String str, Map data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
        }
    }

    /* renamed from: ru.mail.libverify.platform.firebase.a$b */
    public static final class b extends Lambda implements Function0<InterfaceC17503b> {

        /* renamed from: a */
        public static final b f63051a = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final InterfaceC17503b invoke() {
            return new C21232b();
        }
    }

    /* renamed from: ru.mail.libverify.platform.firebase.a$c */
    public static final class c extends Lambda implements Function0<C19169c> {

        /* renamed from: a */
        public static final c f63052a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C19169c invoke() {
            FirebaseCoreService.INSTANCE.getClass();
            return new C19169c(FirebaseCoreService.Companion.m68293a());
        }
    }

    /* renamed from: ru.mail.libverify.platform.firebase.a$d */
    public static final class d extends Lambda implements Function0<InterfaceC17506e> {

        /* renamed from: a */
        public static final d f63053a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final InterfaceC17506e invoke() {
            return new C18924b();
        }
    }

    /* renamed from: ru.mail.libverify.platform.firebase.a$e */
    public static final class e extends Lambda implements Function0<C19463c> {

        /* renamed from: a */
        public static final e f63054a = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C19463c invoke() {
            return new C19463c();
        }
    }

    /* renamed from: a */
    public static final void m68294a(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(intent, "<anonymous parameter 1>");
    }
}
