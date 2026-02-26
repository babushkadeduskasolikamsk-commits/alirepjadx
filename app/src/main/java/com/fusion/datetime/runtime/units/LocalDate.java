package com.fusion.datetime.runtime.units;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.AbstractC18538e;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.format.UnicodeKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class LocalDate {

    /* renamed from: b */
    public static final C8589a f26641b = new C8589a(null);

    /* renamed from: a */
    public final kotlinx.datetime.LocalDate f26642a;

    /* renamed from: com.fusion.datetime.runtime.units.LocalDate$a */
    public static final class C8589a {
        public /* synthetic */ C8589a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final kotlinx.datetime.LocalDate m32509a(int i11, int i12, int i13) {
            Object objM74317constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(new kotlinx.datetime.LocalDate(i11, i12, i13));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            kotlinx.datetime.LocalDate localDate = (kotlinx.datetime.LocalDate) objM74317constructorimpl;
            if (localDate != null) {
                return LocalDate.m32499b(localDate);
            }
            return null;
        }

        /* renamed from: b */
        public final kotlinx.datetime.LocalDate m32510b(long j11, long j12, long j13) {
            return m32509a((int) j11, (int) j12, (int) j13);
        }

        public C8589a() {
        }
    }

    public /* synthetic */ LocalDate(kotlinx.datetime.LocalDate localDate) {
        this.f26642a = localDate;
    }

    /* renamed from: a */
    public static final /* synthetic */ LocalDate m32498a(kotlinx.datetime.LocalDate localDate) {
        return new LocalDate(localDate);
    }

    /* renamed from: b */
    public static kotlinx.datetime.LocalDate m32499b(kotlinx.datetime.LocalDate kotlinLocalDate) {
        Intrinsics.checkNotNullParameter(kotlinLocalDate, "kotlinLocalDate");
        return kotlinLocalDate;
    }

    /* renamed from: c */
    public static boolean m32500c(kotlinx.datetime.LocalDate localDate, Object obj) {
        return (obj instanceof LocalDate) && Intrinsics.areEqual(localDate, ((LocalDate) obj).m32508k());
    }

    /* renamed from: d */
    public static final int m32501d(kotlinx.datetime.LocalDate localDate) {
        return localDate.m59487b();
    }

    /* renamed from: e */
    public static final int m32502e(kotlinx.datetime.LocalDate localDate) {
        return localDate.m59489e();
    }

    /* renamed from: f */
    public static final int m32503f(kotlinx.datetime.LocalDate localDate) {
        return localDate.m59491j();
    }

    /* renamed from: g */
    public static int m32504g(kotlinx.datetime.LocalDate localDate) {
        return localDate.hashCode();
    }

    /* renamed from: h */
    public static final kotlinx.datetime.LocalDateTime m32505h(kotlinx.datetime.LocalDate localDate, kotlinx.datetime.LocalTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        return LocalDateTime.m32512b(AbstractC18538e.m59557a(localDate, time));
    }

    /* renamed from: i */
    public static String m32506i(kotlinx.datetime.LocalDate localDate) {
        return "LocalDate(kotlinLocalDate=" + localDate + ")";
    }

    /* renamed from: j */
    public static final String m32507j(kotlinx.datetime.LocalDate localDate, final String format) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(AbstractC18538e.m59558b(localDate, kotlinx.datetime.LocalDate.INSTANCE.m59494a(new Function1<InterfaceC18587k.a, Unit>() { // from class: com.fusion.datetime.runtime.units.LocalDate$toString$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.a aVar) {
                    invoke2(aVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.a Format) {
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
        return m32500c(this.f26642a, obj);
    }

    public int hashCode() {
        return m32504g(this.f26642a);
    }

    /* renamed from: k */
    public final /* synthetic */ kotlinx.datetime.LocalDate m32508k() {
        return this.f26642a;
    }

    public String toString() {
        return m32506i(this.f26642a);
    }
}
