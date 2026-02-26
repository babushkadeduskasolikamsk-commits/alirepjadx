package kotlinx.datetime.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.UtcOffset;
import kotlinx.datetime.format.InterfaceC18569b;
import kotlinx.datetime.format.InterfaceC18575e;
import kotlinx.datetime.internal.format.C18615d;
import kotlinx.datetime.internal.format.C18617f;
import kotlinx.datetime.internal.format.InterfaceC18625n;

/* renamed from: kotlinx.datetime.format.i0 */
/* loaded from: classes6.dex */
public final class C18584i0 extends AbstractC18567a {

    /* renamed from: b */
    public static final b f54002b = new b(null);

    /* renamed from: a */
    public final C18617f f54003a;

    /* renamed from: kotlinx.datetime.format.i0$a */
    public static final class a implements InterfaceC18569b, InterfaceC18575e {

        /* renamed from: a */
        public final C18615d f54004a;

        public a(C18615d actualBuilder) {
            Intrinsics.checkNotNullParameter(actualBuilder, "actualBuilder");
            this.f54004a = actualBuilder;
        }

        @Override // kotlinx.datetime.format.InterfaceC18587k.e
        /* renamed from: A */
        public void mo59755A(Padding padding) {
            InterfaceC18575e.a.m59690d(this, padding);
        }

        /* renamed from: B */
        public C18617f m59779B() {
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
            return this.f54004a;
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

        @Override // kotlinx.datetime.format.InterfaceC18587k.e
        /* renamed from: h */
        public void mo59762h(Padding padding) {
            InterfaceC18575e.a.m59689c(this, padding);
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

        @Override // kotlinx.datetime.format.InterfaceC18587k.e
        /* renamed from: z */
        public void mo59775z(Padding padding) {
            InterfaceC18575e.a.m59688b(this, padding);
        }
    }

    /* renamed from: kotlinx.datetime.format.i0$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C18584i0 m59781a(Function1 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            a aVar = new a(new C18615d());
            block.invoke(aVar);
            return new C18584i0(aVar.m59779B());
        }

        public b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18584i0(C18617f actualFormat) {
        super(null);
        Intrinsics.checkNotNullParameter(actualFormat, "actualFormat");
        this.f54003a = actualFormat;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: c */
    public C18617f mo59634c() {
        return this.f54003a;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C18599t mo59635d() {
        return UtcOffsetFormatKt.f53912d;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C18599t mo59636e(UtcOffset value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C18599t c18599t = new C18599t(null, null, null, null, 15, null);
        c18599t.m59806c(value);
        return c18599t;
    }

    @Override // kotlinx.datetime.format.AbstractC18567a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public UtcOffset mo59637f(C18599t intermediate) {
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        return intermediate.m59807d();
    }
}
