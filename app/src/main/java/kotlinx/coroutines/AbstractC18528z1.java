package kotlinx.coroutines;

import kotlinx.coroutines.internal.C18394c0;

/* renamed from: kotlinx.coroutines.z1 */
/* loaded from: classes3.dex */
public abstract class AbstractC18528z1 {

    /* renamed from: a */
    public static final C18394c0 f53796a = new C18394c0("COMPLETING_ALREADY");

    /* renamed from: b */
    public static final C18394c0 f53797b = new C18394c0("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c */
    public static final C18394c0 f53798c = new C18394c0("COMPLETING_RETRY");

    /* renamed from: d */
    public static final C18394c0 f53799d = new C18394c0("TOO_LATE_TO_CANCEL");

    /* renamed from: e */
    public static final C18394c0 f53800e = new C18394c0("SEALED");

    /* renamed from: f */
    public static final C18231e1 f53801f = new C18231e1(false);

    /* renamed from: g */
    public static final C18231e1 f53802g = new C18231e1(true);

    /* renamed from: g */
    public static final Object m59445g(Object obj) {
        return obj instanceof InterfaceC18465r1 ? new C18469s1((InterfaceC18465r1) obj) : obj;
    }

    /* renamed from: h */
    public static final Object m59446h(Object obj) {
        InterfaceC18465r1 interfaceC18465r1;
        C18469s1 c18469s1 = obj instanceof C18469s1 ? (C18469s1) obj : null;
        return (c18469s1 == null || (interfaceC18465r1 = c18469s1.f53685a) == null) ? obj : interfaceC18465r1;
    }
}
