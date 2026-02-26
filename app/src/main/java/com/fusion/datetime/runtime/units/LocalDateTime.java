package com.fusion.datetime.runtime.units;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.AbstractC18539f;
import kotlinx.datetime.AbstractC18607h;
import kotlinx.datetime.Instant;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.format.UnicodeKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class LocalDateTime {

    /* renamed from: b */
    public static final C8590a f26643b = new C8590a(null);

    /* renamed from: a */
    public final kotlinx.datetime.LocalDateTime f26644a;

    /* renamed from: com.fusion.datetime.runtime.units.LocalDateTime$a */
    public static final class C8590a {
        public /* synthetic */ C8590a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final kotlinx.datetime.LocalDateTime m32528a(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            Object objM74317constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(LocalDateTime.m32511a(LocalDateTime.m32512b(new kotlinx.datetime.LocalDateTime(i11, i12, i13, i14, i15, i16, i17))));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            LocalDateTime localDateTime = (LocalDateTime) objM74317constructorimpl;
            if (localDateTime != null) {
                return localDateTime.m32527q();
            }
            return null;
        }

        /* renamed from: b */
        public final kotlinx.datetime.LocalDateTime m32529b(long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
            return m32528a((int) j11, (int) j12, (int) j13, (int) j14, (int) j15, (int) j16, (int) j17);
        }

        public C8590a() {
        }
    }

    public /* synthetic */ LocalDateTime(kotlinx.datetime.LocalDateTime localDateTime) {
        this.f26644a = localDateTime;
    }

    /* renamed from: a */
    public static final /* synthetic */ LocalDateTime m32511a(kotlinx.datetime.LocalDateTime localDateTime) {
        return new LocalDateTime(localDateTime);
    }

    /* renamed from: b */
    public static kotlinx.datetime.LocalDateTime m32512b(kotlinx.datetime.LocalDateTime kotlinLocalDateTime) {
        Intrinsics.checkNotNullParameter(kotlinLocalDateTime, "kotlinLocalDateTime");
        return kotlinLocalDateTime;
    }

    /* renamed from: c */
    public static boolean m32513c(kotlinx.datetime.LocalDateTime localDateTime, Object obj) {
        return (obj instanceof LocalDateTime) && Intrinsics.areEqual(localDateTime, ((LocalDateTime) obj).m32527q());
    }

    /* renamed from: d */
    public static final kotlinx.datetime.LocalDate m32514d(kotlinx.datetime.LocalDateTime localDateTime) {
        return LocalDate.m32499b(localDateTime.m59499b());
    }

    /* renamed from: e */
    public static final int m32515e(kotlinx.datetime.LocalDateTime localDateTime) {
        return localDateTime.m59500c();
    }

    /* renamed from: f */
    public static final int m32516f(kotlinx.datetime.LocalDateTime localDateTime) {
        return localDateTime.m59501e();
    }

    /* renamed from: g */
    public static final int m32517g(kotlinx.datetime.LocalDateTime localDateTime) {
        return localDateTime.m59502i();
    }

    /* renamed from: h */
    public static final int m32518h(kotlinx.datetime.LocalDateTime localDateTime) {
        return localDateTime.m59503j();
    }

    /* renamed from: i */
    public static final int m32519i(kotlinx.datetime.LocalDateTime localDateTime) {
        return localDateTime.m59504k();
    }

    /* renamed from: j */
    public static final int m32520j(kotlinx.datetime.LocalDateTime localDateTime) {
        return localDateTime.m59505l();
    }

    /* renamed from: k */
    public static final kotlinx.datetime.LocalTime m32521k(kotlinx.datetime.LocalDateTime localDateTime) {
        return LocalTime.m32532c(localDateTime.m59506m());
    }

    /* renamed from: l */
    public static final int m32522l(kotlinx.datetime.LocalDateTime localDateTime) {
        return localDateTime.m59508o();
    }

    /* renamed from: m */
    public static int m32523m(kotlinx.datetime.LocalDateTime localDateTime) {
        return localDateTime.hashCode();
    }

    /* renamed from: n */
    public static final Instant m32524n(kotlinx.datetime.LocalDateTime localDateTime, TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        return com.fusion.datetime.runtime.instant.Instant.m32483b(AbstractC18607h.m59828a(localDateTime, timeZone));
    }

    /* renamed from: o */
    public static String m32525o(kotlinx.datetime.LocalDateTime localDateTime) {
        return "LocalDateTime(kotlinLocalDateTime=" + localDateTime + ")";
    }

    /* renamed from: p */
    public static final String m32526p(kotlinx.datetime.LocalDateTime localDateTime, final String format) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(AbstractC18539f.m59560a(localDateTime, kotlinx.datetime.LocalDateTime.INSTANCE.m59510a(new Function1<InterfaceC18587k.b, Unit>() { // from class: com.fusion.datetime.runtime.units.LocalDateTime$toString$1$kotlinFormat$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.b bVar) {
                    invoke2(bVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.b Format) {
                    Intrinsics.checkNotNullParameter(Format, "$this$Format");
                    UnicodeKt.m59615h(Format, format);
                }
            })));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        return (String) objM74317constructorimpl;
    }

    public boolean equals(Object obj) {
        return m32513c(this.f26644a, obj);
    }

    public int hashCode() {
        return m32523m(this.f26644a);
    }

    /* renamed from: q */
    public final /* synthetic */ kotlinx.datetime.LocalDateTime m32527q() {
        return this.f26644a;
    }

    public String toString() {
        return m32525o(this.f26644a);
    }
}
