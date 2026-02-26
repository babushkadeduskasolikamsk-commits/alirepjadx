package pw;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.AbstractC18654k;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.UtcOffset;

/* renamed from: pw.a */
/* loaded from: classes4.dex */
public final class C20296a {

    /* renamed from: b */
    public static final a f59740b = new a(null);

    /* renamed from: a */
    public final TimeZone f59741a;

    /* renamed from: pw.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final TimeZone m64977a(String id2) {
            Object objM74317constructorimpl;
            Intrinsics.checkNotNullParameter(id2, "id");
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(TimeZone.INSTANCE.m59531d(id2));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            TimeZone timeZone = (TimeZone) objM74317constructorimpl;
            if (timeZone != null) {
                return C20296a.m64971b(timeZone);
            }
            return null;
        }

        /* renamed from: b */
        public final TimeZone m64978b() {
            return C20296a.m64971b(TimeZone.INSTANCE.m59528a());
        }

        /* renamed from: c */
        public final TimeZone m64979c() {
            return C20296a.m64971b(TimeZone.INSTANCE.m59530c());
        }

        public a() {
        }
    }

    public /* synthetic */ C20296a(TimeZone timeZone) {
        this.f59741a = timeZone;
    }

    /* renamed from: a */
    public static final /* synthetic */ C20296a m64970a(TimeZone timeZone) {
        return new C20296a(timeZone);
    }

    /* renamed from: b */
    public static TimeZone m64971b(TimeZone kotlinTimeZone) {
        Intrinsics.checkNotNullParameter(kotlinTimeZone, "kotlinTimeZone");
        return kotlinTimeZone;
    }

    /* renamed from: c */
    public static TimeZone m64972c(UtcOffset kotlinUtcOffset) {
        Intrinsics.checkNotNullParameter(kotlinUtcOffset, "kotlinUtcOffset");
        return m64971b(AbstractC18654k.m59924a(kotlinUtcOffset));
    }

    /* renamed from: d */
    public static boolean m64973d(TimeZone timeZone, Object obj) {
        return (obj instanceof C20296a) && Intrinsics.areEqual(timeZone, ((C20296a) obj).m64976g());
    }

    /* renamed from: e */
    public static int m64974e(TimeZone timeZone) {
        return timeZone.hashCode();
    }

    /* renamed from: f */
    public static String m64975f(TimeZone timeZone) {
        return "TimeZone(kotlinTimeZone=" + timeZone + ")";
    }

    public boolean equals(Object obj) {
        return m64973d(this.f59741a, obj);
    }

    /* renamed from: g */
    public final /* synthetic */ TimeZone m64976g() {
        return this.f59741a;
    }

    public int hashCode() {
        return m64974e(this.f59741a);
    }

    public String toString() {
        return m64975f(this.f59741a);
    }
}
