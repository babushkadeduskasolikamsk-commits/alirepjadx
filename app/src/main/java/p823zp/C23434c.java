package p823zp;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import p180e7.C14178e;

/* renamed from: zp.c */
/* loaded from: classes4.dex */
public final class C23434c extends C14178e {

    /* renamed from: i */
    public final Activity f69837i;

    /* renamed from: j */
    public String f69838j;

    /* renamed from: k */
    public String f69839k;

    /* renamed from: l */
    public int f69840l;

    /* renamed from: m */
    public int f69841m;

    /* renamed from: n */
    public boolean f69842n;

    /* renamed from: o */
    public String f69843o;

    /* renamed from: p */
    public String f69844p;

    /* renamed from: q */
    public boolean f69845q;

    /* renamed from: r */
    public String f69846r;

    public C23434c(int i11, Activity activity) {
        super(i11);
        this.f69837i = activity;
        this.f69840l = 204800;
        this.f69841m = 1000;
        this.f69842n = true;
        this.f69844p = "";
        this.f69845q = true;
    }

    @Override // p180e7.C14178e
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C23433b mo50147f() {
        C23433b c23433b = new C23433b(this.f41921h, this.f58653a, this.f58655c, this.f58656d);
        c23433b.m74164K(this.f69841m).m74165L(this.f69840l).m74167N(this.f69838j).m74166M(this.f69842n).m74169P(this.f69839k).m74162I(this.f69837i).m74161H(this.f69844p).m74163J(this.f69843o).m74168O(this.f69846r).m74159F(this.f69845q).m64236q(this.f58654b);
        if (this.f58658f != null) {
            c23433b.m64217u().putAll(this.f58658f);
        }
        c23433b.m64222z(this.f58657e);
        return c23433b;
    }

    /* renamed from: n */
    public final C23434c m74171n(String bizCode) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        this.f69844p = bizCode;
        return this;
    }

    /* renamed from: o */
    public final C23434c m74172o(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.f69843o = host;
        return this;
    }

    /* renamed from: p */
    public final C23434c m74173p(String str) {
        this.f69838j = str;
        return this;
    }

    /* renamed from: q */
    public final C23434c m74174q(String str) {
        this.f69839k = str;
        return this;
    }
}
