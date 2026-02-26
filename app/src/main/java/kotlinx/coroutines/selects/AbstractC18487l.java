package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.internal.C18394c0;

/* renamed from: kotlinx.coroutines.selects.l */
/* loaded from: classes3.dex */
public abstract class AbstractC18487l {

    /* renamed from: a */
    public static final Function3 f53734a = a.f53740a;

    /* renamed from: b */
    public static final C18394c0 f53735b = new C18394c0("STATE_REG");

    /* renamed from: c */
    public static final C18394c0 f53736c = new C18394c0("STATE_COMPLETED");

    /* renamed from: d */
    public static final C18394c0 f53737d = new C18394c0("STATE_CANCELLED");

    /* renamed from: e */
    public static final C18394c0 f53738e = new C18394c0("NO_RESULT");

    /* renamed from: f */
    public static final C18394c0 f53739f = new C18394c0("PARAM_CLAUSE_0");

    /* renamed from: kotlinx.coroutines.selects.l$a */
    public static final class a implements Function3 {

        /* renamed from: a */
        public static final a f53740a = new a();

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    /* renamed from: a */
    public static final TrySelectDetailedResult m59306a(int i11) {
        if (i11 == 0) {
            return TrySelectDetailedResult.SUCCESSFUL;
        }
        if (i11 == 1) {
            return TrySelectDetailedResult.REREGISTER;
        }
        if (i11 == 2) {
            return TrySelectDetailedResult.CANCELLED;
        }
        if (i11 == 3) {
            return TrySelectDetailedResult.ALREADY_SELECTED;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i11).toString());
    }

    /* renamed from: i */
    public static final C18394c0 m59314i() {
        return f53739f;
    }

    /* renamed from: j */
    public static final boolean m59315j(InterfaceC18443m interfaceC18443m, Function3 function3) {
        Object objMo59126A = interfaceC18443m.mo59126A(Unit.INSTANCE, null, function3);
        if (objMo59126A == null) {
            return false;
        }
        interfaceC18443m.mo59127D(objMo59126A);
        return true;
    }
}
