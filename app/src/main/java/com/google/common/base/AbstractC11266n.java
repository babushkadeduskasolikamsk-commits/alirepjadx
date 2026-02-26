package com.google.common.base;

import java.util.Locale;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* renamed from: com.google.common.base.n */
/* loaded from: classes5.dex */
public abstract class AbstractC11266n {

    /* renamed from: a */
    public static final Logger f34955a = Logger.getLogger(AbstractC11266n.class.getName());

    /* renamed from: b */
    public static final InterfaceC11265m f34956b = m40596d();

    /* renamed from: com.google.common.base.n$b */
    public static final class b implements InterfaceC11265m {
        public b() {
        }

        @Override // com.google.common.base.InterfaceC11265m
        /* renamed from: a */
        public AbstractC11257e mo40591a(String str) {
            return new JdkPattern(Pattern.compile(str));
        }

        @Override // com.google.common.base.InterfaceC11265m
        /* renamed from: b */
        public boolean mo40592b() {
            return true;
        }
    }

    /* renamed from: a */
    public static AbstractC11257e m40593a(String str) {
        AbstractC11267o.m40615p(str);
        return f34956b.mo40591a(str);
    }

    /* renamed from: b */
    public static String m40594b(String str) {
        if (m40598f(str)) {
            return null;
        }
        return str;
    }

    /* renamed from: c */
    public static String m40595c(double d11) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d11));
    }

    /* renamed from: d */
    public static InterfaceC11265m m40596d() {
        return new b();
    }

    /* renamed from: e */
    public static boolean m40597e() {
        return f34956b.mo40592b();
    }

    /* renamed from: f */
    public static boolean m40598f(String str) {
        return str == null || str.isEmpty();
    }

    /* renamed from: g */
    public static long m40599g() {
        return System.nanoTime();
    }
}
