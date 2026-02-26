package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18454o2;

/* renamed from: kotlinx.coroutines.internal.j0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18408j0 {

    /* renamed from: a */
    public static final C18394c0 f53611a = new C18394c0("NO_THREAD_ELEMENTS");

    /* renamed from: b */
    public static final Function2 f53612b = new Function2() { // from class: kotlinx.coroutines.internal.g0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC18408j0.m59039d(obj, (CoroutineContext.Element) obj2);
        }
    };

    /* renamed from: c */
    public static final Function2 f53613c = new Function2() { // from class: kotlinx.coroutines.internal.h0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC18408j0.m59040e((InterfaceC18454o2) obj, (CoroutineContext.Element) obj2);
        }
    };

    /* renamed from: d */
    public static final Function2 f53614d = new Function2() { // from class: kotlinx.coroutines.internal.i0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC18408j0.m59043h((C18420p0) obj, (CoroutineContext.Element) obj2);
        }
    };

    /* renamed from: d */
    public static final Object m59039d(Object obj, CoroutineContext.Element element) {
        if (!(element instanceof InterfaceC18454o2)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
    }

    /* renamed from: e */
    public static final InterfaceC18454o2 m59040e(InterfaceC18454o2 interfaceC18454o2, CoroutineContext.Element element) {
        if (interfaceC18454o2 != null) {
            return interfaceC18454o2;
        }
        if (element instanceof InterfaceC18454o2) {
            return (InterfaceC18454o2) element;
        }
        return null;
    }

    /* renamed from: f */
    public static final void m59041f(CoroutineContext coroutineContext, Object obj) {
        if (obj == f53611a) {
            return;
        }
        if (obj instanceof C18420p0) {
            ((C18420p0) obj).m59095b(coroutineContext);
            return;
        }
        Object objFold = coroutineContext.fold(null, f53613c);
        Intrinsics.checkNotNull(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((InterfaceC18454o2) objFold).mo59052E(coroutineContext, obj);
    }

    /* renamed from: g */
    public static final Object m59042g(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, f53612b);
        Intrinsics.checkNotNull(objFold);
        return objFold;
    }

    /* renamed from: h */
    public static final C18420p0 m59043h(C18420p0 c18420p0, CoroutineContext.Element element) {
        if (element instanceof InterfaceC18454o2) {
            InterfaceC18454o2 interfaceC18454o2 = (InterfaceC18454o2) element;
            c18420p0.m59094a(interfaceC18454o2, interfaceC18454o2.mo59053c0(c18420p0.f53641a));
        }
        return c18420p0;
    }

    /* renamed from: i */
    public static final Object m59044i(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = m59042g(coroutineContext);
        }
        if (obj == 0) {
            return f53611a;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new C18420p0(coroutineContext, ((Number) obj).intValue()), f53614d);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((InterfaceC18454o2) obj).mo59053c0(coroutineContext);
    }
}
