package kotlinx.datetime.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.format.InterfaceC18569b;
import kotlinx.datetime.format.InterfaceC18573d;
import kotlinx.datetime.format.InterfaceC18575e;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.internal.format.C18615d;
import kotlinx.datetime.internal.format.C18616e;
import kotlinx.datetime.internal.format.C18617f;
import kotlinx.datetime.internal.format.InterfaceC18625n;

/* renamed from: kotlinx.datetime.format.i */
/* loaded from: classes6.dex */
public final class C18583i extends AbstractC18567a {

    /* renamed from: a */
    public final C18617f f54000a;

    /* renamed from: kotlinx.datetime.format.i$a */
    public static final class a implements InterfaceC18569b, InterfaceC18573d, InterfaceC18575e, InterfaceC18587k.c {

        /* renamed from: a */
        public final C18615d f54001a;

        public a(C18615d actualBuilder) {
            Intrinsics.checkNotNullParameter(actualBuilder, "actualBuilder");
            this.f54001a = actualBuilder;
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.e
        /* renamed from: A */
        public void mo59755A(Padding padding) {
            InterfaceC18575e.a.m59690d(this, padding);
        }

        /* renamed from: B */
        public C18617f m59756B() {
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
            return this.f54001a;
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

        @Override // kotlinx.datetime.format.InterfaceC18587k.c
        /* renamed from: d */
        public void mo59759d() {
            mo59638a().m59862a(new C18616e(new C18574d0(TimeZone.INSTANCE.m59529b())));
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

        @Override // kotlinx.datetime.format.InterfaceC18587k.e
        /* renamed from: h */
        public void mo59762h(Padding padding) {
            InterfaceC18575e.a.m59689c(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18573d
        /* renamed from: i */
        public void mo59670i(InterfaceC18625n structure) {
            Intrinsics.checkNotNullParameter(structure, "structure");
            mo59638a().m59862a(structure);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.e
        /* renamed from: j */
        public void mo59763j(InterfaceC18585j interfaceC18585j) {
            InterfaceC18575e.a.m59687a(this, interfaceC18585j);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: l */
        public void mo59764l(int i11) {
            InterfaceC18573d.a.m59681k(this, i11);
        }

        @Override // kotlinx.datetime.format.InterfaceC18575e
        /* renamed from: m */
        public void mo59686m(InterfaceC18625n structure) {
            Intrinsics.checkNotNullParameter(structure, "structure");
            mo59638a().m59862a(structure);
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

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: u */
        public void mo59771u(DayOfWeekNames dayOfWeekNames) {
            InterfaceC18573d.a.m59675e(this, dayOfWeekNames);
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

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: x */
        public void mo59774x(MonthNames monthNames) {
            InterfaceC18573d.a.m59678h(this, monthNames);
        }

        @Override // kotlinx.datetime.format.InterfaceC18571c
        /* renamed from: y */
        public void mo59646y(InterfaceC18625n interfaceC18625n) {
            InterfaceC18573d.a.m59671a(this, interfaceC18625n);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.e
        /* renamed from: z */
        public void mo59775z(Padding padding) {
            InterfaceC18575e.a.m59688b(this, padding);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18583i(C18617f actualFormat) {
        super(null);
        Intrinsics.checkNotNullParameter(actualFormat, "actualFormat");
        this.f54000a = actualFormat;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: c */
    public C18617f mo59634c() {
        return this.f54000a;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C18581h mo59635d() {
        return DateTimeComponentsKt.f53879b;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C18581h mo59636e(DateTimeComponents value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value.m59566a();
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public DateTimeComponents mo59637f(C18581h intermediate) {
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        return new DateTimeComponents(intermediate);
    }
}
