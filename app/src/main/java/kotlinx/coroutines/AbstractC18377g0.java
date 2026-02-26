package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: kotlinx.coroutines.g0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18377g0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* renamed from: d */
    public static final CoroutineContext m58907d(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z11) {
        boolean zM58911h = m58911h(coroutineContext);
        boolean zM58911h2 = m58911h(coroutineContext2);
        if (!zM58911h && !zM58911h2) {
            return coroutineContext.plus(coroutineContext2);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(emptyCoroutineContext, new Function2() { // from class: kotlinx.coroutines.e0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC18377g0.m58908e(objectRef, z11, (CoroutineContext) obj, (CoroutineContext.Element) obj2);
            }
        });
        if (zM58911h2) {
            objectRef.element = ((CoroutineContext) objectRef.element).fold(emptyCoroutineContext, new Function2() { // from class: kotlinx.coroutines.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AbstractC18377g0.m58909f((CoroutineContext) obj, (CoroutineContext.Element) obj2);
                }
            });
        }
        return coroutineContext3.plus((CoroutineContext) objectRef.element);
    }

    /* renamed from: e */
    public static final CoroutineContext m58908e(Ref.ObjectRef objectRef, boolean z11, CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return coroutineContext.plus(element);
    }

    /* renamed from: f */
    public static final CoroutineContext m58909f(CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return coroutineContext.plus(element);
    }

    /* renamed from: g */
    public static final String m58910g(CoroutineContext coroutineContext) {
        return null;
    }

    /* renamed from: h */
    public static final boolean m58911h(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.fold(Boolean.FALSE, new Function2() { // from class: kotlinx.coroutines.d0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(AbstractC18377g0.m58912i(((Boolean) obj).booleanValue(), (CoroutineContext.Element) obj2));
            }
        })).booleanValue();
    }

    /* renamed from: i */
    public static final boolean m58912i(boolean z11, CoroutineContext.Element element) {
        return z11;
    }

    /* renamed from: j */
    public static final CoroutineContext m58913j(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
        return !m58911h(coroutineContext2) ? coroutineContext.plus(coroutineContext2) : m58907d(coroutineContext, coroutineContext2, false);
    }

    /* renamed from: k */
    public static final CoroutineContext m58914k(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextM58907d = m58907d(interfaceC18448n0.getCoroutineContext(), coroutineContext, true);
        return (coroutineContextM58907d == C18527z0.m59436a() || coroutineContextM58907d.get(ContinuationInterceptor.INSTANCE) != null) ? coroutineContextM58907d : coroutineContextM58907d.plus(C18527z0.m59436a());
    }

    /* renamed from: l */
    public static final C18525y2 m58915l(CoroutineStackFrame coroutineStackFrame) {
        while (!(coroutineStackFrame instanceof C18511v0) && (coroutineStackFrame = coroutineStackFrame.getCallerFrame()) != null) {
            if (coroutineStackFrame instanceof C18525y2) {
                return (C18525y2) coroutineStackFrame;
            }
        }
        return null;
    }

    /* renamed from: m */
    public static final C18525y2 m58916m(Continuation continuation, CoroutineContext coroutineContext, Object obj) {
        if (!(continuation instanceof CoroutineStackFrame) || coroutineContext.get(C18529z2.f53803a) == null) {
            return null;
        }
        C18525y2 c18525y2M58915l = m58915l((CoroutineStackFrame) continuation);
        if (c18525y2M58915l != null) {
            c18525y2M58915l.m59435h1(coroutineContext, obj);
        }
        return c18525y2M58915l;
    }
}
