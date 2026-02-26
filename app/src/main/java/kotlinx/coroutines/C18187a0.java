package kotlinx.coroutines;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.coroutines.a0 */
/* loaded from: classes3.dex */
public final class C18187a0 {

    /* renamed from: a */
    public final Object f53304a;

    /* renamed from: b */
    public final InterfaceC18439l f53305b;

    /* renamed from: c */
    public final Function3 f53306c;

    /* renamed from: d */
    public final Object f53307d;

    /* renamed from: e */
    public final Throwable f53308e;

    public C18187a0(Object obj, InterfaceC18439l interfaceC18439l, Function3 function3, Object obj2, Throwable th2) {
        this.f53304a = obj;
        this.f53305b = interfaceC18439l;
        this.f53306c = function3;
        this.f53307d = obj2;
        this.f53308e = th2;
    }

    /* renamed from: b */
    public static /* synthetic */ C18187a0 m58316b(C18187a0 c18187a0, Object obj, InterfaceC18439l interfaceC18439l, Function3 function3, Object obj2, Throwable th2, int i11, Object obj3) {
        if ((i11 & 1) != 0) {
            obj = c18187a0.f53304a;
        }
        if ((i11 & 2) != 0) {
            interfaceC18439l = c18187a0.f53305b;
        }
        if ((i11 & 4) != 0) {
            function3 = c18187a0.f53306c;
        }
        if ((i11 & 8) != 0) {
            obj2 = c18187a0.f53307d;
        }
        if ((i11 & 16) != 0) {
            th2 = c18187a0.f53308e;
        }
        Throwable th3 = th2;
        Function3 function32 = function3;
        return c18187a0.m58317a(obj, interfaceC18439l, function32, obj2, th3);
    }

    /* renamed from: a */
    public final C18187a0 m58317a(Object obj, InterfaceC18439l interfaceC18439l, Function3 function3, Object obj2, Throwable th2) {
        return new C18187a0(obj, interfaceC18439l, function3, obj2, th2);
    }

    /* renamed from: c */
    public final boolean m58318c() {
        return this.f53308e != null;
    }

    /* renamed from: d */
    public final void m58319d(C18451o c18451o, Throwable th2) {
        InterfaceC18439l interfaceC18439l = this.f53305b;
        if (interfaceC18439l != null) {
            c18451o.m59172k(interfaceC18439l, th2);
        }
        Function3 function3 = this.f53306c;
        if (function3 != null) {
            c18451o.m59173m(function3, th2, this.f53304a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18187a0)) {
            return false;
        }
        C18187a0 c18187a0 = (C18187a0) obj;
        return Intrinsics.areEqual(this.f53304a, c18187a0.f53304a) && Intrinsics.areEqual(this.f53305b, c18187a0.f53305b) && Intrinsics.areEqual(this.f53306c, c18187a0.f53306c) && Intrinsics.areEqual(this.f53307d, c18187a0.f53307d) && Intrinsics.areEqual(this.f53308e, c18187a0.f53308e);
    }

    public int hashCode() {
        Object obj = this.f53304a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC18439l interfaceC18439l = this.f53305b;
        int iHashCode2 = (iHashCode + (interfaceC18439l == null ? 0 : interfaceC18439l.hashCode())) * 31;
        Function3 function3 = this.f53306c;
        int iHashCode3 = (iHashCode2 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Object obj2 = this.f53307d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th2 = this.f53308e;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f53304a + ", cancelHandler=" + this.f53305b + ", onCancellation=" + this.f53306c + ", idempotentResume=" + this.f53307d + ", cancelCause=" + this.f53308e + ')';
    }

    public /* synthetic */ C18187a0(Object obj, InterfaceC18439l interfaceC18439l, Function3 function3, Object obj2, Throwable th2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i11 & 2) != 0 ? null : interfaceC18439l, (i11 & 4) != 0 ? null : function3, (i11 & 8) != 0 ? null : obj2, (i11 & 16) != 0 ? null : th2);
    }
}
