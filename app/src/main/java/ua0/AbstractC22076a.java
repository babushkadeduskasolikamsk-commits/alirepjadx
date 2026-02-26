package ua0;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21831e;

/* renamed from: ua0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC22076a implements InterfaceC20417b {
    public /* synthetic */ AbstractC22076a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: i */
    public static /* synthetic */ void m70403i(AbstractC22076a abstractC22076a, InterfaceC21829c interfaceC21829c, int i11, Object obj, boolean z11, int i12, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i12 & 8) != 0) {
            z11 = true;
        }
        abstractC22076a.mo70411h(interfaceC21829c, i11, obj, z11);
    }

    /* renamed from: a */
    public abstract Object mo70404a();

    /* renamed from: b */
    public abstract int mo70405b(Object obj);

    /* renamed from: c */
    public abstract void mo70406c(Object obj, int i11);

    /* renamed from: d */
    public abstract Iterator mo70407d(Object obj);

    @Override // qa0.InterfaceC20416a
    public Object deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return m70409f(decoder, null);
    }

    /* renamed from: e */
    public abstract int mo70408e(Object obj);

    /* renamed from: f */
    public final Object m70409f(InterfaceC21831e decoder, Object obj) {
        Object objMo70404a;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (obj == null || (objMo70404a = mo70413k(obj)) == null) {
            objMo70404a = mo70404a();
        }
        Object obj2 = objMo70404a;
        int iMo70405b = mo70405b(obj2);
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(getDescriptor());
        if (!interfaceC21829cMo60071b.mo60364n()) {
            while (true) {
                int iMo60093w = interfaceC21829cMo60071b.mo60093w(getDescriptor());
                if (iMo60093w == -1) {
                    break;
                }
                m70403i(this, interfaceC21829cMo60071b, iMo70405b + iMo60093w, obj2, false, 8, null);
            }
        } else {
            mo70410g(interfaceC21829cMo60071b, obj2, iMo70405b, m70412j(interfaceC21829cMo60071b, obj2));
        }
        interfaceC21829cMo60071b.mo60072c(getDescriptor());
        return mo70414l(obj2);
    }

    /* renamed from: g */
    public abstract void mo70410g(InterfaceC21829c interfaceC21829c, Object obj, int i11, int i12);

    /* renamed from: h */
    public abstract void mo70411h(InterfaceC21829c interfaceC21829c, int i11, Object obj, boolean z11);

    /* renamed from: j */
    public final int m70412j(InterfaceC21829c interfaceC21829c, Object obj) {
        int iMo60355A = interfaceC21829c.mo60355A(getDescriptor());
        mo70406c(obj, iMo60355A);
        return iMo60355A;
    }

    /* renamed from: k */
    public abstract Object mo70413k(Object obj);

    /* renamed from: l */
    public abstract Object mo70414l(Object obj);

    public AbstractC22076a() {
    }
}
