package androidx.window.core;

import androidx.window.core.SpecificationComputer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.core.d */
/* loaded from: classes3.dex */
public final class C2882d extends SpecificationComputer {

    /* renamed from: b */
    public final Object f10451b;

    /* renamed from: c */
    public final String f10452c;

    /* renamed from: d */
    public final String f10453d;

    /* renamed from: e */
    public final InterfaceC2883e f10454e;

    /* renamed from: f */
    public final SpecificationComputer.VerificationMode f10455f;

    /* renamed from: g */
    public final WindowStrictModeException f10456g;

    /* renamed from: androidx.window.core.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10457a;

        static {
            int[] iArr = new int[SpecificationComputer.VerificationMode.values().length];
            iArr[SpecificationComputer.VerificationMode.STRICT.ordinal()] = 1;
            iArr[SpecificationComputer.VerificationMode.LOG.ordinal()] = 2;
            iArr[SpecificationComputer.VerificationMode.QUIET.ordinal()] = 3;
            f10457a = iArr;
        }
    }

    public C2882d(Object value, String tag, String message, InterfaceC2883e logger, SpecificationComputer.VerificationMode verificationMode) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
        this.f10451b = value;
        this.f10452c = tag;
        this.f10453d = message;
        this.f10454e = logger;
        this.f10455f = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(m13572b(value, message));
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "stackTrace");
        Object[] array = ArraysKt.drop(stackTrace, 2).toArray(new StackTraceElement[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        windowStrictModeException.setStackTrace((StackTraceElement[]) array);
        this.f10456g = windowStrictModeException;
    }

    @Override // androidx.window.core.SpecificationComputer
    /* renamed from: a */
    public Object mo13571a() throws WindowStrictModeException {
        int i11 = a.f10457a[this.f10455f.ordinal()];
        if (i11 == 1) {
            throw this.f10456g;
        }
        if (i11 == 2) {
            this.f10454e.mo13584a(this.f10452c, m13572b(this.f10451b, this.f10453d));
            return null;
        }
        if (i11 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.window.core.SpecificationComputer
    /* renamed from: c */
    public SpecificationComputer mo13573c(String message, Function1 condition) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return this;
    }
}
