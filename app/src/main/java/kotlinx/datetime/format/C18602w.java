package kotlinx.datetime.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.format.InterfaceC18569b;
import kotlinx.datetime.format.InterfaceC18577f;
import kotlinx.datetime.internal.format.C18615d;
import kotlinx.datetime.internal.format.C18617f;
import kotlinx.datetime.internal.format.InterfaceC18625n;

/* renamed from: kotlinx.datetime.format.w */
/* loaded from: classes6.dex */
public final class C18602w extends AbstractC18567a {

    /* renamed from: b */
    public static final b f54040b = new b(null);

    /* renamed from: a */
    public final C18617f f54041a;

    /* renamed from: kotlinx.datetime.format.w$a */
    public static final class a implements InterfaceC18569b, InterfaceC18577f {

        /* renamed from: a */
        public final C18615d f54042a;

        public a(C18615d actualBuilder) {
            Intrinsics.checkNotNullParameter(actualBuilder, "actualBuilder");
            this.f54042a = actualBuilder;
        }

        /* renamed from: B */
        public C18617f m59823B() {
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
            return this.f54042a;
        }

        @Override // kotlinx.datetime.format.InterfaceC18569b
        /* renamed from: b */
        public void mo59639b(String str, Function1 function1) {
            InterfaceC18569b.a.m59643b(this, str, function1);
        }

        @Override // kotlinx.datetime.format.InterfaceC18569b
        /* renamed from: e */
        public void mo59640e(Function1[] function1Arr, Function1 function1) {
            InterfaceC18569b.a.m59642a(this, function1Arr, function1);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: l */
        public void mo59764l(int i11) {
            InterfaceC18577f.a.m59695d(this, i11);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k
        /* renamed from: n */
        public void mo59765n(String str) {
            InterfaceC18569b.a.m59645d(this, str);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: o */
        public void mo59766o(Padding padding) {
            InterfaceC18577f.a.m59693b(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: p */
        public void mo59767p(Padding padding) {
            InterfaceC18577f.a.m59694c(this, padding);
        }

        @Override // kotlinx.datetime.format.InterfaceC18577f
        /* renamed from: q */
        public void mo59691q(InterfaceC18625n structure) {
            Intrinsics.checkNotNullParameter(structure, "structure");
            mo59638a().m59862a(structure);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: s */
        public void mo59769s(int i11, int i12) {
            InterfaceC18577f.a.m59696e(this, i11, i12);
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.d
        /* renamed from: t */
        public void mo59770t(Padding padding) {
            InterfaceC18577f.a.m59692a(this, padding);
        }
    }

    /* renamed from: kotlinx.datetime.format.w$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C18602w m59825a(Function1 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            a aVar = new a(new C18615d());
            block.invoke(aVar);
            return new C18602w(aVar.m59823B());
        }

        public b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18602w(C18617f actualFormat) {
        super(null);
        Intrinsics.checkNotNullParameter(actualFormat, "actualFormat");
        this.f54041a = actualFormat;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: c */
    public C18617f mo59634c() {
        return this.f54041a;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C18598s mo59635d() {
        return LocalTimeFormatKt.f53890b;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C18598s mo59636e(LocalTime value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C18598s c18598s = new C18598s(null, null, null, null, null, null, 63, null);
        c18598s.m59803e(value);
        return c18598s;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public LocalTime mo59637f(C18598s intermediate) {
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        return intermediate.m59804g();
    }
}
