package mw;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p724wx.AbstractC22842c;
import p724wx.C22840a;
import p761xx.C23049b;

/* renamed from: mw.a */
/* loaded from: classes.dex */
public final class C19252a extends AbstractC22842c {

    /* renamed from: A */
    public static final ReadOnlyProperty f56371A;

    /* renamed from: B */
    public static final ReadOnlyProperty f56372B;

    /* renamed from: C */
    public static final ReadOnlyProperty f56373C;

    /* renamed from: d */
    public static final C19252a f56374d;

    /* renamed from: e */
    public static final /* synthetic */ KProperty[] f56375e;

    /* renamed from: f */
    public static final ReadOnlyProperty f56376f;

    /* renamed from: g */
    public static final ReadOnlyProperty f56377g;

    /* renamed from: h */
    public static final ReadOnlyProperty f56378h;

    /* renamed from: i */
    public static final ReadOnlyProperty f56379i;

    /* renamed from: j */
    public static final ReadOnlyProperty f56380j;

    /* renamed from: k */
    public static final ReadOnlyProperty f56381k;

    /* renamed from: l */
    public static final ReadOnlyProperty f56382l;

    /* renamed from: m */
    public static final ReadOnlyProperty f56383m;

    /* renamed from: n */
    public static final ReadOnlyProperty f56384n;

    /* renamed from: o */
    public static final ReadOnlyProperty f56385o;

    /* renamed from: p */
    public static final ReadOnlyProperty f56386p;

    /* renamed from: q */
    public static final ReadOnlyProperty f56387q;

    /* renamed from: r */
    public static final ReadOnlyProperty f56388r;

    /* renamed from: s */
    public static final ReadOnlyProperty f56389s;

    /* renamed from: t */
    public static final ReadOnlyProperty f56390t;

    /* renamed from: u */
    public static final ReadOnlyProperty f56391u;

    /* renamed from: v */
    public static final ReadOnlyProperty f56392v;

    /* renamed from: w */
    public static final ReadOnlyProperty f56393w;

    /* renamed from: x */
    public static final ReadOnlyProperty f56394x;

    /* renamed from: y */
    public static final ReadOnlyProperty f56395y;

    /* renamed from: z */
    public static final ReadOnlyProperty f56396z;

    static {
        KProperty<?>[] kPropertyArr = {Reflection.property1(new PropertyReference1Impl(C19252a.class, "createInstant", "getCreateInstant()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "createNowInstant", "getCreateNowInstant()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "getInstantField", "getGetInstantField()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "createSystemDefaultTimeZone", "getCreateSystemDefaultTimeZone()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "createUTCTimeZone", "getCreateUTCTimeZone()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "createTimeZoneById", "getCreateTimeZoneById()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "getLocalDateTimeField", "getGetLocalDateTimeField()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "convertInstantToLocalDateTime", "getConvertInstantToLocalDateTime()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "createLocalDateTimeFromComponents", "getCreateLocalDateTimeFromComponents()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "createLocalDateFromComponents", "getCreateLocalDateFromComponents()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "getLocalDateField", "getGetLocalDateField()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "createLocalTimeFromComponents", "getCreateLocalTimeFromComponents()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "getLocalTimeField", "getGetLocalTimeField()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "convertLocalDateTimeToInstant", "getConvertLocalDateTimeToInstant()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "convertLocalDateToLocalDateTime", "getConvertLocalDateToLocalDateTime()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "getZeroLocalTime", "getGetZeroLocalTime()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "convertDateTimeUnitToStringByFormat", "getConvertDateTimeUnitToStringByFormat()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "convertStringToDateTimeUnitByFormat", "getConvertStringToDateTimeUnitByFormat()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "durationBetweenInstants", "getDurationBetweenInstants()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "getDurationWholeField", "getGetDurationWholeField()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "getDurationField", "getGetDurationField()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "remainingDuration", "getRemainingDuration()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "intToDuration", "getIntToDuration()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C19252a.class, "instantPlusDuration", "getInstantPlusDuration()Lcom/fusion/identifiers/functions/base/FunctionId;", 0))};
        f56375e = kPropertyArr;
        C19252a c19252a = new C19252a();
        f56374d = c19252a;
        f56376f = (ReadOnlyProperty) c19252a.m72471b(0).provideDelegate(c19252a, kPropertyArr[0]);
        f56377g = (ReadOnlyProperty) c19252a.m72471b(1).provideDelegate(c19252a, kPropertyArr[1]);
        f56378h = (ReadOnlyProperty) c19252a.m72471b(2).provideDelegate(c19252a, kPropertyArr[2]);
        f56379i = (ReadOnlyProperty) c19252a.m72471b(3).provideDelegate(c19252a, kPropertyArr[3]);
        f56380j = (ReadOnlyProperty) c19252a.m72471b(4).provideDelegate(c19252a, kPropertyArr[4]);
        f56381k = (ReadOnlyProperty) c19252a.m72471b(5).provideDelegate(c19252a, kPropertyArr[5]);
        f56382l = (ReadOnlyProperty) c19252a.m72471b(6).provideDelegate(c19252a, kPropertyArr[6]);
        f56383m = (ReadOnlyProperty) c19252a.m72471b(7).provideDelegate(c19252a, kPropertyArr[7]);
        f56384n = (ReadOnlyProperty) c19252a.m72471b(8).provideDelegate(c19252a, kPropertyArr[8]);
        f56385o = (ReadOnlyProperty) c19252a.m72471b(9).provideDelegate(c19252a, kPropertyArr[9]);
        f56386p = (ReadOnlyProperty) c19252a.m72471b(10).provideDelegate(c19252a, kPropertyArr[10]);
        f56387q = (ReadOnlyProperty) c19252a.m72471b(11).provideDelegate(c19252a, kPropertyArr[11]);
        f56388r = (ReadOnlyProperty) c19252a.m72471b(12).provideDelegate(c19252a, kPropertyArr[12]);
        f56389s = (ReadOnlyProperty) c19252a.m72471b(13).provideDelegate(c19252a, kPropertyArr[13]);
        f56390t = (ReadOnlyProperty) c19252a.m72471b(14).provideDelegate(c19252a, kPropertyArr[14]);
        f56391u = (ReadOnlyProperty) c19252a.m72471b(15).provideDelegate(c19252a, kPropertyArr[15]);
        f56392v = (ReadOnlyProperty) c19252a.m72471b(16).provideDelegate(c19252a, kPropertyArr[16]);
        f56393w = (ReadOnlyProperty) c19252a.m72471b(17).provideDelegate(c19252a, kPropertyArr[17]);
        f56394x = (ReadOnlyProperty) c19252a.m72471b(18).provideDelegate(c19252a, kPropertyArr[18]);
        f56395y = (ReadOnlyProperty) c19252a.m72471b(19).provideDelegate(c19252a, kPropertyArr[19]);
        f56396z = (ReadOnlyProperty) c19252a.m72471b(20).provideDelegate(c19252a, kPropertyArr[20]);
        f56371A = (ReadOnlyProperty) c19252a.m72471b(21).provideDelegate(c19252a, kPropertyArr[21]);
        f56372B = (ReadOnlyProperty) c19252a.m72471b(22).provideDelegate(c19252a, kPropertyArr[22]);
        f56373C = (ReadOnlyProperty) c19252a.m72471b(23).provideDelegate(c19252a, kPropertyArr[23]);
    }

    public C19252a() {
        super(C23049b.f68420a.m73016c(), null);
    }

    /* renamed from: A */
    public final C22840a m61782A() {
        return (C22840a) f56371A.getValue(this, f56375e[21]);
    }

    /* renamed from: d */
    public final C22840a m61783d() {
        return (C22840a) f56392v.getValue(this, f56375e[16]);
    }

    /* renamed from: e */
    public final C22840a m61784e() {
        return (C22840a) f56383m.getValue(this, f56375e[7]);
    }

    /* renamed from: f */
    public final C22840a m61785f() {
        return (C22840a) f56389s.getValue(this, f56375e[13]);
    }

    /* renamed from: g */
    public final C22840a m61786g() {
        return (C22840a) f56390t.getValue(this, f56375e[14]);
    }

    /* renamed from: h */
    public final C22840a m61787h() {
        return (C22840a) f56393w.getValue(this, f56375e[17]);
    }

    /* renamed from: i */
    public final C22840a m61788i() {
        return (C22840a) f56376f.getValue(this, f56375e[0]);
    }

    /* renamed from: j */
    public final C22840a m61789j() {
        return (C22840a) f56385o.getValue(this, f56375e[9]);
    }

    /* renamed from: k */
    public final C22840a m61790k() {
        return (C22840a) f56384n.getValue(this, f56375e[8]);
    }

    /* renamed from: l */
    public final C22840a m61791l() {
        return (C22840a) f56387q.getValue(this, f56375e[11]);
    }

    /* renamed from: m */
    public final C22840a m61792m() {
        return (C22840a) f56377g.getValue(this, f56375e[1]);
    }

    /* renamed from: n */
    public final C22840a m61793n() {
        return (C22840a) f56379i.getValue(this, f56375e[3]);
    }

    /* renamed from: o */
    public final C22840a m61794o() {
        return (C22840a) f56381k.getValue(this, f56375e[5]);
    }

    /* renamed from: p */
    public final C22840a m61795p() {
        return (C22840a) f56380j.getValue(this, f56375e[4]);
    }

    /* renamed from: q */
    public final C22840a m61796q() {
        return (C22840a) f56394x.getValue(this, f56375e[18]);
    }

    /* renamed from: r */
    public final C22840a m61797r() {
        return (C22840a) f56396z.getValue(this, f56375e[20]);
    }

    /* renamed from: s */
    public final C22840a m61798s() {
        return (C22840a) f56395y.getValue(this, f56375e[19]);
    }

    /* renamed from: t */
    public final C22840a m61799t() {
        return (C22840a) f56378h.getValue(this, f56375e[2]);
    }

    /* renamed from: u */
    public final C22840a m61800u() {
        return (C22840a) f56386p.getValue(this, f56375e[10]);
    }

    /* renamed from: v */
    public final C22840a m61801v() {
        return (C22840a) f56382l.getValue(this, f56375e[6]);
    }

    /* renamed from: w */
    public final C22840a m61802w() {
        return (C22840a) f56388r.getValue(this, f56375e[12]);
    }

    /* renamed from: x */
    public final C22840a m61803x() {
        return (C22840a) f56391u.getValue(this, f56375e[15]);
    }

    /* renamed from: y */
    public final C22840a m61804y() {
        return (C22840a) f56373C.getValue(this, f56375e[23]);
    }

    /* renamed from: z */
    public final C22840a m61805z() {
        return (C22840a) f56372B.getValue(this, f56375e[22]);
    }
}
