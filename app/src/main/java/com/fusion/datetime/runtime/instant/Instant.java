package com.fusion.datetime.runtime.instant;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.AbstractC18607h;
import kotlinx.datetime.C18534a;
import kotlinx.datetime.InstantKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.UtcOffsetJvmKt;
import kotlinx.datetime.format.DateTimeComponents;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.format.UnicodeKt;
import org.jetbrains.annotations.NotNull;
import p440nw.C19522a;

/* loaded from: classes4.dex */
public final class Instant {

    /* renamed from: b */
    public static final C8588a f26639b = new C8588a(null);

    /* renamed from: a */
    public final kotlinx.datetime.Instant f26640a;

    /* renamed from: com.fusion.datetime.runtime.instant.Instant$a */
    public static final class C8588a {
        public /* synthetic */ C8588a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final kotlinx.datetime.Instant m32495a(long j11) {
            return Instant.m32483b(kotlinx.datetime.Instant.INSTANCE.m59478a(j11));
        }

        /* renamed from: b */
        public final kotlinx.datetime.Instant m32496b(long j11, long j12) {
            return Instant.m32483b(kotlinx.datetime.Instant.INSTANCE.m59480c(j11, j12));
        }

        /* renamed from: c */
        public final kotlinx.datetime.Instant m32497c() {
            return Instant.m32483b(C18534a.f53851a.m59550a());
        }

        public C8588a() {
        }
    }

    public /* synthetic */ Instant(kotlinx.datetime.Instant instant) {
        this.f26640a = instant;
    }

    /* renamed from: a */
    public static final /* synthetic */ Instant m32482a(kotlinx.datetime.Instant instant) {
        return new Instant(instant);
    }

    /* renamed from: b */
    public static kotlinx.datetime.Instant m32483b(kotlinx.datetime.Instant kotlinInstant) {
        Intrinsics.checkNotNullParameter(kotlinInstant, "kotlinInstant");
        return kotlinInstant;
    }

    /* renamed from: c */
    public static boolean m32484c(kotlinx.datetime.Instant instant, Object obj) {
        return (obj instanceof Instant) && Intrinsics.areEqual(instant, ((Instant) obj).m32494m());
    }

    /* renamed from: d */
    public static final long m32485d(kotlinx.datetime.Instant instant) {
        return instant.m59476m();
    }

    /* renamed from: e */
    public static final long m32486e(kotlinx.datetime.Instant instant) {
        return instant.m59471e();
    }

    /* renamed from: f */
    public static final long m32487f(kotlinx.datetime.Instant instant) {
        return instant.m59472i();
    }

    /* renamed from: g */
    public static int m32488g(kotlinx.datetime.Instant instant) {
        return instant.hashCode();
    }

    /* renamed from: h */
    public static final long m32489h(kotlinx.datetime.Instant instant, kotlinx.datetime.Instant other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return C19522a.m62541b(instant.m59474k(other));
    }

    /* renamed from: i */
    public static final kotlinx.datetime.Instant m32490i(kotlinx.datetime.Instant instant, long j11) {
        return m32483b(instant.m59475l(j11));
    }

    /* renamed from: j */
    public static final LocalDateTime m32491j(kotlinx.datetime.Instant instant, TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        return com.fusion.datetime.runtime.units.LocalDateTime.m32512b(AbstractC18607h.m59829b(instant, timeZone));
    }

    /* renamed from: k */
    public static String m32492k(kotlinx.datetime.Instant instant) {
        return "Instant(kotlinInstant=" + instant + ")";
    }

    /* renamed from: l */
    public static final String m32493l(kotlinx.datetime.Instant instant, final String format, int i11) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(InstantKt.m59485a(instant, DateTimeComponents.f53863k.m59578a(new Function1<InterfaceC18587k.c, Unit>() { // from class: com.fusion.datetime.runtime.instant.Instant$toString$1$components$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                    invoke2(cVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.c Format) {
                    Intrinsics.checkNotNullParameter(Format, "$this$Format");
                    UnicodeKt.m59615h(Format, format);
                }
            }), UtcOffsetJvmKt.m59541b(Integer.valueOf(i11), null, null, 6, null)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        return (String) (Result.m74323isFailureimpl(objM74317constructorimpl) ? null : objM74317constructorimpl);
    }

    public boolean equals(Object obj) {
        return m32484c(this.f26640a, obj);
    }

    public int hashCode() {
        return m32488g(this.f26640a);
    }

    /* renamed from: m */
    public final /* synthetic */ kotlinx.datetime.Instant m32494m() {
        return this.f26640a;
    }

    public String toString() {
        return m32492k(this.f26640a);
    }
}
