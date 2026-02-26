package com.fusion.datetime.runtime.extensions;

import com.fusion.datetime.runtime.units.LocalTime;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.format.UnicodeKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public abstract class StringKt {
    /* renamed from: a */
    public static final Instant m32462a(String str, String format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return new StringToInstantConverter(str, format).m32468c();
    }

    /* renamed from: b */
    public static final LocalDate m32463b(String str, final String format) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(com.fusion.datetime.runtime.units.LocalDate.m32498a(com.fusion.datetime.runtime.units.LocalDate.m32499b((LocalDate) LocalDate.INSTANCE.m59494a(new Function1<InterfaceC18587k.a, Unit>() { // from class: com.fusion.datetime.runtime.extensions.StringKt$toLocalDateOrNull$1$kotlinFormat$1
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
            }).mo59633b(str))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        com.fusion.datetime.runtime.units.LocalDate localDate = (com.fusion.datetime.runtime.units.LocalDate) objM74317constructorimpl;
        if (localDate != null) {
            return localDate.m32508k();
        }
        return null;
    }

    /* renamed from: c */
    public static final LocalDateTime m32464c(String str, final String format) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(com.fusion.datetime.runtime.units.LocalDateTime.m32511a(com.fusion.datetime.runtime.units.LocalDateTime.m32512b((LocalDateTime) LocalDateTime.INSTANCE.m59510a(new Function1<InterfaceC18587k.b, Unit>() { // from class: com.fusion.datetime.runtime.extensions.StringKt$toLocalDateTimeOrNull$1$kotlinFormat$1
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
            }).mo59633b(str))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        com.fusion.datetime.runtime.units.LocalDateTime localDateTime = (com.fusion.datetime.runtime.units.LocalDateTime) objM74317constructorimpl;
        LocalDateTime localDateTimeM32527q = localDateTime != null ? localDateTime.m32527q() : null;
        if (localDateTimeM32527q != null) {
            return localDateTimeM32527q;
        }
        LocalDate localDateM32463b = m32463b(str, format);
        if (localDateM32463b != null) {
            return com.fusion.datetime.runtime.units.LocalDate.m32505h(localDateM32463b, LocalTime.f26645b.m32542a());
        }
        return null;
    }

    /* renamed from: d */
    public static final kotlinx.datetime.LocalTime m32465d(String str, final String format) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(LocalTime.m32531b(LocalTime.m32532c((kotlinx.datetime.LocalTime) kotlinx.datetime.LocalTime.INSTANCE.m59521a(new Function1<InterfaceC18587k.d, Unit>() { // from class: com.fusion.datetime.runtime.extensions.StringKt$toLocalTimeOrNull$1$kotlinFormat$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.d dVar) {
                    invoke2(dVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.d Format) {
                    Intrinsics.checkNotNullParameter(Format, "$this$Format");
                    UnicodeKt.m59615h(Format, format);
                }
            }).mo59633b(str))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        LocalTime localTime = (LocalTime) objM74317constructorimpl;
        if (localTime != null) {
            return localTime.m32541l();
        }
        return null;
    }
}
