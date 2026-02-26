package p315j$.time.temporal;

import kotlin.jvm.internal.LongCompanionObject;
import p315j$.time.AbstractC16909b;
import p315j$.time.C16944d;
import p315j$.time.DateTimeException;
import p315j$.util.Objects;

/* renamed from: j$.time.temporal.p */
/* loaded from: classes2.dex */
public abstract class AbstractC17008p {

    /* renamed from: a */
    public static final C16944d f49645a = new C16944d(5);

    /* renamed from: b */
    public static final C16944d f49646b = new C16944d(6);

    /* renamed from: c */
    public static final C16944d f49647c = new C16944d(7);

    /* renamed from: d */
    public static final C16944d f49648d = new C16944d(8);

    /* renamed from: e */
    public static final C16944d f49649e = new C16944d(9);

    /* renamed from: f */
    public static final C16944d f49650f = new C16944d(10);

    /* renamed from: g */
    public static final C16944d f49651g = new C16944d(11);

    /* renamed from: e */
    public static /* synthetic */ int m56238e(int i11) {
        int i12 = i11 % 7;
        if (i12 == 0) {
            return 0;
        }
        return (((i11 ^ 7) >> 31) | 1) > 0 ? i12 : i12 + 7;
    }

    /* renamed from: d */
    public static C17011s m56237d(TemporalAccessor temporalAccessor, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            Objects.requireNonNull(temporalField, "field");
            return temporalField.mo56225i(temporalAccessor);
        }
        if (temporalAccessor.mo55985d(temporalField)) {
            return ((ChronoField) temporalField).f49626b;
        }
        throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
    }

    /* renamed from: a */
    public static int m56234a(TemporalAccessor temporalAccessor, TemporalField temporalField) {
        C17011s c17011sMo55987j = temporalAccessor.mo55987j(temporalField);
        if (!c17011sMo55987j.m56244d()) {
            throw new C17010r("Invalid field " + temporalField + " for get() method, use getLong() instead");
        }
        long jMo55983B = temporalAccessor.mo55983B(temporalField);
        if (c17011sMo55987j.m56245e(jMo55983B)) {
            return (int) jMo55983B;
        }
        throw new DateTimeException("Invalid value for " + temporalField + " (valid values " + c17011sMo55987j + "): " + jMo55983B);
    }

    /* renamed from: c */
    public static Object m56236c(TemporalAccessor temporalAccessor, TemporalQuery temporalQuery) {
        if (temporalQuery == f49645a || temporalQuery == f49646b || temporalQuery == f49647c) {
            return null;
        }
        return temporalQuery.queryFrom(temporalAccessor);
    }

    /* renamed from: b */
    public static InterfaceC17004l m56235b(InterfaceC17004l interfaceC17004l, long j11, InterfaceC17009q interfaceC17009q) {
        long j12;
        if (j11 == Long.MIN_VALUE) {
            interfaceC17004l = interfaceC17004l.mo55997c(LongCompanionObject.MAX_VALUE, interfaceC17009q);
            j12 = 1;
        } else {
            j12 = -j11;
        }
        return interfaceC17004l.mo55997c(j12, interfaceC17009q);
    }
}
