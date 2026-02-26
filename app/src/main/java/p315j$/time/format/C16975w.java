package p315j$.time.format;

import p315j$.time.ZoneId;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;

/* renamed from: j$.time.format.w */
/* loaded from: classes2.dex */
public final class C16975w implements TemporalAccessor {

    /* renamed from: a */
    public final /* synthetic */ ChronoLocalDate f49584a;

    /* renamed from: b */
    public final /* synthetic */ TemporalAccessor f49585b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC16927j f49586c;

    /* renamed from: d */
    public final /* synthetic */ ZoneId f49587d;

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final /* synthetic */ int mo55986h(TemporalField temporalField) {
        return AbstractC17008p.m56234a(this, temporalField);
    }

    public C16975w(ChronoLocalDate chronoLocalDate, TemporalAccessor temporalAccessor, InterfaceC16927j interfaceC16927j, ZoneId zoneId) {
        this.f49584a = chronoLocalDate;
        this.f49585b = temporalAccessor;
        this.f49586c = interfaceC16927j;
        this.f49587d = zoneId;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        ChronoLocalDate chronoLocalDate = this.f49584a;
        if (chronoLocalDate != null && temporalField.isDateBased()) {
            return chronoLocalDate.mo55985d(temporalField);
        }
        return this.f49585b.mo55985d(temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        ChronoLocalDate chronoLocalDate = this.f49584a;
        if (chronoLocalDate != null && temporalField.isDateBased()) {
            return chronoLocalDate.mo55987j(temporalField);
        }
        return this.f49585b.mo55987j(temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        ChronoLocalDate chronoLocalDate = this.f49584a;
        if (chronoLocalDate != null && temporalField.isDateBased()) {
            return chronoLocalDate.mo55983B(temporalField);
        }
        return this.f49585b.mo55983B(temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49646b) {
            return this.f49586c;
        }
        if (temporalQuery == AbstractC17008p.f49645a) {
            return this.f49587d;
        }
        if (temporalQuery == AbstractC17008p.f49647c) {
            return this.f49585b.mo55984D(temporalQuery);
        }
        return temporalQuery.queryFrom(this);
    }

    public final String toString() {
        String str;
        String str2 = "";
        InterfaceC16927j interfaceC16927j = this.f49586c;
        if (interfaceC16927j != null) {
            str = " with chronology " + interfaceC16927j;
        } else {
            str = "";
        }
        ZoneId zoneId = this.f49587d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.f49585b + str + str2;
    }
}
