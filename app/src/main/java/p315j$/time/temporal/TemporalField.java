package p315j$.time.temporal;

import java.util.Map;
import p315j$.time.format.C16949C;
import p315j$.time.format.ResolverStyle;

/* loaded from: classes2.dex */
public interface TemporalField {
    /* renamed from: B */
    InterfaceC17004l mo56221B(InterfaceC17004l interfaceC17004l, long j11);

    /* renamed from: h */
    boolean mo56224h(TemporalAccessor temporalAccessor);

    /* renamed from: i */
    C17011s mo56225i(TemporalAccessor temporalAccessor);

    boolean isDateBased();

    /* renamed from: j */
    TemporalAccessor mo56226j(Map map, C16949C c16949c, ResolverStyle resolverStyle);

    /* renamed from: m */
    C17011s mo56227m();

    /* renamed from: w */
    long mo56228w(TemporalAccessor temporalAccessor);
}
