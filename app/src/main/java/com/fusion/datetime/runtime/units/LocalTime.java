package com.fusion.datetime.runtime.units;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.AbstractC18606g;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.format.UnicodeKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class LocalTime {

    /* renamed from: b */
    public static final C8591a f26645b = new C8591a(null);

    /* renamed from: c */
    public static final kotlinx.datetime.LocalTime f26646c = m32532c(kotlinx.datetime.LocalTime.INSTANCE.m59522b(0));

    /* renamed from: a */
    public final kotlinx.datetime.LocalTime f26647a;

    /* renamed from: com.fusion.datetime.runtime.units.LocalTime$a */
    public static final class C8591a {
        public /* synthetic */ C8591a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final kotlinx.datetime.LocalTime m32542a() {
            return LocalTime.f26646c;
        }

        /* renamed from: b */
        public final kotlinx.datetime.LocalTime m32543b(int i11, int i12, int i13, int i14) {
            Object objM74317constructorimpl;
            if (i11 == 0 && i12 == 0 && i13 == 0 && i14 == 0) {
                return m32542a();
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(new kotlinx.datetime.LocalTime(i11, i12, i13, i14));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            kotlinx.datetime.LocalTime localTime = (kotlinx.datetime.LocalTime) objM74317constructorimpl;
            if (localTime != null) {
                return LocalTime.m32532c(localTime);
            }
            return null;
        }

        /* renamed from: c */
        public final kotlinx.datetime.LocalTime m32544c(long j11, long j12, long j13, long j14) {
            return m32543b((int) j11, (int) j12, (int) j13, (int) j14);
        }

        public C8591a() {
        }
    }

    public /* synthetic */ LocalTime(kotlinx.datetime.LocalTime localTime) {
        this.f26647a = localTime;
    }

    /* renamed from: b */
    public static final /* synthetic */ LocalTime m32531b(kotlinx.datetime.LocalTime localTime) {
        return new LocalTime(localTime);
    }

    /* renamed from: c */
    public static kotlinx.datetime.LocalTime m32532c(kotlinx.datetime.LocalTime kotlinLocalTime) {
        Intrinsics.checkNotNullParameter(kotlinLocalTime, "kotlinLocalTime");
        return kotlinLocalTime;
    }

    /* renamed from: d */
    public static boolean m32533d(kotlinx.datetime.LocalTime localTime, Object obj) {
        return (obj instanceof LocalTime) && Intrinsics.areEqual(localTime, ((LocalTime) obj).m32541l());
    }

    /* renamed from: e */
    public static final int m32534e(kotlinx.datetime.LocalTime localTime) {
        return localTime.m59514b();
    }

    /* renamed from: f */
    public static final int m32535f(kotlinx.datetime.LocalTime localTime) {
        return localTime.m59515c();
    }

    /* renamed from: g */
    public static final int m32536g(kotlinx.datetime.LocalTime localTime) {
        return localTime.m59516e();
    }

    /* renamed from: h */
    public static final int m32537h(kotlinx.datetime.LocalTime localTime) {
        return localTime.m59517i();
    }

    /* renamed from: i */
    public static int m32538i(kotlinx.datetime.LocalTime localTime) {
        return localTime.hashCode();
    }

    /* renamed from: j */
    public static String m32539j(kotlinx.datetime.LocalTime localTime) {
        return "LocalTime(kotlinLocalTime=" + localTime + ")";
    }

    /* renamed from: k */
    public static final String m32540k(kotlinx.datetime.LocalTime localTime, final String format) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(AbstractC18606g.m59826a(localTime, kotlinx.datetime.LocalTime.INSTANCE.m59521a(new Function1<InterfaceC18587k.d, Unit>() { // from class: com.fusion.datetime.runtime.units.LocalTime$toString$1$1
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
        return m32533d(this.f26647a, obj);
    }

    public int hashCode() {
        return m32538i(this.f26647a);
    }

    /* renamed from: l */
    public final /* synthetic */ kotlinx.datetime.LocalTime m32541l() {
        return this.f26647a;
    }

    public String toString() {
        return m32539j(this.f26647a);
    }
}
