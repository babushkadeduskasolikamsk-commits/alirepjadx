package ru.p590ok.tracer.lite.crash.report;

import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: ru.ok.tracer.lite.crash.report.c */
/* loaded from: classes6.dex */
public abstract class AbstractC21296c {
    /* renamed from: a */
    public static final boolean m68479a() {
        try {
            Class.forName("ru.ok.tracer.Tracer");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static final boolean m68480b() {
        try {
            String str = "ru.ok.tracer.lite.crash.report" + ((char) ((Random.INSTANCE.nextInt() * Integer.parseInt("0")) + 46)) + "SeemsUnused";
            return true ^ Intrinsics.areEqual(Class.forName(str).getName(), str);
        } catch (Throwable unused) {
            return true;
        }
    }
}
