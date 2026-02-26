package kotlinx.datetime.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.format.InterfaceC18569b;
import kotlinx.datetime.format.InterfaceC18573d;
import kotlinx.datetime.internal.format.C18615d;
import kotlinx.datetime.internal.format.C18617f;
import kotlinx.datetime.internal.format.InterfaceC18625n;

/* renamed from: kotlinx.datetime.format.v */
/* loaded from: classes6.dex */
public final class C18601v extends AbstractC18567a {

    /* renamed from: b */
    public static final b f54037b = new b(null);

    /* renamed from: a */
    public final C18617f f54038a;

    /* renamed from: kotlinx.datetime.format.v$a */
    public static final class a implements InterfaceC18569b, InterfaceC18573d {

        /* renamed from: a */
        public final C18615d f54039a;

        public a(C18615d actualBuilder) {
            Intrinsics.checkNotNullParameter(actualBuilder, "actualBuilder");
            this.f54039a = actualBuilder;
        }

        /* renamed from: B */
        public C18617f m59817B() {
            return InterfaceC18569b.a.m59644c(this);
        }

        @Override // kotlinx.datetime.format.InterfaceC18569b
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public a mo59641k() {
            return new a(new C18615d());
        }

        @Override // kotlinx.datetime.format.InterfaceC18569b
        /* renamed from: a */
        public C18615d mo59638a() {
            return this.f54039a;
        }

        @Override // kotlinx.datetime.format.InterfaceC18569b
        /* renamed from: b */
        public void mo59639b(String str, Function1 function1) {
            InterfaceC18569b.a.m59643b(this, str, function1);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: c */
        public void mo59758c(Padding padding) {
            InterfaceC18573d.a.m59679i(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18569b
        /* renamed from: e */
        public void mo59640e(Function1[] function1Arr, Function1 function1) {
            InterfaceC18569b.a.m59642a(this, function1Arr, function1);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: f */
        public void mo59760f(InterfaceC18585j interfaceC18585j) {
            InterfaceC18573d.a.m59673c(this, interfaceC18585j);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: g */
        public void mo59761g(int i11) {
            InterfaceC18573d.a.m59685o(this, i11);
        }

        @Override // kotlinx.datetime.format.InterfaceC18573d
        /* renamed from: i */
        public void mo59670i(InterfaceC18625n structure) {
            Intrinsics.checkNotNullParameter(structure, "structure");
            mo59638a().m59862a(structure);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: l */
        public void mo59764l(int i11) {
            InterfaceC18573d.a.m59681k(this, i11);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k
        /* renamed from: n */
        public void mo59765n(String str) {
            InterfaceC18569b.a.m59645d(this, str);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: o */
        public void mo59766o(Padding padding) {
            InterfaceC18573d.a.m59677g(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: p */
        public void mo59767p(Padding padding) {
            InterfaceC18573d.a.m59680j(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18577f
        /* renamed from: q */
        public void mo59691q(InterfaceC18625n interfaceC18625n) {
            InterfaceC18573d.a.m59672b(this, interfaceC18625n);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: r */
        public void mo59768r(Padding padding) {
            InterfaceC18573d.a.m59684n(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: s */
        public void mo59769s(int i11, int i12) {
            InterfaceC18573d.a.m59682l(this, i11, i12);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: t */
        public void mo59770t(Padding padding) {
            InterfaceC18573d.a.m59676f(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: v */
        public void mo59772v(InterfaceC18585j interfaceC18585j) {
            InterfaceC18573d.a.m59683m(this, interfaceC18585j);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: w */
        public void mo59773w(Padding padding) {
            InterfaceC18573d.a.m59674d(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18571c
        /* renamed from: y */
        public void mo59646y(InterfaceC18625n interfaceC18625n) {
            InterfaceC18573d.a.m59671a(this, interfaceC18625n);
        }
    }

    /* renamed from: kotlinx.datetime.format.v$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C18601v m59819a(Function1 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            a aVar = new a(new C18615d());
            block.invoke(aVar);
            return new C18601v(aVar.m59817B());
        }

        public b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18601v(C18617f actualFormat) {
        super(null);
        Intrinsics.checkNotNullParameter(actualFormat, "actualFormat");
        this.f54038a = actualFormat;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: c */
    public C18617f mo59634c() {
        return this.f54038a;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C18597r mo59635d() {
        return LocalDateTimeFormatKt.f53888b;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C18597r mo59636e(LocalDateTime value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C18597r c18597r = new C18597r(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        c18597r.m59800g(value);
        return c18597r;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public LocalDateTime mo59637f(C18597r intermediate) {
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        return intermediate.m59801h();
    }
}
