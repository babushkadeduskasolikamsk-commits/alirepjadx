package p315j$.time.format;

import java.lang.ref.SoftReference;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.zone.C17022h;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.format.u */
/* loaded from: classes2.dex */
public final class C16973u extends C16972t {

    /* renamed from: i */
    public static final ConcurrentHashMap f49574i = new ConcurrentHashMap();

    /* renamed from: e */
    public final EnumC16951E f49575e;

    /* renamed from: f */
    public final boolean f49576f;

    /* renamed from: g */
    public final Map f49577g;

    /* renamed from: h */
    public final Map f49578h;

    public C16973u(EnumC16951E enumC16951E, boolean z11) {
        super(AbstractC17008p.f49649e, "ZoneText(" + enumC16951E + ")");
        this.f49577g = new HashMap();
        this.f49578h = new HashMap();
        this.f49575e = (EnumC16951E) Objects.requireNonNull(enumC16951E, "textStyle");
        this.f49576f = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0102  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // p315j$.time.format.C16972t, p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo56170h(p315j$.time.format.C16976x r14, java.lang.StringBuilder r15) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.time.format.C16973u.mo56170h(j$.time.format.x, java.lang.StringBuilder):boolean");
    }

    @Override // p315j$.time.format.C16972t
    /* renamed from: a */
    public final C16966n mo56191a(C16974v c16974v) {
        C16966n c16966n;
        if (this.f49575e == EnumC16951E.NARROW) {
            return super.mo56191a(c16974v);
        }
        Locale locale = c16974v.f49579a.f49503b;
        boolean z11 = c16974v.f49580b;
        Set set = C17022h.f49707d;
        int size = set.size();
        Map map = z11 ? this.f49577g : this.f49578h;
        Map.Entry entry = (Map.Entry) map.get(locale);
        if (entry != null && ((Integer) entry.getKey()).intValue() == size && (c16966n = (C16966n) ((SoftReference) entry.getValue()).get()) != null) {
            return c16966n;
        }
        C16966n c16966n2 = c16974v.f49580b ? new C16966n("", null, null) : new C16965m("", null, null);
        for (String[] strArr : DateFormatSymbols.getInstance(locale).getZoneStrings()) {
            String str = strArr[0];
            if (set.contains(str)) {
                c16966n2.m56187a(str, str);
                HashMap map2 = (HashMap) AbstractC16952F.f49521d;
                String str2 = (String) map2.get(str);
                if (str2 == null) {
                    HashMap map3 = (HashMap) AbstractC16952F.f49524g;
                    if (map3.containsKey(str)) {
                        str = (String) map3.get(str);
                        str2 = (String) map2.get(str);
                    }
                }
                if (str2 != null) {
                    Map map4 = (Map) ((HashMap) AbstractC16952F.f49523f).get(str2);
                    str = (map4 == null || !map4.containsKey(locale.getCountry())) ? (String) ((HashMap) AbstractC16952F.f49522e).get(str2) : (String) map4.get(locale.getCountry());
                }
                HashMap map5 = (HashMap) AbstractC16952F.f49524g;
                if (map5.containsKey(str)) {
                    str = (String) map5.get(str);
                }
                for (int i11 = this.f49575e == EnumC16951E.FULL ? 1 : 2; i11 < strArr.length; i11 += 2) {
                    c16966n2.m56187a(strArr[i11], str);
                }
            }
        }
        map.put(locale, new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), new SoftReference(c16966n2)));
        return c16966n2;
    }
}
