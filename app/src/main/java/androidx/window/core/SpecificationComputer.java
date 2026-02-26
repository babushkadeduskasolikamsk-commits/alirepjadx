package androidx.window.core;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class SpecificationComputer {

    /* renamed from: a */
    public static final C2877a f10433a = new C2877a(null);

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Landroidx/window/core/SpecificationComputer$VerificationMode;", "", "(Ljava/lang/String;I)V", "STRICT", "LOG", "QUIET", "window_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum VerificationMode {
        STRICT,
        LOG,
        QUIET
    }

    /* renamed from: androidx.window.core.SpecificationComputer$a */
    public static final class C2877a {
        public /* synthetic */ C2877a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ SpecificationComputer m13574b(C2877a c2877a, Object obj, String str, VerificationMode verificationMode, InterfaceC2883e interfaceC2883e, int i11, Object obj2) {
            if ((i11 & 2) != 0) {
                verificationMode = C2881c.f10449a.m13591a();
            }
            if ((i11 & 4) != 0) {
                interfaceC2883e = C2879a.f10444a;
            }
            return c2877a.m13575a(obj, str, verificationMode, interfaceC2883e);
        }

        /* renamed from: a */
        public final SpecificationComputer m13575a(Object obj, String tag, VerificationMode verificationMode, InterfaceC2883e logger) {
            Intrinsics.checkNotNullParameter(obj, "<this>");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
            Intrinsics.checkNotNullParameter(logger, "logger");
            return new C2884f(obj, tag, verificationMode, logger);
        }

        public C2877a() {
        }
    }

    /* renamed from: a */
    public abstract Object mo13571a();

    /* renamed from: b */
    public final String m13572b(Object value, String message) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(message, "message");
        return message + " value: " + value;
    }

    /* renamed from: c */
    public abstract SpecificationComputer mo13573c(String str, Function1 function1);
}
