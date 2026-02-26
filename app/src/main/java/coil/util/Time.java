package coil.util;

import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class Time {

    /* renamed from: a */
    public static final Time f13104a = new Time();

    /* renamed from: b */
    public static Function0 f13105b = Time$provider$1.INSTANCE;

    /* renamed from: a */
    public final long m16505a() {
        return ((Number) f13105b.invoke()).longValue();
    }
}
