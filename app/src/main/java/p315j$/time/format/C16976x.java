package p315j$.time.format;

import p315j$.time.DateTimeException;
import p315j$.time.ZoneId;
import p315j$.time.chrono.C16934q;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.util.Objects;

/* renamed from: j$.time.format.x */
/* loaded from: classes2.dex */
public final class C16976x {

    /* renamed from: a */
    public final TemporalAccessor f49588a;

    /* renamed from: b */
    public final DateTimeFormatter f49589b;

    /* renamed from: c */
    public int f49590c;

    public C16976x(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        InterfaceC16927j interfaceC16927j = dateTimeFormatter.f49506e;
        if (interfaceC16927j != null) {
            InterfaceC16927j interfaceC16927j2 = (InterfaceC16927j) temporalAccessor.mo55984D(AbstractC17008p.f49646b);
            ZoneId zoneId = (ZoneId) temporalAccessor.mo55984D(AbstractC17008p.f49645a);
            ChronoLocalDate chronoLocalDateMo56092y = null;
            interfaceC16927j = Objects.equals(interfaceC16927j, interfaceC16927j2) ? null : interfaceC16927j;
            Objects.equals(null, zoneId);
            if (interfaceC16927j != null) {
                InterfaceC16927j interfaceC16927j3 = interfaceC16927j != null ? interfaceC16927j : interfaceC16927j2;
                if (interfaceC16927j != null) {
                    if (temporalAccessor.mo55985d(ChronoField.EPOCH_DAY)) {
                        chronoLocalDateMo56092y = interfaceC16927j3.mo56092y(temporalAccessor);
                    } else if (interfaceC16927j != C16934q.f49465c || interfaceC16927j2 != null) {
                        for (ChronoField chronoField : ChronoField.values()) {
                            if (chronoField.isDateBased() && temporalAccessor.mo55985d(chronoField)) {
                                throw new DateTimeException("Unable to apply override chronology '" + interfaceC16927j + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + temporalAccessor);
                            }
                        }
                    }
                }
                temporalAccessor = new C16975w(chronoLocalDateMo56092y, temporalAccessor, interfaceC16927j3, zoneId);
            }
        }
        this.f49588a = temporalAccessor;
        this.f49589b = dateTimeFormatter;
    }

    /* renamed from: b */
    public final Object m56200b(TemporalQuery temporalQuery) {
        TemporalAccessor temporalAccessor = this.f49588a;
        Object objMo55984D = temporalAccessor.mo55984D(temporalQuery);
        if (objMo55984D != null || this.f49590c != 0) {
            return objMo55984D;
        }
        throw new DateTimeException("Unable to extract " + temporalQuery + " from temporal " + temporalAccessor);
    }

    /* renamed from: a */
    public final Long m56199a(TemporalField temporalField) {
        int i11 = this.f49590c;
        TemporalAccessor temporalAccessor = this.f49588a;
        if (i11 <= 0 || temporalAccessor.mo55985d(temporalField)) {
            return Long.valueOf(temporalAccessor.mo55983B(temporalField));
        }
        return null;
    }

    public final String toString() {
        return this.f49588a.toString();
    }
}
