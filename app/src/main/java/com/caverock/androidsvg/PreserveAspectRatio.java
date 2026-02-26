package com.caverock.androidsvg;

/* loaded from: classes4.dex */
public class PreserveAspectRatio {

    /* renamed from: c */
    public static final PreserveAspectRatio f26183c = new PreserveAspectRatio(null, null);

    /* renamed from: d */
    public static final PreserveAspectRatio f26184d = new PreserveAspectRatio(Alignment.none, null);

    /* renamed from: e */
    public static final PreserveAspectRatio f26185e;

    /* renamed from: f */
    public static final PreserveAspectRatio f26186f;

    /* renamed from: g */
    public static final PreserveAspectRatio f26187g;

    /* renamed from: h */
    public static final PreserveAspectRatio f26188h;

    /* renamed from: i */
    public static final PreserveAspectRatio f26189i;

    /* renamed from: j */
    public static final PreserveAspectRatio f26190j;

    /* renamed from: k */
    public static final PreserveAspectRatio f26191k;

    /* renamed from: a */
    public Alignment f26192a;

    /* renamed from: b */
    public Scale f26193b;

    public enum Alignment {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    public enum Scale {
        meet,
        slice
    }

    static {
        Alignment alignment = Alignment.xMidYMid;
        Scale scale = Scale.meet;
        f26185e = new PreserveAspectRatio(alignment, scale);
        Alignment alignment2 = Alignment.xMinYMin;
        f26186f = new PreserveAspectRatio(alignment2, scale);
        f26187g = new PreserveAspectRatio(Alignment.xMaxYMax, scale);
        f26188h = new PreserveAspectRatio(Alignment.xMidYMin, scale);
        f26189i = new PreserveAspectRatio(Alignment.xMidYMax, scale);
        Scale scale2 = Scale.slice;
        f26190j = new PreserveAspectRatio(alignment, scale2);
        f26191k = new PreserveAspectRatio(alignment2, scale2);
    }

    public PreserveAspectRatio(Alignment alignment, Scale scale) {
        this.f26192a = alignment;
        this.f26193b = scale;
    }

    /* renamed from: a */
    public Alignment m32001a() {
        return this.f26192a;
    }

    /* renamed from: b */
    public Scale m32002b() {
        return this.f26193b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PreserveAspectRatio preserveAspectRatio = (PreserveAspectRatio) obj;
        return this.f26192a == preserveAspectRatio.f26192a && this.f26193b == preserveAspectRatio.f26193b;
    }

    public String toString() {
        return this.f26192a + " " + this.f26193b;
    }
}
