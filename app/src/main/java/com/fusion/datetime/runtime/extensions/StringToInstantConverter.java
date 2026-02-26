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
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.format.DateTimeComponents;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.format.UnicodeKt;
import org.jetbrains.annotations.NotNull;
import pw.C20296a;

/* loaded from: classes4.dex */
public final class StringToInstantConverter {

    /* renamed from: a */
    public final String f26562a;

    /* renamed from: b */
    public final String f26563b;

    public StringToInstantConverter(String value, String format) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(format, "format");
        this.f26562a = value;
        this.f26563b = format;
    }

    /* renamed from: b */
    public final DateTimeComponents m32467b() {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl((DateTimeComponents) DateTimeComponents.f53863k.m59578a(new Function1<InterfaceC18587k.c, Unit>() { // from class: com.fusion.datetime.runtime.extensions.StringToInstantConverter$components$1$1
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
                    UnicodeKt.m59615h(Format, this.$this_runCatching.f26563b);
                }
            }).mo59633b(this.f26562a));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        return (DateTimeComponents) objM74317constructorimpl;
    }

    /* renamed from: c */
    public final Instant m32468c() {
        DateTimeComponents dateTimeComponentsM32467b = m32467b();
        if (dateTimeComponentsM32467b == null) {
            return null;
        }
        Instant instantM32470e = m32470e(dateTimeComponentsM32467b);
        return instantM32470e == null ? m32469d(dateTimeComponentsM32467b) : instantM32470e;
    }

    /* renamed from: d */
    public final Instant m32469d(DateTimeComponents dateTimeComponents) {
        try {
            Result.Companion companion = Result.INSTANCE;
            TimeZone timeZoneM64972c = C20296a.m64972c(dateTimeComponents.m59575j());
            LocalDate localDateM32463b = StringKt.m32463b(this.f26562a, this.f26563b);
            LocalDateTime localDateTimeM32505h = localDateM32463b != null ? com.fusion.datetime.runtime.units.LocalDate.m32505h(localDateM32463b, LocalTime.f26645b.m32542a()) : null;
            if (localDateTimeM32505h != null) {
                return com.fusion.datetime.runtime.units.LocalDateTime.m32524n(localDateTimeM32505h, timeZoneM64972c);
            }
            return null;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            com.fusion.datetime.runtime.instant.Instant instant = (com.fusion.datetime.runtime.instant.Instant) objM74317constructorimpl;
            if (instant != null) {
                return instant.m32494m();
            }
            return null;
        }
    }

    /* renamed from: e */
    public final Instant m32470e(DateTimeComponents dateTimeComponents) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(com.fusion.datetime.runtime.instant.Instant.m32482a(com.fusion.datetime.runtime.instant.Instant.m32483b(dateTimeComponents.m59573h())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        com.fusion.datetime.runtime.instant.Instant instant = (com.fusion.datetime.runtime.instant.Instant) objM74317constructorimpl;
        if (instant != null) {
            return instant.m32494m();
        }
        return null;
    }
}
