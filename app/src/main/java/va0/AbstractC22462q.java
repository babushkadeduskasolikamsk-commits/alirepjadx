package va0;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import sa0.AbstractC21500n;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: va0.q */
/* loaded from: classes3.dex */
public abstract class AbstractC22462q {

    /* renamed from: va0.q$a */
    public static final class a implements InterfaceC21492f {

        /* renamed from: a */
        public final Lazy f66776a;

        public a(Function0 function0) {
            this.f66776a = LazyKt.lazy(function0);
        }

        /* renamed from: a */
        public final InterfaceC21492f m71736a() {
            return (InterfaceC21492f) this.f66776a.getValue();
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: b */
        public boolean mo68980b() {
            return InterfaceC21492f.a.m68990c(this);
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: c */
        public int mo68981c(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return m71736a().mo68981c(name);
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: d */
        public int mo68982d() {
            return m71736a().mo68982d();
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: e */
        public String mo68983e(int i11) {
            return m71736a().mo68983e(i11);
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: f */
        public List mo68984f(int i11) {
            return m71736a().mo68984f(i11);
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: g */
        public InterfaceC21492f mo68985g(int i11) {
            return m71736a().mo68985g(i11);
        }

        @Override // sa0.InterfaceC21492f
        public List getAnnotations() {
            return InterfaceC21492f.a.m68988a(this);
        }

        @Override // sa0.InterfaceC21492f
        public AbstractC21500n getKind() {
            return m71736a().getKind();
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: h */
        public String mo68986h() {
            return m71736a().mo68986h();
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: i */
        public boolean mo68987i(int i11) {
            return m71736a().mo68987i(i11);
        }

        @Override // sa0.InterfaceC21492f
        public boolean isInline() {
            return InterfaceC21492f.a.m68989b(this);
        }
    }

    /* renamed from: d */
    public static final InterfaceC22452g m71731d(InterfaceC21831e interfaceC21831e) {
        Intrinsics.checkNotNullParameter(interfaceC21831e, "<this>");
        InterfaceC22452g interfaceC22452g = interfaceC21831e instanceof InterfaceC22452g ? (InterfaceC22452g) interfaceC21831e : null;
        if (interfaceC22452g != null) {
            return interfaceC22452g;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + Reflection.getOrCreateKotlinClass(interfaceC21831e.getClass()));
    }

    /* renamed from: e */
    public static final InterfaceC22463r m71732e(InterfaceC21832f interfaceC21832f) {
        Intrinsics.checkNotNullParameter(interfaceC21832f, "<this>");
        InterfaceC22463r interfaceC22463r = interfaceC21832f instanceof InterfaceC22463r ? (InterfaceC22463r) interfaceC21832f : null;
        if (interfaceC22463r != null) {
            return interfaceC22463r;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + Reflection.getOrCreateKotlinClass(interfaceC21832f.getClass()));
    }

    /* renamed from: f */
    public static final InterfaceC21492f m71733f(Function0 function0) {
        return new a(function0);
    }

    /* renamed from: g */
    public static final void m71734g(InterfaceC21831e interfaceC21831e) {
        m71731d(interfaceC21831e);
    }

    /* renamed from: h */
    public static final void m71735h(InterfaceC21832f interfaceC21832f) {
        m71732e(interfaceC21832f);
    }
}
