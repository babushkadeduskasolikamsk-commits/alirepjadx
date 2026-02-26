package com.caverock.androidsvg;

import com.caverock.androidsvg.CSSParser;
import com.caverock.androidsvg.SVG;

/* renamed from: com.caverock.androidsvg.d */
/* loaded from: classes4.dex */
public class C8541d {

    /* renamed from: a */
    public CSSParser.C8469n f26432a;

    /* renamed from: b */
    public PreserveAspectRatio f26433b;

    /* renamed from: c */
    public String f26434c;

    /* renamed from: d */
    public SVG.C8475b f26435d;

    /* renamed from: e */
    public String f26436e;

    /* renamed from: f */
    public SVG.C8475b f26437f;

    public C8541d() {
        this.f26432a = null;
        this.f26433b = null;
        this.f26434c = null;
        this.f26435d = null;
        this.f26436e = null;
        this.f26437f = null;
    }

    /* renamed from: a */
    public C8541d m32236a(String str) {
        this.f26432a = new CSSParser(CSSParser.Source.RenderOptions).m31963d(str);
        return this;
    }

    /* renamed from: b */
    public boolean m32237b() {
        CSSParser.C8469n c8469n = this.f26432a;
        return c8469n != null && c8469n.m31991f() > 0;
    }

    /* renamed from: c */
    public boolean m32238c() {
        return this.f26433b != null;
    }

    /* renamed from: d */
    public boolean m32239d() {
        return this.f26434c != null;
    }

    /* renamed from: e */
    public boolean m32240e() {
        return this.f26436e != null;
    }

    /* renamed from: f */
    public boolean m32241f() {
        return this.f26435d != null;
    }

    /* renamed from: g */
    public boolean m32242g() {
        return this.f26437f != null;
    }

    /* renamed from: h */
    public C8541d m32243h(float f11, float f12, float f13, float f14) {
        this.f26437f = new SVG.C8475b(f11, f12, f13, f14);
        return this;
    }

    public C8541d(C8541d c8541d) {
        this.f26432a = null;
        this.f26433b = null;
        this.f26434c = null;
        this.f26435d = null;
        this.f26436e = null;
        this.f26437f = null;
        if (c8541d == null) {
            return;
        }
        this.f26432a = c8541d.f26432a;
        this.f26433b = c8541d.f26433b;
        this.f26435d = c8541d.f26435d;
        this.f26436e = c8541d.f26436e;
        this.f26437f = c8541d.f26437f;
    }
}
