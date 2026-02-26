package kotlinx.datetime.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.format.InterfaceC18569b;
import kotlinx.datetime.format.InterfaceC18571c;
import kotlinx.datetime.internal.format.C18615d;
import kotlinx.datetime.internal.format.C18617f;
import kotlinx.datetime.internal.format.InterfaceC18625n;

/* renamed from: kotlinx.datetime.format.u */
/* loaded from: classes6.dex */
public final class C18600u extends AbstractC18567a {

    /* renamed from: b */
    public static final b f54034b = new b(null);

    /* renamed from: a */
    public final C18617f f54035a;

    /* renamed from: kotlinx.datetime.format.u$a */
    public static final class a implements InterfaceC18569b, InterfaceC18571c {

        /* renamed from: a */
        public final C18615d f54036a;

        public a(C18615d actualBuilder) {
            Intrinsics.checkNotNullParameter(actualBuilder, "actualBuilder");
            this.f54036a = actualBuilder;
        }

        /* renamed from: B */
        public C18617f m59811B() {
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
            return this.f54036a;
        }

        @Override // kotlinx.datetime.format.InterfaceC18569b
        /* renamed from: b */
        public void mo59639b(String str, Function1 function1) {
            InterfaceC18569b.a.m59643b(this, str, function1);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: c */
        public void mo59758c(Padding padding) {
            InterfaceC18571c.a.m59651e(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18569b
        /* renamed from: e */
        public void mo59640e(Function1[] function1Arr, Function1 function1) {
            InterfaceC18569b.a.m59642a(this, function1Arr, function1);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: g */
        public void mo59761g(int i11) {
            InterfaceC18571c.a.m59653g(this, i11);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k
        /* renamed from: n */
        public void mo59765n(String str) {
            InterfaceC18569b.a.m59645d(this, str);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: r */
        public void mo59768r(Padding padding) {
            InterfaceC18571c.a.m59652f(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.a
        /* renamed from: w */
        public void mo59773w(Padding padding) {
            InterfaceC18571c.a.m59648b(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18571c
        /* renamed from: y */
        public void mo59646y(InterfaceC18625n structure) {
            Intrinsics.checkNotNullParameter(structure, "structure");
            mo59638a().m59862a(structure);
        }
    }

    /* renamed from: kotlinx.datetime.format.u$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final InterfaceC18585j m59813a(Function1 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            a aVar = new a(new C18615d());
            block.invoke(aVar);
            return new C18600u(aVar.m59811B());
        }

        public b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18600u(C18617f actualFormat) {
        super(null);
        Intrinsics.checkNotNullParameter(actualFormat, "actualFormat");
        this.f54035a = actualFormat;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: c */
    public C18617f mo59634c() {
        return this.f54035a;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C18596q mo59635d() {
        return LocalDateFormatKt.f53886c;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C18596q mo59636e(LocalDate value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C18596q c18596q = new C18596q(null, null, null, null, 15, null);
        c18596q.m59797b(value);
        return c18596q;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public LocalDate mo59637f(C18596q intermediate) {
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        return intermediate.m59798c();
    }
}
