package com.caverock.androidsvg;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import com.caverock.androidsvg.CSSParser;
import com.caverock.androidsvg.PreserveAspectRatio;
import com.caverock.androidsvg.SVG;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;
import kotlin.KotlinVersion;

/* renamed from: com.caverock.androidsvg.e */
/* loaded from: classes4.dex */
public class C8542e {

    /* renamed from: i */
    public static HashSet f26438i;

    /* renamed from: a */
    public Canvas f26439a;

    /* renamed from: b */
    public float f26440b;

    /* renamed from: c */
    public SVG f26441c;

    /* renamed from: d */
    public h f26442d;

    /* renamed from: e */
    public Stack f26443e;

    /* renamed from: f */
    public Stack f26444f;

    /* renamed from: g */
    public Stack f26445g;

    /* renamed from: h */
    public CSSParser.C8468m f26446h = null;

    /* renamed from: com.caverock.androidsvg.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26447a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f26448b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f26449c;

        static {
            int[] iArr = new int[SVG.Style.LineJoin.values().length];
            f26449c = iArr;
            try {
                iArr[SVG.Style.LineJoin.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26449c[SVG.Style.LineJoin.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26449c[SVG.Style.LineJoin.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[SVG.Style.LineCap.values().length];
            f26448b = iArr2;
            try {
                iArr2[SVG.Style.LineCap.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26448b[SVG.Style.LineCap.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26448b[SVG.Style.LineCap.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[PreserveAspectRatio.Alignment.values().length];
            f26447a = iArr3;
            try {
                iArr3[PreserveAspectRatio.Alignment.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26447a[PreserveAspectRatio.Alignment.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26447a[PreserveAspectRatio.Alignment.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26447a[PreserveAspectRatio.Alignment.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26447a[PreserveAspectRatio.Alignment.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26447a[PreserveAspectRatio.Alignment.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26447a[PreserveAspectRatio.Alignment.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26447a[PreserveAspectRatio.Alignment.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* renamed from: com.caverock.androidsvg.e$b */
    public class b implements SVG.InterfaceC8519w {

        /* renamed from: b */
        public float f26451b;

        /* renamed from: c */
        public float f26452c;

        /* renamed from: h */
        public boolean f26457h;

        /* renamed from: a */
        public List f26450a = new ArrayList();

        /* renamed from: d */
        public c f26453d = null;

        /* renamed from: e */
        public boolean f26454e = false;

        /* renamed from: f */
        public boolean f26455f = true;

        /* renamed from: g */
        public int f26456g = -1;

        public b(SVG.C8517v c8517v) {
            if (c8517v == null) {
                return;
            }
            c8517v.m32070h(this);
            if (this.f26457h) {
                this.f26453d.m32350b((c) this.f26450a.get(this.f26456g));
                this.f26450a.set(this.f26456g, this.f26453d);
                this.f26457h = false;
            }
            c cVar = this.f26453d;
            if (cVar != null) {
                this.f26450a.add(cVar);
            }
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: a */
        public void mo32063a(float f11, float f12, float f13, float f14) {
            this.f26453d.m32349a(f11, f12);
            this.f26450a.add(this.f26453d);
            this.f26453d = C8542e.this.new c(f13, f14, f13 - f11, f14 - f12);
            this.f26457h = false;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: b */
        public void mo32064b(float f11, float f12) {
            if (this.f26457h) {
                this.f26453d.m32350b((c) this.f26450a.get(this.f26456g));
                this.f26450a.set(this.f26456g, this.f26453d);
                this.f26457h = false;
            }
            c cVar = this.f26453d;
            if (cVar != null) {
                this.f26450a.add(cVar);
            }
            this.f26451b = f11;
            this.f26452c = f12;
            this.f26453d = C8542e.this.new c(f11, f12, 0.0f, 0.0f);
            this.f26456g = this.f26450a.size();
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: c */
        public void mo32065c(float f11, float f12, float f13, float f14, float f15, float f16) {
            if (this.f26455f || this.f26454e) {
                this.f26453d.m32349a(f11, f12);
                this.f26450a.add(this.f26453d);
                this.f26454e = false;
            }
            this.f26453d = C8542e.this.new c(f15, f16, f15 - f13, f16 - f14);
            this.f26457h = false;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        public void close() {
            this.f26450a.add(this.f26453d);
            mo32067e(this.f26451b, this.f26452c);
            this.f26457h = true;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: d */
        public void mo32066d(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15) {
            this.f26454e = true;
            this.f26455f = false;
            c cVar = this.f26453d;
            C8542e.m32254h(cVar.f26459a, cVar.f26460b, f11, f12, f13, z11, z12, f14, f15, this);
            this.f26455f = true;
            this.f26457h = false;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: e */
        public void mo32067e(float f11, float f12) {
            this.f26453d.m32349a(f11, f12);
            this.f26450a.add(this.f26453d);
            C8542e c8542e = C8542e.this;
            c cVar = this.f26453d;
            this.f26453d = c8542e.new c(f11, f12, f11 - cVar.f26459a, f12 - cVar.f26460b);
            this.f26457h = false;
        }

        /* renamed from: f */
        public List m32348f() {
            return this.f26450a;
        }
    }

    /* renamed from: com.caverock.androidsvg.e$c */
    public class c {

        /* renamed from: a */
        public float f26459a;

        /* renamed from: b */
        public float f26460b;

        /* renamed from: c */
        public float f26461c;

        /* renamed from: d */
        public float f26462d;

        /* renamed from: e */
        public boolean f26463e = false;

        public c(float f11, float f12, float f13, float f14) {
            this.f26461c = 0.0f;
            this.f26462d = 0.0f;
            this.f26459a = f11;
            this.f26460b = f12;
            double dSqrt = Math.sqrt((f13 * f13) + (f14 * f14));
            if (dSqrt != 0.0d) {
                this.f26461c = (float) (f13 / dSqrt);
                this.f26462d = (float) (f14 / dSqrt);
            }
        }

        /* renamed from: a */
        public void m32349a(float f11, float f12) {
            float f13 = f11 - this.f26459a;
            float f14 = f12 - this.f26460b;
            double dSqrt = Math.sqrt((f13 * f13) + (f14 * f14));
            if (dSqrt != 0.0d) {
                f13 = (float) (f13 / dSqrt);
                f14 = (float) (f14 / dSqrt);
            }
            float f15 = this.f26461c;
            if (f13 != (-f15) || f14 != (-this.f26462d)) {
                this.f26461c = f15 + f13;
                this.f26462d += f14;
            } else {
                this.f26463e = true;
                this.f26461c = -f14;
                this.f26462d = f13;
            }
        }

        /* renamed from: b */
        public void m32350b(c cVar) {
            float f11 = cVar.f26461c;
            float f12 = this.f26461c;
            if (f11 == (-f12)) {
                float f13 = cVar.f26462d;
                if (f13 == (-this.f26462d)) {
                    this.f26463e = true;
                    this.f26461c = -f13;
                    this.f26462d = cVar.f26461c;
                    return;
                }
            }
            this.f26461c = f12 + f11;
            this.f26462d += cVar.f26462d;
        }

        public String toString() {
            return "(" + this.f26459a + "," + this.f26460b + " " + this.f26461c + "," + this.f26462d + ")";
        }
    }

    /* renamed from: com.caverock.androidsvg.e$d */
    public class d implements SVG.InterfaceC8519w {

        /* renamed from: a */
        public Path f26465a = new Path();

        /* renamed from: b */
        public float f26466b;

        /* renamed from: c */
        public float f26467c;

        public d(SVG.C8517v c8517v) {
            if (c8517v == null) {
                return;
            }
            c8517v.m32070h(this);
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: a */
        public void mo32063a(float f11, float f12, float f13, float f14) {
            this.f26465a.quadTo(f11, f12, f13, f14);
            this.f26466b = f13;
            this.f26467c = f14;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: b */
        public void mo32064b(float f11, float f12) {
            this.f26465a.moveTo(f11, f12);
            this.f26466b = f11;
            this.f26467c = f12;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: c */
        public void mo32065c(float f11, float f12, float f13, float f14, float f15, float f16) {
            this.f26465a.cubicTo(f11, f12, f13, f14, f15, f16);
            this.f26466b = f15;
            this.f26467c = f16;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        public void close() {
            this.f26465a.close();
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: d */
        public void mo32066d(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15) {
            C8542e.m32254h(this.f26466b, this.f26467c, f11, f12, f13, z11, z12, f14, f15, this);
            this.f26466b = f14;
            this.f26467c = f15;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: e */
        public void mo32067e(float f11, float f12) {
            this.f26465a.lineTo(f11, f12);
            this.f26466b = f11;
            this.f26467c = f12;
        }

        /* renamed from: f */
        public Path m32351f() {
            return this.f26465a;
        }
    }

    /* renamed from: com.caverock.androidsvg.e$e */
    public class e extends f {

        /* renamed from: e */
        public Path f26469e;

        public e(Path path, float f11, float f12) {
            super(f11, f12);
            this.f26469e = path;
        }

        @Override // com.caverock.androidsvg.C8542e.f, com.caverock.androidsvg.C8542e.j
        /* renamed from: b */
        public void mo32352b(String str) {
            String str2;
            if (C8542e.this.m32307Y0()) {
                if (C8542e.this.f26442d.f26479b) {
                    str2 = str;
                    C8542e.this.f26439a.drawTextOnPath(str2, this.f26469e, this.f26471b, this.f26472c, C8542e.this.f26442d.f26481d);
                } else {
                    str2 = str;
                }
                if (C8542e.this.f26442d.f26480c) {
                    C8542e.this.f26439a.drawTextOnPath(str2, this.f26469e, this.f26471b, this.f26472c, C8542e.this.f26442d.f26482e);
                }
            } else {
                str2 = str;
            }
            this.f26471b += C8542e.this.f26442d.f26481d.measureText(str2);
        }
    }

    /* renamed from: com.caverock.androidsvg.e$f */
    public class f extends j {

        /* renamed from: b */
        public float f26471b;

        /* renamed from: c */
        public float f26472c;

        public f(float f11, float f12) {
            super(C8542e.this, null);
            this.f26471b = f11;
            this.f26472c = f12;
        }

        @Override // com.caverock.androidsvg.C8542e.j
        /* renamed from: b */
        public void mo32352b(String str) {
            C8542e.m32259y("TextSequence render", new Object[0]);
            if (C8542e.this.m32307Y0()) {
                if (C8542e.this.f26442d.f26479b) {
                    C8542e.this.f26439a.drawText(str, this.f26471b, this.f26472c, C8542e.this.f26442d.f26481d);
                }
                if (C8542e.this.f26442d.f26480c) {
                    C8542e.this.f26439a.drawText(str, this.f26471b, this.f26472c, C8542e.this.f26442d.f26482e);
                }
            }
            this.f26471b += C8542e.this.f26442d.f26481d.measureText(str);
        }
    }

    /* renamed from: com.caverock.androidsvg.e$g */
    public class g extends j {

        /* renamed from: b */
        public float f26474b;

        /* renamed from: c */
        public float f26475c;

        /* renamed from: d */
        public Path f26476d;

        public g(float f11, float f12, Path path) {
            super(C8542e.this, null);
            this.f26474b = f11;
            this.f26475c = f12;
            this.f26476d = path;
        }

        @Override // com.caverock.androidsvg.C8542e.j
        /* renamed from: a */
        public boolean mo32353a(SVG.AbstractC8520w0 abstractC8520w0) {
            if (!(abstractC8520w0 instanceof SVG.C8522x0)) {
                return true;
            }
            C8542e.m32246Z0("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // com.caverock.androidsvg.C8542e.j
        /* renamed from: b */
        public void mo32352b(String str) {
            String str2;
            if (C8542e.this.m32307Y0()) {
                Path path = new Path();
                str2 = str;
                C8542e.this.f26442d.f26481d.getTextPath(str2, 0, str.length(), this.f26474b, this.f26475c, path);
                this.f26476d.addPath(path);
            } else {
                str2 = str;
            }
            this.f26474b += C8542e.this.f26442d.f26481d.measureText(str2);
        }
    }

    /* renamed from: com.caverock.androidsvg.e$i */
    public class i extends j {

        /* renamed from: b */
        public float f26487b;

        /* renamed from: c */
        public float f26488c;

        /* renamed from: d */
        public RectF f26489d;

        public i(float f11, float f12) {
            super(C8542e.this, null);
            this.f26489d = new RectF();
            this.f26487b = f11;
            this.f26488c = f12;
        }

        @Override // com.caverock.androidsvg.C8542e.j
        /* renamed from: a */
        public boolean mo32353a(SVG.AbstractC8520w0 abstractC8520w0) {
            if (!(abstractC8520w0 instanceof SVG.C8522x0)) {
                return true;
            }
            SVG.C8522x0 c8522x0 = (SVG.C8522x0) abstractC8520w0;
            SVG.C8498l0 c8498l0M32024u = abstractC8520w0.f26316a.m32024u(c8522x0.f26369o);
            if (c8498l0M32024u == null) {
                C8542e.m32244F("TextPath path reference '%s' not found", c8522x0.f26369o);
                return false;
            }
            SVG.C8515u c8515u = (SVG.C8515u) c8498l0M32024u;
            Path pathM32351f = C8542e.this.new d(c8515u.f26354o).m32351f();
            Matrix matrix = c8515u.f26310n;
            if (matrix != null) {
                pathM32351f.transform(matrix);
            }
            RectF rectF = new RectF();
            pathM32351f.computeBounds(rectF, true);
            this.f26489d.union(rectF);
            return false;
        }

        @Override // com.caverock.androidsvg.C8542e.j
        /* renamed from: b */
        public void mo32352b(String str) {
            if (C8542e.this.m32307Y0()) {
                Rect rect = new Rect();
                C8542e.this.f26442d.f26481d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f26487b, this.f26488c);
                this.f26489d.union(rectF);
            }
            this.f26487b += C8542e.this.f26442d.f26481d.measureText(str);
        }
    }

    /* renamed from: com.caverock.androidsvg.e$j */
    public abstract class j {
        public j() {
        }

        /* renamed from: a */
        public boolean mo32353a(SVG.AbstractC8520w0 abstractC8520w0) {
            return true;
        }

        /* renamed from: b */
        public abstract void mo32352b(String str);

        public /* synthetic */ j(C8542e c8542e, a aVar) {
            this();
        }
    }

    public C8542e(Canvas canvas, float f11) {
        this.f26439a = canvas;
        this.f26440b = f11;
    }

    /* renamed from: F */
    public static void m32244F(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    /* renamed from: V */
    public static synchronized void m32245V() {
        HashSet hashSet = new HashSet();
        f26438i = hashSet;
        hashSet.add("Structure");
        f26438i.add("BasicStructure");
        f26438i.add("ConditionalProcessing");
        f26438i.add("Image");
        f26438i.add("Style");
        f26438i.add("ViewportAttribute");
        f26438i.add("Shape");
        f26438i.add("BasicText");
        f26438i.add("PaintAttribute");
        f26438i.add("BasicPaintAttribute");
        f26438i.add("OpacityAttribute");
        f26438i.add("BasicGraphicsAttribute");
        f26438i.add("Marker");
        f26438i.add("Gradient");
        f26438i.add("Pattern");
        f26438i.add("Clip");
        f26438i.add("BasicClip");
        f26438i.add("Mask");
        f26438i.add("View");
    }

    /* renamed from: Z0 */
    public static void m32246Z0(String str, Object... objArr) {
        String.format(str, objArr);
    }

    /* renamed from: h */
    public static void m32254h(float f11, float f12, float f13, float f14, float f15, boolean z11, boolean z12, float f16, float f17, SVG.InterfaceC8519w interfaceC8519w) {
        if (f11 == f16 && f12 == f17) {
            return;
        }
        if (f13 == 0.0f || f14 == 0.0f) {
            interfaceC8519w.mo32067e(f16, f17);
            return;
        }
        float fAbs = Math.abs(f13);
        float fAbs2 = Math.abs(f14);
        double radians = Math.toRadians(f15 % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d11 = (f11 - f16) / 2.0d;
        double d12 = (f12 - f17) / 2.0d;
        double d13 = (dCos * d11) + (dSin * d12);
        double d14 = ((-dSin) * d11) + (dCos * d12);
        double d15 = fAbs * fAbs;
        double d16 = fAbs2 * fAbs2;
        double d17 = d13 * d13;
        double d18 = d14 * d14;
        double d19 = (d17 / d15) + (d18 / d16);
        if (d19 > 0.99999d) {
            double dSqrt = Math.sqrt(d19) * 1.00001d;
            fAbs = (float) (fAbs * dSqrt);
            fAbs2 = (float) (dSqrt * fAbs2);
            d15 = fAbs * fAbs;
            d16 = fAbs2 * fAbs2;
        }
        double d21 = z11 == z12 ? -1.0d : 1.0d;
        double d22 = d15 * d16;
        double d23 = d15 * d18;
        double d24 = d16 * d17;
        double d25 = ((d22 - d23) - d24) / (d23 + d24);
        if (d25 < 0.0d) {
            d25 = 0.0d;
        }
        double dSqrt2 = d21 * Math.sqrt(d25);
        double d26 = fAbs;
        double d27 = fAbs2;
        double d28 = ((d26 * d14) / d27) * dSqrt2;
        double d29 = (-((d27 * d13) / d26)) * dSqrt2;
        double d31 = ((f11 + f16) / 2.0d) + ((dCos * d28) - (dSin * d29));
        double d32 = ((f12 + f17) / 2.0d) + (dSin * d28) + (dCos * d29);
        double d33 = (d13 - d28) / d26;
        double d34 = (d14 - d29) / d27;
        double d35 = ((-d13) - d28) / d26;
        double d36 = ((-d14) - d29) / d27;
        double d37 = (d33 * d33) + (d34 * d34);
        double dAcos = (d34 < 0.0d ? -1.0d : 1.0d) * Math.acos(d33 / Math.sqrt(d37));
        double dM32256v = ((d33 * d36) - (d34 * d35) < 0.0d ? -1.0d : 1.0d) * m32256v(((d33 * d35) + (d34 * d36)) / Math.sqrt(d37 * ((d35 * d35) + (d36 * d36))));
        if (!z12 && dM32256v > 0.0d) {
            dM32256v -= 6.283185307179586d;
        } else if (z12 && dM32256v < 0.0d) {
            dM32256v += 6.283185307179586d;
        }
        float[] fArrM32255i = m32255i(dAcos % 6.283185307179586d, dM32256v % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f15);
        matrix.postTranslate((float) d31, (float) d32);
        matrix.mapPoints(fArrM32255i);
        fArrM32255i[fArrM32255i.length - 2] = f16;
        fArrM32255i[fArrM32255i.length - 1] = f17;
        for (int i11 = 0; i11 < fArrM32255i.length; i11 += 6) {
            interfaceC8519w.mo32065c(fArrM32255i[i11], fArrM32255i[i11 + 1], fArrM32255i[i11 + 2], fArrM32255i[i11 + 3], fArrM32255i[i11 + 4], fArrM32255i[i11 + 5]);
        }
    }

    /* renamed from: i */
    public static float[] m32255i(double d11, double d12) {
        int iCeil = (int) Math.ceil((Math.abs(d12) * 2.0d) / 3.141592653589793d);
        double d13 = d12 / iCeil;
        double d14 = d13 / 2.0d;
        double dSin = (Math.sin(d14) * 1.3333333333333333d) / (Math.cos(d14) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i11 = 0;
        int i12 = 0;
        while (i11 < iCeil) {
            double d15 = d11 + (i11 * d13);
            double dCos = Math.cos(d15);
            double dSin2 = Math.sin(d15);
            float[] fArr2 = fArr;
            fArr2[i12] = (float) (dCos - (dSin * dSin2));
            fArr2[i12 + 1] = (float) (dSin2 + (dCos * dSin));
            double d16 = d15 + d13;
            double dCos2 = Math.cos(d16);
            double dSin3 = Math.sin(d16);
            fArr2[i12 + 2] = (float) ((dSin * dSin3) + dCos2);
            fArr2[i12 + 3] = (float) (dSin3 - (dSin * dCos2));
            int i13 = i12 + 5;
            fArr2[i12 + 4] = (float) dCos2;
            i12 += 6;
            fArr2[i13] = (float) dSin3;
            i11++;
            fArr = fArr2;
            iCeil = iCeil;
        }
        return fArr;
    }

    /* renamed from: v */
    public static double m32256v(double d11) {
        if (d11 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d11 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d11);
    }

    /* renamed from: w */
    public static int m32257w(float f11) {
        int i11 = (int) (f11 * 256.0f);
        if (i11 < 0) {
            return 0;
        }
        return i11 > 255 ? KotlinVersion.MAX_COMPONENT_VALUE : i11;
    }

    /* renamed from: x */
    public static int m32258x(int i11, float f11) {
        int i12 = KotlinVersion.MAX_COMPONENT_VALUE;
        int iRound = Math.round(((i11 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE) * f11);
        if (iRound < 0) {
            i12 = 0;
        } else if (iRound <= 255) {
            i12 = iRound;
        }
        return (i11 & 16777215) | (i12 << 24);
    }

    /* renamed from: y */
    public static void m32259y(String str, Object... objArr) {
    }

    /* renamed from: A */
    public final boolean m32260A() {
        Boolean bool = this.f26442d.f26478a.f26201A;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* renamed from: A0 */
    public final void m32261A0(SVG.C8498l0 c8498l0) {
        if (c8498l0 instanceof SVG.InterfaceC8511s) {
            return;
        }
        m32296S0();
        m32340u(c8498l0);
        if (c8498l0 instanceof SVG.C8482d0) {
            m32344x0((SVG.C8482d0) c8498l0);
        } else if (c8498l0 instanceof SVG.C8477b1) {
            m32269E0((SVG.C8477b1) c8498l0);
        } else if (c8498l0 instanceof SVG.C8508q0) {
            m32263B0((SVG.C8508q0) c8498l0);
        } else if (c8498l0 instanceof SVG.C8497l) {
            m32333q0((SVG.C8497l) c8498l0);
        } else if (c8498l0 instanceof SVG.C8501n) {
            m32335r0((SVG.C8501n) c8498l0);
        } else if (c8498l0 instanceof SVG.C8515u) {
            m32339t0((SVG.C8515u) c8498l0);
        } else if (c8498l0 instanceof SVG.C8473a0) {
            m32343w0((SVG.C8473a0) c8498l0);
        } else if (c8498l0 instanceof SVG.C8481d) {
            m32329o0((SVG.C8481d) c8498l0);
        } else if (c8498l0 instanceof SVG.C8491i) {
            m32331p0((SVG.C8491i) c8498l0);
        } else if (c8498l0 instanceof SVG.C8505p) {
            m32337s0((SVG.C8505p) c8498l0);
        } else if (c8498l0 instanceof SVG.C8525z) {
            m32342v0((SVG.C8525z) c8498l0);
        } else if (c8498l0 instanceof SVG.C8523y) {
            m32341u0((SVG.C8523y) c8498l0);
        } else if (c8498l0 instanceof SVG.C8516u0) {
            m32267D0((SVG.C8516u0) c8498l0);
        }
        m32294R0();
    }

    /* renamed from: B */
    public final void m32262B(SVG.AbstractC8492i0 abstractC8492i0, Path path) {
        SVG.AbstractC8500m0 abstractC8500m0 = this.f26442d.f26478a.f26215b;
        if (abstractC8500m0 instanceof SVG.C8513t) {
            SVG.C8498l0 c8498l0M32024u = this.f26441c.m32024u(((SVG.C8513t) abstractC8500m0).f26351a);
            if (c8498l0M32024u instanceof SVG.C8521x) {
                m32281L(abstractC8492i0, path, (SVG.C8521x) c8498l0M32024u);
                return;
            }
        }
        this.f26439a.drawPath(path, this.f26442d.f26481d);
    }

    /* renamed from: B0 */
    public final void m32263B0(SVG.C8508q0 c8508q0) {
        m32259y("Switch render", new Object[0]);
        m32303W0(this.f26442d, c8508q0);
        if (m32260A()) {
            Matrix matrix = c8508q0.f26315o;
            if (matrix != null) {
                this.f26439a.concat(matrix);
            }
            m32330p(c8508q0);
            boolean zM32325m0 = m32325m0();
            m32280K0(c8508q0);
            if (zM32325m0) {
                m32319j0(c8508q0);
            }
            m32300U0(c8508q0);
        }
    }

    /* renamed from: C */
    public final void m32264C(Path path) {
        h hVar = this.f26442d;
        if (hVar.f26478a.f26212L != SVG.Style.VectorEffect.NonScalingStroke) {
            this.f26439a.drawPath(path, hVar.f26482e);
            return;
        }
        Matrix matrix = this.f26439a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.f26439a.setMatrix(new Matrix());
        Shader shader = this.f26442d.f26482e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.f26439a.drawPath(path2, this.f26442d.f26482e);
        this.f26439a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    /* renamed from: C0 */
    public final void m32265C0(SVG.C8510r0 c8510r0, SVG.C8475b c8475b) {
        m32259y("Symbol render", new Object[0]);
        if (c8475b.f26259c == 0.0f || c8475b.f26260d == 0.0f) {
            return;
        }
        PreserveAspectRatio preserveAspectRatio = c8510r0.f26324o;
        if (preserveAspectRatio == null) {
            preserveAspectRatio = PreserveAspectRatio.f26185e;
        }
        m32303W0(this.f26442d, c8510r0);
        h hVar = this.f26442d;
        hVar.f26483f = c8475b;
        if (!hVar.f26478a.f26235v.booleanValue()) {
            SVG.C8475b c8475b2 = this.f26442d.f26483f;
            m32288O0(c8475b2.f26257a, c8475b2.f26258b, c8475b2.f26259c, c8475b2.f26260d);
        }
        SVG.C8475b c8475b3 = c8510r0.f26336p;
        if (c8475b3 != null) {
            this.f26439a.concat(m32328o(this.f26442d.f26483f, c8475b3, preserveAspectRatio));
            this.f26442d.f26484g = c8510r0.f26336p;
        } else {
            Canvas canvas = this.f26439a;
            SVG.C8475b c8475b4 = this.f26442d.f26483f;
            canvas.translate(c8475b4.f26257a, c8475b4.f26258b);
        }
        boolean zM32325m0 = m32325m0();
        m32270F0(c8510r0, true);
        if (zM32325m0) {
            m32319j0(c8510r0);
        }
        m32300U0(c8510r0);
    }

    /* renamed from: D */
    public final float m32266D(float f11, float f12, float f13, float f14) {
        return (f11 * f13) + (f12 * f14);
    }

    /* renamed from: D0 */
    public final void m32267D0(SVG.C8516u0 c8516u0) {
        m32259y("Text render", new Object[0]);
        m32303W0(this.f26442d, c8516u0);
        if (m32260A()) {
            Matrix matrix = c8516u0.f26356s;
            if (matrix != null) {
                this.f26439a.concat(matrix);
            }
            List list = c8516u0.f26373o;
            float fM32058h = 0.0f;
            float fM32057f = (list == null || list.size() == 0) ? 0.0f : ((SVG.C8503o) c8516u0.f26373o.get(0)).m32057f(this);
            List list2 = c8516u0.f26374p;
            float fM32058h2 = (list2 == null || list2.size() == 0) ? 0.0f : ((SVG.C8503o) c8516u0.f26374p.get(0)).m32058h(this);
            List list3 = c8516u0.f26375q;
            float fM32057f2 = (list3 == null || list3.size() == 0) ? 0.0f : ((SVG.C8503o) c8516u0.f26375q.get(0)).m32057f(this);
            List list4 = c8516u0.f26376r;
            if (list4 != null && list4.size() != 0) {
                fM32058h = ((SVG.C8503o) c8516u0.f26376r.get(0)).m32058h(this);
            }
            SVG.Style.TextAnchor textAnchorM32287O = m32287O();
            if (textAnchorM32287O != SVG.Style.TextAnchor.Start) {
                float fM32326n = m32326n(c8516u0);
                if (textAnchorM32287O == SVG.Style.TextAnchor.Middle) {
                    fM32326n /= 2.0f;
                }
                fM32057f -= fM32326n;
            }
            if (c8516u0.f26299h == null) {
                i iVar = new i(fM32057f, fM32058h2);
                m32268E(c8516u0, iVar);
                RectF rectF = iVar.f26489d;
                c8516u0.f26299h = new SVG.C8475b(rectF.left, rectF.top, rectF.width(), iVar.f26489d.height());
            }
            m32300U0(c8516u0);
            m32334r(c8516u0);
            m32330p(c8516u0);
            boolean zM32325m0 = m32325m0();
            m32268E(c8516u0, new f(fM32057f + fM32057f2, fM32058h2 + fM32058h));
            if (zM32325m0) {
                m32319j0(c8516u0);
            }
        }
    }

    /* renamed from: E */
    public final void m32268E(SVG.AbstractC8520w0 abstractC8520w0, j jVar) {
        if (m32260A()) {
            Iterator it = abstractC8520w0.f26283i.iterator();
            boolean z11 = true;
            while (it.hasNext()) {
                SVG.C8498l0 c8498l0 = (SVG.C8498l0) it.next();
                if (c8498l0 instanceof SVG.C8474a1) {
                    jVar.mo32352b(m32298T0(((SVG.C8474a1) c8498l0).f26255c, z11, !it.hasNext()));
                } else {
                    m32323l0(c8498l0, jVar);
                }
                z11 = false;
            }
        }
    }

    /* renamed from: E0 */
    public final void m32269E0(SVG.C8477b1 c8477b1) {
        m32259y("Use render", new Object[0]);
        SVG.C8503o c8503o = c8477b1.f26264s;
        if (c8503o == null || !c8503o.m32060l()) {
            SVG.C8503o c8503o2 = c8477b1.f26265t;
            if (c8503o2 == null || !c8503o2.m32060l()) {
                m32303W0(this.f26442d, c8477b1);
                if (m32260A()) {
                    SVG.C8498l0 c8498l0M32024u = c8477b1.f26316a.m32024u(c8477b1.f26261p);
                    if (c8498l0M32024u == null) {
                        m32244F("Use reference '%s' not found", c8477b1.f26261p);
                        return;
                    }
                    Matrix matrix = c8477b1.f26315o;
                    if (matrix != null) {
                        this.f26439a.concat(matrix);
                    }
                    SVG.C8503o c8503o3 = c8477b1.f26262q;
                    float fM32057f = c8503o3 != null ? c8503o3.m32057f(this) : 0.0f;
                    SVG.C8503o c8503o4 = c8477b1.f26263r;
                    this.f26439a.translate(fM32057f, c8503o4 != null ? c8503o4.m32058h(this) : 0.0f);
                    m32330p(c8477b1);
                    boolean zM32325m0 = m32325m0();
                    m32317i0(c8477b1);
                    if (c8498l0M32024u instanceof SVG.C8482d0) {
                        SVG.C8475b c8475bM32314f0 = m32314f0(null, null, c8477b1.f26264s, c8477b1.f26265t);
                        m32296S0();
                        m32345y0((SVG.C8482d0) c8498l0M32024u, c8475bM32314f0);
                        m32294R0();
                    } else if (c8498l0M32024u instanceof SVG.C8510r0) {
                        SVG.C8503o c8503o5 = c8477b1.f26264s;
                        if (c8503o5 == null) {
                            c8503o5 = new SVG.C8503o(100.0f, SVG.Unit.percent);
                        }
                        SVG.C8503o c8503o6 = c8477b1.f26265t;
                        if (c8503o6 == null) {
                            c8503o6 = new SVG.C8503o(100.0f, SVG.Unit.percent);
                        }
                        SVG.C8475b c8475bM32314f02 = m32314f0(null, null, c8503o5, c8503o6);
                        m32296S0();
                        m32265C0((SVG.C8510r0) c8498l0M32024u, c8475bM32314f02);
                        m32294R0();
                    } else {
                        m32261A0(c8498l0M32024u);
                    }
                    m32316h0();
                    if (zM32325m0) {
                        m32319j0(c8477b1);
                    }
                    m32300U0(c8477b1);
                }
            }
        }
    }

    /* renamed from: F0 */
    public final void m32270F0(SVG.InterfaceC8490h0 interfaceC8490h0, boolean z11) {
        if (z11) {
            m32317i0(interfaceC8490h0);
        }
        Iterator it = interfaceC8490h0.mo32039a().iterator();
        while (it.hasNext()) {
            m32261A0((SVG.C8498l0) it.next());
        }
        if (z11) {
            m32316h0();
        }
    }

    /* renamed from: G */
    public final void m32271G(SVG.AbstractC8520w0 abstractC8520w0, StringBuilder sb2) {
        Iterator it = abstractC8520w0.f26283i.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            SVG.C8498l0 c8498l0 = (SVG.C8498l0) it.next();
            if (c8498l0 instanceof SVG.AbstractC8520w0) {
                m32271G((SVG.AbstractC8520w0) c8498l0, sb2);
            } else if (c8498l0 instanceof SVG.C8474a1) {
                sb2.append(m32298T0(((SVG.C8474a1) c8498l0).f26255c, z11, !it.hasNext()));
            }
            z11 = false;
        }
    }

    /* renamed from: G0 */
    public void m32272G0(SVG svg, C8541d c8541d) {
        SVG.C8475b c8475b;
        PreserveAspectRatio preserveAspectRatio;
        if (c8541d == null) {
            throw new NullPointerException("renderOptions shouldn't be null");
        }
        this.f26441c = svg;
        SVG.C8482d0 c8482d0M32019p = svg.m32019p();
        if (c8482d0M32019p == null) {
            m32246Z0("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        if (c8541d.m32240e()) {
            SVG.AbstractC8494j0 abstractC8494j0M32018j = this.f26441c.m32018j(c8541d.f26436e);
            if (abstractC8494j0M32018j == null || !(abstractC8494j0M32018j instanceof SVG.C8480c1)) {
                String.format("View element with id \"%s\" not found.", c8541d.f26436e);
                return;
            }
            SVG.C8480c1 c8480c1 = (SVG.C8480c1) abstractC8494j0M32018j;
            c8475b = c8480c1.f26336p;
            if (c8475b == null) {
                String.format("View element with id \"%s\" is missing a viewBox attribute.", c8541d.f26436e);
                return;
            }
            preserveAspectRatio = c8480c1.f26324o;
        } else {
            c8475b = c8541d.m32241f() ? c8541d.f26435d : c8482d0M32019p.f26336p;
            preserveAspectRatio = c8541d.m32238c() ? c8541d.f26433b : c8482d0M32019p.f26324o;
        }
        if (c8541d.m32237b()) {
            svg.m32009a(c8541d.f26432a);
        }
        if (c8541d.m32239d()) {
            CSSParser.C8468m c8468m = new CSSParser.C8468m();
            this.f26446h = c8468m;
            c8468m.f26175a = svg.m32018j(c8541d.f26434c);
        }
        m32286N0();
        m32340u(c8482d0M32019p);
        m32296S0();
        SVG.C8475b c8475b2 = new SVG.C8475b(c8541d.f26437f);
        SVG.C8503o c8503o = c8482d0M32019p.f26276s;
        if (c8503o != null) {
            c8475b2.f26259c = c8503o.m32056e(this, c8475b2.f26259c);
        }
        SVG.C8503o c8503o2 = c8482d0M32019p.f26277t;
        if (c8503o2 != null) {
            c8475b2.f26260d = c8503o2.m32056e(this, c8475b2.f26260d);
        }
        m32347z0(c8482d0M32019p, c8475b2, c8475b, preserveAspectRatio);
        m32294R0();
        if (c8541d.m32237b()) {
            svg.m32010b();
        }
    }

    /* renamed from: H */
    public final void m32273H(SVG.AbstractC8493j abstractC8493j, String str) {
        SVG.C8498l0 c8498l0M32024u = abstractC8493j.f26316a.m32024u(str);
        if (c8498l0M32024u == null) {
            m32246Z0("Gradient reference '%s' not found", str);
            return;
        }
        if (!(c8498l0M32024u instanceof SVG.AbstractC8493j)) {
            m32244F("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (c8498l0M32024u == abstractC8493j) {
            m32244F("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        SVG.AbstractC8493j abstractC8493j2 = (SVG.AbstractC8493j) c8498l0M32024u;
        if (abstractC8493j.f26301i == null) {
            abstractC8493j.f26301i = abstractC8493j2.f26301i;
        }
        if (abstractC8493j.f26302j == null) {
            abstractC8493j.f26302j = abstractC8493j2.f26302j;
        }
        if (abstractC8493j.f26303k == null) {
            abstractC8493j.f26303k = abstractC8493j2.f26303k;
        }
        if (abstractC8493j.f26300h.isEmpty()) {
            abstractC8493j.f26300h = abstractC8493j2.f26300h;
        }
        try {
            if (abstractC8493j instanceof SVG.C8496k0) {
                m32275I((SVG.C8496k0) abstractC8493j, (SVG.C8496k0) c8498l0M32024u);
            } else {
                m32277J((SVG.C8504o0) abstractC8493j, (SVG.C8504o0) c8498l0M32024u);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = abstractC8493j2.f26304l;
        if (str2 != null) {
            m32273H(abstractC8493j, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0106, code lost:
    
        if (r7 != 8) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011d  */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m32274H0(com.caverock.androidsvg.SVG.C8507q r12, com.caverock.androidsvg.C8542e.c r13) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.C8542e.m32274H0(com.caverock.androidsvg.SVG$q, com.caverock.androidsvg.e$c):void");
    }

    /* renamed from: I */
    public final void m32275I(SVG.C8496k0 c8496k0, SVG.C8496k0 c8496k02) {
        if (c8496k0.f26311m == null) {
            c8496k0.f26311m = c8496k02.f26311m;
        }
        if (c8496k0.f26312n == null) {
            c8496k0.f26312n = c8496k02.f26312n;
        }
        if (c8496k0.f26313o == null) {
            c8496k0.f26313o = c8496k02.f26313o;
        }
        if (c8496k0.f26314p == null) {
            c8496k0.f26314p = c8496k02.f26314p;
        }
    }

    /* renamed from: I0 */
    public final void m32276I0(SVG.AbstractC8495k abstractC8495k) {
        SVG.C8507q c8507q;
        SVG.C8507q c8507q2;
        SVG.C8507q c8507q3;
        int size;
        SVG.Style style = this.f26442d.f26478a;
        String str = style.f26237x;
        if (str == null && style.f26238y == null && style.f26239z == null) {
            return;
        }
        if (str == null) {
            c8507q = null;
        } else {
            SVG.C8498l0 c8498l0M32024u = abstractC8495k.f26316a.m32024u(str);
            if (c8498l0M32024u != null) {
                c8507q = (SVG.C8507q) c8498l0M32024u;
            } else {
                m32244F("Marker reference '%s' not found", this.f26442d.f26478a.f26237x);
                c8507q = null;
            }
        }
        String str2 = this.f26442d.f26478a.f26238y;
        if (str2 == null) {
            c8507q2 = null;
        } else {
            SVG.C8498l0 c8498l0M32024u2 = abstractC8495k.f26316a.m32024u(str2);
            if (c8498l0M32024u2 != null) {
                c8507q2 = (SVG.C8507q) c8498l0M32024u2;
            } else {
                m32244F("Marker reference '%s' not found", this.f26442d.f26478a.f26238y);
                c8507q2 = null;
            }
        }
        String str3 = this.f26442d.f26478a.f26239z;
        if (str3 == null) {
            c8507q3 = null;
        } else {
            SVG.C8498l0 c8498l0M32024u3 = abstractC8495k.f26316a.m32024u(str3);
            if (c8498l0M32024u3 != null) {
                c8507q3 = (SVG.C8507q) c8498l0M32024u3;
            } else {
                m32244F("Marker reference '%s' not found", this.f26442d.f26478a.f26239z);
                c8507q3 = null;
            }
        }
        List listM32348f = abstractC8495k instanceof SVG.C8515u ? new b(((SVG.C8515u) abstractC8495k).f26354o).m32348f() : abstractC8495k instanceof SVG.C8505p ? m32320k((SVG.C8505p) abstractC8495k) : m32322l((SVG.C8523y) abstractC8495k);
        if (listM32348f == null || (size = listM32348f.size()) == 0) {
            return;
        }
        SVG.Style style2 = this.f26442d.f26478a;
        style2.f26239z = null;
        style2.f26238y = null;
        style2.f26237x = null;
        if (c8507q != null) {
            m32274H0(c8507q, (c) listM32348f.get(0));
        }
        if (c8507q2 != null && listM32348f.size() > 2) {
            c cVarM32327n0 = (c) listM32348f.get(0);
            c cVar = (c) listM32348f.get(1);
            int i11 = 1;
            while (i11 < size - 1) {
                i11++;
                c cVar2 = (c) listM32348f.get(i11);
                cVarM32327n0 = cVar.f26463e ? m32327n0(cVarM32327n0, cVar, cVar2) : cVar;
                m32274H0(c8507q2, cVarM32327n0);
                cVar = cVar2;
            }
        }
        if (c8507q3 != null) {
            m32274H0(c8507q3, (c) listM32348f.get(size - 1));
        }
    }

    /* renamed from: J */
    public final void m32277J(SVG.C8504o0 c8504o0, SVG.C8504o0 c8504o02) {
        if (c8504o0.f26327m == null) {
            c8504o0.f26327m = c8504o02.f26327m;
        }
        if (c8504o0.f26328n == null) {
            c8504o0.f26328n = c8504o02.f26328n;
        }
        if (c8504o0.f26329o == null) {
            c8504o0.f26329o = c8504o02.f26329o;
        }
        if (c8504o0.f26330p == null) {
            c8504o0.f26330p = c8504o02.f26330p;
        }
        if (c8504o0.f26331q == null) {
            c8504o0.f26331q = c8504o02.f26331q;
        }
    }

    /* renamed from: J0 */
    public final void m32278J0(SVG.C8509r c8509r, SVG.AbstractC8492i0 abstractC8492i0, SVG.C8475b c8475b) {
        float fM32057f;
        float fM32058h;
        m32259y("Mask render", new Object[0]);
        Boolean bool = c8509r.f26343o;
        if (bool == null || !bool.booleanValue()) {
            SVG.C8503o c8503o = c8509r.f26347s;
            float fM32056e = c8503o != null ? c8503o.m32056e(this, 1.0f) : 1.2f;
            SVG.C8503o c8503o2 = c8509r.f26348t;
            float fM32056e2 = c8503o2 != null ? c8503o2.m32056e(this, 1.0f) : 1.2f;
            fM32057f = fM32056e * c8475b.f26259c;
            fM32058h = fM32056e2 * c8475b.f26260d;
        } else {
            SVG.C8503o c8503o3 = c8509r.f26347s;
            fM32057f = c8503o3 != null ? c8503o3.m32057f(this) : c8475b.f26259c;
            SVG.C8503o c8503o4 = c8509r.f26348t;
            fM32058h = c8503o4 != null ? c8503o4.m32058h(this) : c8475b.f26260d;
        }
        if (fM32057f == 0.0f || fM32058h == 0.0f) {
            return;
        }
        m32296S0();
        h hVarM32283M = m32283M(c8509r);
        this.f26442d = hVarM32283M;
        hVarM32283M.f26478a.f26226m = Float.valueOf(1.0f);
        boolean zM32325m0 = m32325m0();
        this.f26439a.save();
        Boolean bool2 = c8509r.f26344p;
        if (bool2 != null && !bool2.booleanValue()) {
            this.f26439a.translate(c8475b.f26257a, c8475b.f26258b);
            this.f26439a.scale(c8475b.f26259c, c8475b.f26260d);
        }
        m32270F0(c8509r, false);
        this.f26439a.restore();
        if (zM32325m0) {
            m32321k0(abstractC8492i0, c8475b);
        }
        m32294R0();
    }

    /* renamed from: K */
    public final void m32279K(SVG.C8521x c8521x, String str) {
        SVG.C8498l0 c8498l0M32024u = c8521x.f26316a.m32024u(str);
        if (c8498l0M32024u == null) {
            m32246Z0("Pattern reference '%s' not found", str);
            return;
        }
        if (!(c8498l0M32024u instanceof SVG.C8521x)) {
            m32244F("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (c8498l0M32024u == c8521x) {
            m32244F("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        SVG.C8521x c8521x2 = (SVG.C8521x) c8498l0M32024u;
        if (c8521x.f26361q == null) {
            c8521x.f26361q = c8521x2.f26361q;
        }
        if (c8521x.f26362r == null) {
            c8521x.f26362r = c8521x2.f26362r;
        }
        if (c8521x.f26363s == null) {
            c8521x.f26363s = c8521x2.f26363s;
        }
        if (c8521x.f26364t == null) {
            c8521x.f26364t = c8521x2.f26364t;
        }
        if (c8521x.f26365u == null) {
            c8521x.f26365u = c8521x2.f26365u;
        }
        if (c8521x.f26366v == null) {
            c8521x.f26366v = c8521x2.f26366v;
        }
        if (c8521x.f26367w == null) {
            c8521x.f26367w = c8521x2.f26367w;
        }
        if (c8521x.f26283i.isEmpty()) {
            c8521x.f26283i = c8521x2.f26283i;
        }
        if (c8521x.f26336p == null) {
            c8521x.f26336p = c8521x2.f26336p;
        }
        if (c8521x.f26324o == null) {
            c8521x.f26324o = c8521x2.f26324o;
        }
        String str2 = c8521x2.f26368x;
        if (str2 != null) {
            m32279K(c8521x, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K0 */
    public final void m32280K0(SVG.C8508q0 c8508q0) {
        Set setMo32041b;
        String language = Locale.getDefault().getLanguage();
        SVG.m32003k();
        for (SVG.C8498l0 c8498l0 : c8508q0.mo32039a()) {
            if (c8498l0 instanceof SVG.InterfaceC8484e0) {
                SVG.InterfaceC8484e0 interfaceC8484e0 = (SVG.InterfaceC8484e0) c8498l0;
                if (interfaceC8484e0.mo32042c() == null && ((setMo32041b = interfaceC8484e0.mo32041b()) == null || (!setMo32041b.isEmpty() && setMo32041b.contains(language)))) {
                    Set setMo32045g = interfaceC8484e0.mo32045g();
                    if (setMo32045g != null) {
                        if (f26438i == null) {
                            m32245V();
                        }
                        if (setMo32045g.isEmpty() || !f26438i.containsAll(setMo32045g)) {
                        }
                    }
                    Set setMo32049m = interfaceC8484e0.mo32049m();
                    if (setMo32049m != null) {
                        setMo32049m.isEmpty();
                    } else {
                        Set setMo32050n = interfaceC8484e0.mo32050n();
                        if (setMo32050n == null) {
                            m32261A0(c8498l0);
                            return;
                        }
                        setMo32050n.isEmpty();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x015e  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m32281L(com.caverock.androidsvg.SVG.AbstractC8492i0 r21, android.graphics.Path r22, com.caverock.androidsvg.SVG.C8521x r23) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.C8542e.m32281L(com.caverock.androidsvg.SVG$i0, android.graphics.Path, com.caverock.androidsvg.SVG$x):void");
    }

    /* renamed from: L0 */
    public final void m32282L0(SVG.C8522x0 c8522x0) {
        m32259y("TextPath render", new Object[0]);
        m32303W0(this.f26442d, c8522x0);
        if (m32260A() && m32307Y0()) {
            SVG.C8498l0 c8498l0M32024u = c8522x0.f26316a.m32024u(c8522x0.f26369o);
            if (c8498l0M32024u == null) {
                m32244F("TextPath reference '%s' not found", c8522x0.f26369o);
                return;
            }
            SVG.C8515u c8515u = (SVG.C8515u) c8498l0M32024u;
            Path pathM32351f = new d(c8515u.f26354o).m32351f();
            Matrix matrix = c8515u.f26310n;
            if (matrix != null) {
                pathM32351f.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(pathM32351f, false);
            SVG.C8503o c8503o = c8522x0.f26370p;
            float fM32056e = c8503o != null ? c8503o.m32056e(this, pathMeasure.getLength()) : 0.0f;
            SVG.Style.TextAnchor textAnchorM32287O = m32287O();
            if (textAnchorM32287O != SVG.Style.TextAnchor.Start) {
                float fM32326n = m32326n(c8522x0);
                if (textAnchorM32287O == SVG.Style.TextAnchor.Middle) {
                    fM32326n /= 2.0f;
                }
                fM32056e -= fM32326n;
            }
            m32334r((SVG.AbstractC8492i0) c8522x0.mo32033e());
            boolean zM32325m0 = m32325m0();
            m32268E(c8522x0, new e(pathM32351f, fM32056e, 0.0f));
            if (zM32325m0) {
                m32319j0(c8522x0);
            }
        }
    }

    /* renamed from: M */
    public final h m32283M(SVG.C8498l0 c8498l0) {
        h hVar = new h();
        m32301V0(hVar, SVG.Style.m32030a());
        return m32285N(c8498l0, hVar);
    }

    /* renamed from: M0 */
    public final boolean m32284M0() {
        return this.f26442d.f26478a.f26226m.floatValue() < 1.0f || this.f26442d.f26478a.f26207G != null;
    }

    /* renamed from: N */
    public final h m32285N(SVG.C8498l0 c8498l0, h hVar) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (c8498l0 instanceof SVG.AbstractC8494j0) {
                arrayList.add(0, (SVG.AbstractC8494j0) c8498l0);
            }
            Object obj = c8498l0.f26317b;
            if (obj == null) {
                break;
            }
            c8498l0 = (SVG.C8498l0) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m32303W0(hVar, (SVG.AbstractC8494j0) it.next());
        }
        h hVar2 = this.f26442d;
        hVar.f26484g = hVar2.f26484g;
        hVar.f26483f = hVar2.f26483f;
        return hVar;
    }

    /* renamed from: N0 */
    public final void m32286N0() {
        this.f26442d = new h();
        this.f26443e = new Stack();
        m32301V0(this.f26442d, SVG.Style.m32030a());
        h hVar = this.f26442d;
        hVar.f26483f = null;
        hVar.f26485h = false;
        this.f26443e.push(new h(hVar));
        this.f26445g = new Stack();
        this.f26444f = new Stack();
    }

    /* renamed from: O */
    public final SVG.Style.TextAnchor m32287O() {
        SVG.Style.TextAnchor textAnchor;
        SVG.Style style = this.f26442d.f26478a;
        if (style.f26233t == SVG.Style.TextDirection.LTR || (textAnchor = style.f26234u) == SVG.Style.TextAnchor.Middle) {
            return style.f26234u;
        }
        SVG.Style.TextAnchor textAnchor2 = SVG.Style.TextAnchor.Start;
        return textAnchor == textAnchor2 ? SVG.Style.TextAnchor.End : textAnchor2;
    }

    /* renamed from: O0 */
    public final void m32288O0(float f11, float f12, float f13, float f14) {
        float fM32057f = f13 + f11;
        float fM32058h = f14 + f12;
        SVG.C8478c c8478c = this.f26442d.f26478a.f26236w;
        if (c8478c != null) {
            f11 += c8478c.f26269d.m32057f(this);
            f12 += this.f26442d.f26478a.f26236w.f26266a.m32058h(this);
            fM32057f -= this.f26442d.f26478a.f26236w.f26267b.m32057f(this);
            fM32058h -= this.f26442d.f26478a.f26236w.f26268c.m32058h(this);
        }
        this.f26439a.clipRect(f11, f12, fM32057f, fM32058h);
    }

    /* renamed from: P */
    public final Path.FillType m32289P() {
        SVG.Style.FillRule fillRule = this.f26442d.f26478a.f26206F;
        return (fillRule == null || fillRule != SVG.Style.FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* renamed from: P0 */
    public final void m32290P0(h hVar, boolean z11, SVG.AbstractC8500m0 abstractC8500m0) {
        int i11;
        SVG.Style style = hVar.f26478a;
        float fFloatValue = (z11 ? style.f26217d : style.f26219f).floatValue();
        if (abstractC8500m0 instanceof SVG.C8485f) {
            i11 = ((SVG.C8485f) abstractC8500m0).f26282a;
        } else if (!(abstractC8500m0 instanceof SVG.C8487g)) {
            return;
        } else {
            i11 = hVar.f26478a.f26227n.f26282a;
        }
        int iM32258x = m32258x(i11, fFloatValue);
        if (z11) {
            hVar.f26481d.setColor(iM32258x);
        } else {
            hVar.f26482e.setColor(iM32258x);
        }
    }

    /* renamed from: Q */
    public float m32291Q() {
        return this.f26442d.f26481d.getTextSize();
    }

    /* renamed from: Q0 */
    public final void m32292Q0(boolean z11, SVG.C8476b0 c8476b0) {
        if (z11) {
            if (m32302W(c8476b0.f26307e, 2147483648L)) {
                h hVar = this.f26442d;
                SVG.Style style = hVar.f26478a;
                SVG.AbstractC8500m0 abstractC8500m0 = c8476b0.f26307e.f26208H;
                style.f26215b = abstractC8500m0;
                hVar.f26479b = abstractC8500m0 != null;
            }
            if (m32302W(c8476b0.f26307e, 4294967296L)) {
                this.f26442d.f26478a.f26217d = c8476b0.f26307e.f26209I;
            }
            if (m32302W(c8476b0.f26307e, 6442450944L)) {
                h hVar2 = this.f26442d;
                m32290P0(hVar2, z11, hVar2.f26478a.f26215b);
                return;
            }
            return;
        }
        if (m32302W(c8476b0.f26307e, 2147483648L)) {
            h hVar3 = this.f26442d;
            SVG.Style style2 = hVar3.f26478a;
            SVG.AbstractC8500m0 abstractC8500m02 = c8476b0.f26307e.f26208H;
            style2.f26218e = abstractC8500m02;
            hVar3.f26480c = abstractC8500m02 != null;
        }
        if (m32302W(c8476b0.f26307e, 4294967296L)) {
            this.f26442d.f26478a.f26219f = c8476b0.f26307e.f26209I;
        }
        if (m32302W(c8476b0.f26307e, 6442450944L)) {
            h hVar4 = this.f26442d;
            m32290P0(hVar4, z11, hVar4.f26478a.f26218e);
        }
    }

    /* renamed from: R */
    public float m32293R() {
        return this.f26442d.f26481d.getTextSize() / 2.0f;
    }

    /* renamed from: R0 */
    public final void m32294R0() {
        this.f26439a.restore();
        this.f26442d = (h) this.f26443e.pop();
    }

    /* renamed from: S */
    public SVG.C8475b m32295S() {
        h hVar = this.f26442d;
        SVG.C8475b c8475b = hVar.f26484g;
        return c8475b != null ? c8475b : hVar.f26483f;
    }

    /* renamed from: S0 */
    public final void m32296S0() {
        this.f26439a.save();
        this.f26443e.push(this.f26442d);
        this.f26442d = new h(this.f26442d);
    }

    /* renamed from: T */
    public float m32297T() {
        return this.f26440b;
    }

    /* renamed from: T0 */
    public final String m32298T0(String str, boolean z11, boolean z12) {
        if (this.f26442d.f26485h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z11) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z12) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    /* renamed from: U */
    public final Path.FillType m32299U() {
        SVG.Style.FillRule fillRule = this.f26442d.f26478a.f26216c;
        return (fillRule == null || fillRule != SVG.Style.FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* renamed from: U0 */
    public final void m32300U0(SVG.AbstractC8492i0 abstractC8492i0) {
        if (abstractC8492i0.f26317b == null || abstractC8492i0.f26299h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) this.f26445g.peek()).invert(matrix)) {
            SVG.C8475b c8475b = abstractC8492i0.f26299h;
            float f11 = c8475b.f26257a;
            float f12 = c8475b.f26258b;
            float fM32035b = c8475b.m32035b();
            SVG.C8475b c8475b2 = abstractC8492i0.f26299h;
            float f13 = c8475b2.f26258b;
            float fM32035b2 = c8475b2.m32035b();
            float fM32036c = abstractC8492i0.f26299h.m32036c();
            SVG.C8475b c8475b3 = abstractC8492i0.f26299h;
            float[] fArr = {f11, f12, fM32035b, f13, fM32035b2, fM32036c, c8475b3.f26257a, c8475b3.m32036c()};
            matrix.preConcat(this.f26439a.getMatrix());
            matrix.mapPoints(fArr);
            float f14 = fArr[0];
            float f15 = fArr[1];
            RectF rectF = new RectF(f14, f15, f14, f15);
            for (int i11 = 2; i11 <= 6; i11 += 2) {
                float f16 = fArr[i11];
                if (f16 < rectF.left) {
                    rectF.left = f16;
                }
                if (f16 > rectF.right) {
                    rectF.right = f16;
                }
                float f17 = fArr[i11 + 1];
                if (f17 < rectF.top) {
                    rectF.top = f17;
                }
                if (f17 > rectF.bottom) {
                    rectF.bottom = f17;
                }
            }
            SVG.AbstractC8492i0 abstractC8492i02 = (SVG.AbstractC8492i0) this.f26444f.peek();
            SVG.C8475b c8475b4 = abstractC8492i02.f26299h;
            if (c8475b4 == null) {
                abstractC8492i02.f26299h = SVG.C8475b.m32034a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                c8475b4.m32038e(SVG.C8475b.m32034a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    /* renamed from: V0 */
    public final void m32301V0(h hVar, SVG.Style style) {
        if (m32302W(style, 4096L)) {
            hVar.f26478a.f26227n = style.f26227n;
        }
        if (m32302W(style, 2048L)) {
            hVar.f26478a.f26226m = style.f26226m;
        }
        if (m32302W(style, 1L)) {
            hVar.f26478a.f26215b = style.f26215b;
            SVG.AbstractC8500m0 abstractC8500m0 = style.f26215b;
            hVar.f26479b = (abstractC8500m0 == null || abstractC8500m0 == SVG.C8485f.f26281c) ? false : true;
        }
        if (m32302W(style, 4L)) {
            hVar.f26478a.f26217d = style.f26217d;
        }
        if (m32302W(style, 6149L)) {
            m32290P0(hVar, true, hVar.f26478a.f26215b);
        }
        if (m32302W(style, 2L)) {
            hVar.f26478a.f26216c = style.f26216c;
        }
        if (m32302W(style, 8L)) {
            hVar.f26478a.f26218e = style.f26218e;
            SVG.AbstractC8500m0 abstractC8500m02 = style.f26218e;
            hVar.f26480c = (abstractC8500m02 == null || abstractC8500m02 == SVG.C8485f.f26281c) ? false : true;
        }
        if (m32302W(style, 16L)) {
            hVar.f26478a.f26219f = style.f26219f;
        }
        if (m32302W(style, 6168L)) {
            m32290P0(hVar, false, hVar.f26478a.f26218e);
        }
        if (m32302W(style, 34359738368L)) {
            hVar.f26478a.f26212L = style.f26212L;
        }
        if (m32302W(style, 32L)) {
            SVG.Style style2 = hVar.f26478a;
            SVG.C8503o c8503o = style.f26220g;
            style2.f26220g = c8503o;
            hVar.f26482e.setStrokeWidth(c8503o.m32055d(this));
        }
        if (m32302W(style, 64L)) {
            hVar.f26478a.f26221h = style.f26221h;
            int i11 = a.f26448b[style.f26221h.ordinal()];
            if (i11 == 1) {
                hVar.f26482e.setStrokeCap(Paint.Cap.BUTT);
            } else if (i11 == 2) {
                hVar.f26482e.setStrokeCap(Paint.Cap.ROUND);
            } else if (i11 == 3) {
                hVar.f26482e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (m32302W(style, 128L)) {
            hVar.f26478a.f26222i = style.f26222i;
            int i12 = a.f26449c[style.f26222i.ordinal()];
            if (i12 == 1) {
                hVar.f26482e.setStrokeJoin(Paint.Join.MITER);
            } else if (i12 == 2) {
                hVar.f26482e.setStrokeJoin(Paint.Join.ROUND);
            } else if (i12 == 3) {
                hVar.f26482e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (m32302W(style, 256L)) {
            hVar.f26478a.f26223j = style.f26223j;
            hVar.f26482e.setStrokeMiter(style.f26223j.floatValue());
        }
        if (m32302W(style, 512L)) {
            hVar.f26478a.f26224k = style.f26224k;
        }
        if (m32302W(style, 1024L)) {
            hVar.f26478a.f26225l = style.f26225l;
        }
        Typeface typefaceM32338t = null;
        if (m32302W(style, 1536L)) {
            SVG.C8503o[] c8503oArr = hVar.f26478a.f26224k;
            if (c8503oArr == null) {
                hVar.f26482e.setPathEffect(null);
            } else {
                int length = c8503oArr.length;
                int i13 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i13];
                float f11 = 0.0f;
                for (int i14 = 0; i14 < i13; i14++) {
                    float fM32055d = hVar.f26478a.f26224k[i14 % length].m32055d(this);
                    fArr[i14] = fM32055d;
                    f11 += fM32055d;
                }
                if (f11 == 0.0f) {
                    hVar.f26482e.setPathEffect(null);
                } else {
                    float fM32055d2 = hVar.f26478a.f26225l.m32055d(this);
                    if (fM32055d2 < 0.0f) {
                        fM32055d2 = (fM32055d2 % f11) + f11;
                    }
                    hVar.f26482e.setPathEffect(new DashPathEffect(fArr, fM32055d2));
                }
            }
        }
        if (m32302W(style, 16384L)) {
            float fM32291Q = m32291Q();
            hVar.f26478a.f26229p = style.f26229p;
            hVar.f26481d.setTextSize(style.f26229p.m32056e(this, fM32291Q));
            hVar.f26482e.setTextSize(style.f26229p.m32056e(this, fM32291Q));
        }
        if (m32302W(style, 8192L)) {
            hVar.f26478a.f26228o = style.f26228o;
        }
        if (m32302W(style, 32768L)) {
            if (style.f26230q.intValue() == -1 && hVar.f26478a.f26230q.intValue() > 100) {
                SVG.Style style3 = hVar.f26478a;
                style3.f26230q = Integer.valueOf(style3.f26230q.intValue() - 100);
            } else if (style.f26230q.intValue() != 1 || hVar.f26478a.f26230q.intValue() >= 900) {
                hVar.f26478a.f26230q = style.f26230q;
            } else {
                SVG.Style style4 = hVar.f26478a;
                style4.f26230q = Integer.valueOf(style4.f26230q.intValue() + 100);
            }
        }
        if (m32302W(style, 65536L)) {
            hVar.f26478a.f26231r = style.f26231r;
        }
        if (m32302W(style, 106496L)) {
            if (hVar.f26478a.f26228o != null && this.f26441c != null) {
                SVG.m32003k();
                for (String str : hVar.f26478a.f26228o) {
                    SVG.Style style5 = hVar.f26478a;
                    typefaceM32338t = m32338t(str, style5.f26230q, style5.f26231r);
                    if (typefaceM32338t != null) {
                        break;
                    }
                }
            }
            if (typefaceM32338t == null) {
                SVG.Style style6 = hVar.f26478a;
                typefaceM32338t = m32338t("serif", style6.f26230q, style6.f26231r);
            }
            hVar.f26481d.setTypeface(typefaceM32338t);
            hVar.f26482e.setTypeface(typefaceM32338t);
        }
        if (m32302W(style, 131072L)) {
            hVar.f26478a.f26232s = style.f26232s;
            Paint paint = hVar.f26481d;
            SVG.Style.TextDecoration textDecoration = style.f26232s;
            SVG.Style.TextDecoration textDecoration2 = SVG.Style.TextDecoration.LineThrough;
            paint.setStrikeThruText(textDecoration == textDecoration2);
            Paint paint2 = hVar.f26481d;
            SVG.Style.TextDecoration textDecoration3 = style.f26232s;
            SVG.Style.TextDecoration textDecoration4 = SVG.Style.TextDecoration.Underline;
            paint2.setUnderlineText(textDecoration3 == textDecoration4);
            hVar.f26482e.setStrikeThruText(style.f26232s == textDecoration2);
            hVar.f26482e.setUnderlineText(style.f26232s == textDecoration4);
        }
        if (m32302W(style, 68719476736L)) {
            hVar.f26478a.f26233t = style.f26233t;
        }
        if (m32302W(style, 262144L)) {
            hVar.f26478a.f26234u = style.f26234u;
        }
        if (m32302W(style, 524288L)) {
            hVar.f26478a.f26235v = style.f26235v;
        }
        if (m32302W(style, 2097152L)) {
            hVar.f26478a.f26237x = style.f26237x;
        }
        if (m32302W(style, 4194304L)) {
            hVar.f26478a.f26238y = style.f26238y;
        }
        if (m32302W(style, 8388608L)) {
            hVar.f26478a.f26239z = style.f26239z;
        }
        if (m32302W(style, 16777216L)) {
            hVar.f26478a.f26201A = style.f26201A;
        }
        if (m32302W(style, 33554432L)) {
            hVar.f26478a.f26202B = style.f26202B;
        }
        if (m32302W(style, 1048576L)) {
            hVar.f26478a.f26236w = style.f26236w;
        }
        if (m32302W(style, 268435456L)) {
            hVar.f26478a.f26205E = style.f26205E;
        }
        if (m32302W(style, 536870912L)) {
            hVar.f26478a.f26206F = style.f26206F;
        }
        if (m32302W(style, 1073741824L)) {
            hVar.f26478a.f26207G = style.f26207G;
        }
        if (m32302W(style, 67108864L)) {
            hVar.f26478a.f26203C = style.f26203C;
        }
        if (m32302W(style, 134217728L)) {
            hVar.f26478a.f26204D = style.f26204D;
        }
        if (m32302W(style, 8589934592L)) {
            hVar.f26478a.f26210J = style.f26210J;
        }
        if (m32302W(style, 17179869184L)) {
            hVar.f26478a.f26211K = style.f26211K;
        }
        if (m32302W(style, 137438953472L)) {
            hVar.f26478a.f26213M = style.f26213M;
        }
    }

    /* renamed from: W */
    public final boolean m32302W(SVG.Style style, long j11) {
        return (j11 & style.f26214a) != 0;
    }

    /* renamed from: W0 */
    public final void m32303W0(h hVar, SVG.AbstractC8494j0 abstractC8494j0) {
        hVar.f26478a.m32031c(abstractC8494j0.f26317b == null);
        SVG.Style style = abstractC8494j0.f26307e;
        if (style != null) {
            m32301V0(hVar, style);
        }
        if (this.f26441c.m32020q()) {
            for (CSSParser.C8467l c8467l : this.f26441c.m32012d()) {
                if (CSSParser.m31959l(this.f26446h, c8467l.f26172a, abstractC8494j0)) {
                    m32301V0(hVar, c8467l.f26173b);
                }
            }
        }
        SVG.Style style2 = abstractC8494j0.f26308f;
        if (style2 != null) {
            m32301V0(hVar, style2);
        }
    }

    /* renamed from: X */
    public final void m32304X(boolean z11, SVG.C8475b c8475b, SVG.C8496k0 c8496k0) {
        float fM32056e;
        float f11;
        float fM32056e2;
        float f12;
        String str = c8496k0.f26304l;
        if (str != null) {
            m32273H(c8496k0, str);
        }
        Boolean bool = c8496k0.f26301i;
        int i11 = 0;
        boolean z12 = bool != null && bool.booleanValue();
        h hVar = this.f26442d;
        Paint paint = z11 ? hVar.f26481d : hVar.f26482e;
        if (z12) {
            SVG.C8475b c8475bM32295S = m32295S();
            SVG.C8503o c8503o = c8496k0.f26311m;
            float fM32057f = c8503o != null ? c8503o.m32057f(this) : 0.0f;
            SVG.C8503o c8503o2 = c8496k0.f26312n;
            fM32056e = c8503o2 != null ? c8503o2.m32058h(this) : 0.0f;
            SVG.C8503o c8503o3 = c8496k0.f26313o;
            float fM32057f2 = c8503o3 != null ? c8503o3.m32057f(this) : c8475bM32295S.f26259c;
            SVG.C8503o c8503o4 = c8496k0.f26314p;
            f12 = fM32057f2;
            f11 = fM32057f;
            fM32056e2 = c8503o4 != null ? c8503o4.m32058h(this) : 0.0f;
        } else {
            SVG.C8503o c8503o5 = c8496k0.f26311m;
            float fM32056e3 = c8503o5 != null ? c8503o5.m32056e(this, 1.0f) : 0.0f;
            SVG.C8503o c8503o6 = c8496k0.f26312n;
            fM32056e = c8503o6 != null ? c8503o6.m32056e(this, 1.0f) : 0.0f;
            SVG.C8503o c8503o7 = c8496k0.f26313o;
            float fM32056e4 = c8503o7 != null ? c8503o7.m32056e(this, 1.0f) : 1.0f;
            SVG.C8503o c8503o8 = c8496k0.f26314p;
            f11 = fM32056e3;
            fM32056e2 = c8503o8 != null ? c8503o8.m32056e(this, 1.0f) : 0.0f;
            f12 = fM32056e4;
        }
        float f13 = fM32056e;
        m32296S0();
        this.f26442d = m32283M(c8496k0);
        Matrix matrix = new Matrix();
        if (!z12) {
            matrix.preTranslate(c8475b.f26257a, c8475b.f26258b);
            matrix.preScale(c8475b.f26259c, c8475b.f26260d);
        }
        Matrix matrix2 = c8496k0.f26302j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = c8496k0.f26300h.size();
        if (size == 0) {
            m32294R0();
            if (z11) {
                this.f26442d.f26479b = false;
                return;
            } else {
                this.f26442d.f26480c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it = c8496k0.f26300h.iterator();
        float f14 = -1.0f;
        while (it.hasNext()) {
            SVG.C8479c0 c8479c0 = (SVG.C8479c0) ((SVG.C8498l0) it.next());
            Float f15 = c8479c0.f26270h;
            float fFloatValue = f15 != null ? f15.floatValue() : 0.0f;
            if (i11 == 0 || fFloatValue >= f14) {
                fArr[i11] = fFloatValue;
                f14 = fFloatValue;
            } else {
                fArr[i11] = f14;
            }
            m32296S0();
            m32303W0(this.f26442d, c8479c0);
            SVG.Style style = this.f26442d.f26478a;
            SVG.C8485f c8485f = (SVG.C8485f) style.f26203C;
            if (c8485f == null) {
                c8485f = SVG.C8485f.f26280b;
            }
            iArr[i11] = m32258x(c8485f.f26282a, style.f26204D.floatValue());
            i11++;
            m32294R0();
        }
        if ((f11 == f12 && f13 == fM32056e2) || size == 1) {
            m32294R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        SVG.GradientSpread gradientSpread = c8496k0.f26303k;
        if (gradientSpread != null) {
            if (gradientSpread == SVG.GradientSpread.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (gradientSpread == SVG.GradientSpread.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        m32294R0();
        LinearGradient linearGradient = new LinearGradient(f11, f13, f12, fM32056e2, iArr, fArr, tileMode2);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        paint.setAlpha(m32257w(this.f26442d.f26478a.f26217d.floatValue()));
    }

    /* renamed from: X0 */
    public final void m32305X0() {
        int iM32258x;
        SVG.Style style = this.f26442d.f26478a;
        SVG.AbstractC8500m0 abstractC8500m0 = style.f26210J;
        if (abstractC8500m0 instanceof SVG.C8485f) {
            iM32258x = ((SVG.C8485f) abstractC8500m0).f26282a;
        } else if (!(abstractC8500m0 instanceof SVG.C8487g)) {
            return;
        } else {
            iM32258x = style.f26227n.f26282a;
        }
        Float f11 = style.f26211K;
        if (f11 != null) {
            iM32258x = m32258x(iM32258x, f11.floatValue());
        }
        this.f26439a.drawColor(iM32258x);
    }

    /* renamed from: Y */
    public final Path m32306Y(SVG.C8481d c8481d) {
        SVG.C8503o c8503o = c8481d.f26271o;
        float fM32057f = c8503o != null ? c8503o.m32057f(this) : 0.0f;
        SVG.C8503o c8503o2 = c8481d.f26272p;
        float fM32058h = c8503o2 != null ? c8503o2.m32058h(this) : 0.0f;
        float fM32055d = c8481d.f26273q.m32055d(this);
        float f11 = fM32057f - fM32055d;
        float f12 = fM32058h - fM32055d;
        float f13 = fM32057f + fM32055d;
        float f14 = fM32058h + fM32055d;
        if (c8481d.f26299h == null) {
            float f15 = 2.0f * fM32055d;
            c8481d.f26299h = new SVG.C8475b(f11, f12, f15, f15);
        }
        float f16 = fM32055d * 0.5522848f;
        Path path = new Path();
        path.moveTo(fM32057f, f12);
        float f17 = fM32057f + f16;
        float f18 = fM32058h - f16;
        path.cubicTo(f17, f12, f13, f18, f13, fM32058h);
        float f19 = fM32058h + f16;
        path.cubicTo(f13, f19, f17, f14, fM32057f, f14);
        float f21 = fM32057f - f16;
        path.cubicTo(f21, f14, f11, f19, f11, fM32058h);
        path.cubicTo(f11, f18, f21, f12, fM32057f, f12);
        path.close();
        return path;
    }

    /* renamed from: Y0 */
    public final boolean m32307Y0() {
        Boolean bool = this.f26442d.f26478a.f26202B;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* renamed from: Z */
    public final Path m32308Z(SVG.C8491i c8491i) {
        SVG.C8503o c8503o = c8491i.f26295o;
        float fM32057f = c8503o != null ? c8503o.m32057f(this) : 0.0f;
        SVG.C8503o c8503o2 = c8491i.f26296p;
        float fM32058h = c8503o2 != null ? c8503o2.m32058h(this) : 0.0f;
        float fM32057f2 = c8491i.f26297q.m32057f(this);
        float fM32058h2 = c8491i.f26298r.m32058h(this);
        float f11 = fM32057f - fM32057f2;
        float f12 = fM32058h - fM32058h2;
        float f13 = fM32057f + fM32057f2;
        float f14 = fM32058h + fM32058h2;
        if (c8491i.f26299h == null) {
            c8491i.f26299h = new SVG.C8475b(f11, f12, fM32057f2 * 2.0f, 2.0f * fM32058h2);
        }
        float f15 = fM32057f2 * 0.5522848f;
        float f16 = fM32058h2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fM32057f, f12);
        float f17 = fM32057f + f15;
        float f18 = fM32058h - f16;
        path.cubicTo(f17, f12, f13, f18, f13, fM32058h);
        float f19 = fM32058h + f16;
        path.cubicTo(f13, f19, f17, f14, fM32057f, f14);
        float f21 = fM32057f - f15;
        path.cubicTo(f21, f14, f11, f19, f11, fM32058h);
        path.cubicTo(f11, f18, f21, f12, fM32057f, f12);
        path.close();
        return path;
    }

    /* renamed from: a0 */
    public final Path m32309a0(SVG.C8505p c8505p) {
        SVG.C8503o c8503o = c8505p.f26332o;
        float fM32057f = c8503o == null ? 0.0f : c8503o.m32057f(this);
        SVG.C8503o c8503o2 = c8505p.f26333p;
        float fM32058h = c8503o2 == null ? 0.0f : c8503o2.m32058h(this);
        SVG.C8503o c8503o3 = c8505p.f26334q;
        float fM32057f2 = c8503o3 == null ? 0.0f : c8503o3.m32057f(this);
        SVG.C8503o c8503o4 = c8505p.f26335r;
        float fM32058h2 = c8503o4 != null ? c8503o4.m32058h(this) : 0.0f;
        if (c8505p.f26299h == null) {
            c8505p.f26299h = new SVG.C8475b(Math.min(fM32057f, fM32057f2), Math.min(fM32058h, fM32058h2), Math.abs(fM32057f2 - fM32057f), Math.abs(fM32058h2 - fM32058h));
        }
        Path path = new Path();
        path.moveTo(fM32057f, fM32058h);
        path.lineTo(fM32057f2, fM32058h2);
        return path;
    }

    /* renamed from: b0 */
    public final Path m32310b0(SVG.C8523y c8523y) {
        Path path = new Path();
        float[] fArr = c8523y.f26372o;
        path.moveTo(fArr[0], fArr[1]);
        int i11 = 2;
        while (true) {
            float[] fArr2 = c8523y.f26372o;
            if (i11 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i11], fArr2[i11 + 1]);
            i11 += 2;
        }
        if (c8523y instanceof SVG.C8525z) {
            path.close();
        }
        if (c8523y.f26299h == null) {
            c8523y.f26299h = m32324m(path);
        }
        return path;
    }

    /* renamed from: c0 */
    public final Path m32311c0(SVG.C8473a0 c8473a0) {
        float fM32057f;
        float fM32058h;
        SVG.C8503o c8503o = c8473a0.f26253s;
        if (c8503o == null && c8473a0.f26254t == null) {
            fM32057f = 0.0f;
            fM32058h = 0.0f;
        } else {
            if (c8503o == null) {
                fM32057f = c8473a0.f26254t.m32058h(this);
            } else if (c8473a0.f26254t == null) {
                fM32057f = c8503o.m32057f(this);
            } else {
                fM32057f = c8503o.m32057f(this);
                fM32058h = c8473a0.f26254t.m32058h(this);
            }
            fM32058h = fM32057f;
        }
        float fMin = Math.min(fM32057f, c8473a0.f26251q.m32057f(this) / 2.0f);
        float fMin2 = Math.min(fM32058h, c8473a0.f26252r.m32058h(this) / 2.0f);
        SVG.C8503o c8503o2 = c8473a0.f26249o;
        float fM32057f2 = c8503o2 != null ? c8503o2.m32057f(this) : 0.0f;
        SVG.C8503o c8503o3 = c8473a0.f26250p;
        float fM32058h2 = c8503o3 != null ? c8503o3.m32058h(this) : 0.0f;
        float fM32057f3 = c8473a0.f26251q.m32057f(this);
        float fM32058h3 = c8473a0.f26252r.m32058h(this);
        if (c8473a0.f26299h == null) {
            c8473a0.f26299h = new SVG.C8475b(fM32057f2, fM32058h2, fM32057f3, fM32058h3);
        }
        float f11 = fM32057f3 + fM32057f2;
        float f12 = fM32058h2 + fM32058h3;
        Path path = new Path();
        if (fMin == 0.0f || fMin2 == 0.0f) {
            path.moveTo(fM32057f2, fM32058h2);
            path.lineTo(f11, fM32058h2);
            path.lineTo(f11, f12);
            path.lineTo(fM32057f2, f12);
            path.lineTo(fM32057f2, fM32058h2);
        } else {
            float f13 = fMin * 0.5522848f;
            float f14 = 0.5522848f * fMin2;
            float f15 = fM32058h2 + fMin2;
            path.moveTo(fM32057f2, f15);
            float f16 = f15 - f14;
            float f17 = fM32057f2 + fMin;
            float f18 = f17 - f13;
            path.cubicTo(fM32057f2, f16, f18, fM32058h2, f17, fM32058h2);
            float f19 = f11 - fMin;
            path.lineTo(f19, fM32058h2);
            float f21 = f19 + f13;
            path.cubicTo(f21, fM32058h2, f11, f16, f11, f15);
            float f22 = f12 - fMin2;
            path.lineTo(f11, f22);
            float f23 = f22 + f14;
            path.cubicTo(f11, f23, f21, f12, f19, f12);
            path.lineTo(f17, f12);
            float f24 = fM32057f2;
            path.cubicTo(f18, f12, f24, f23, fM32057f2, f22);
            path.lineTo(f24, f15);
        }
        path.close();
        return path;
    }

    /* renamed from: d0 */
    public final Path m32312d0(SVG.C8516u0 c8516u0) {
        List list = c8516u0.f26373o;
        float fM32058h = 0.0f;
        float fM32057f = (list == null || list.size() == 0) ? 0.0f : ((SVG.C8503o) c8516u0.f26373o.get(0)).m32057f(this);
        List list2 = c8516u0.f26374p;
        float fM32058h2 = (list2 == null || list2.size() == 0) ? 0.0f : ((SVG.C8503o) c8516u0.f26374p.get(0)).m32058h(this);
        List list3 = c8516u0.f26375q;
        float fM32057f2 = (list3 == null || list3.size() == 0) ? 0.0f : ((SVG.C8503o) c8516u0.f26375q.get(0)).m32057f(this);
        List list4 = c8516u0.f26376r;
        if (list4 != null && list4.size() != 0) {
            fM32058h = ((SVG.C8503o) c8516u0.f26376r.get(0)).m32058h(this);
        }
        if (this.f26442d.f26478a.f26234u != SVG.Style.TextAnchor.Start) {
            float fM32326n = m32326n(c8516u0);
            if (this.f26442d.f26478a.f26234u == SVG.Style.TextAnchor.Middle) {
                fM32326n /= 2.0f;
            }
            fM32057f -= fM32326n;
        }
        if (c8516u0.f26299h == null) {
            i iVar = new i(fM32057f, fM32058h2);
            m32268E(c8516u0, iVar);
            RectF rectF = iVar.f26489d;
            c8516u0.f26299h = new SVG.C8475b(rectF.left, rectF.top, rectF.width(), iVar.f26489d.height());
        }
        Path path = new Path();
        m32268E(c8516u0, new g(fM32057f + fM32057f2, fM32058h2 + fM32058h, path));
        return path;
    }

    /* renamed from: e0 */
    public final void m32313e0(boolean z11, SVG.C8475b c8475b, SVG.C8504o0 c8504o0) {
        float f11;
        float fM32056e;
        float f12;
        String str = c8504o0.f26304l;
        if (str != null) {
            m32273H(c8504o0, str);
        }
        Boolean bool = c8504o0.f26301i;
        int i11 = 0;
        boolean z12 = bool != null && bool.booleanValue();
        h hVar = this.f26442d;
        Paint paint = z11 ? hVar.f26481d : hVar.f26482e;
        if (z12) {
            SVG.C8503o c8503o = new SVG.C8503o(50.0f, SVG.Unit.percent);
            SVG.C8503o c8503o2 = c8504o0.f26327m;
            float fM32057f = c8503o2 != null ? c8503o2.m32057f(this) : c8503o.m32057f(this);
            SVG.C8503o c8503o3 = c8504o0.f26328n;
            float fM32058h = c8503o3 != null ? c8503o3.m32058h(this) : c8503o.m32058h(this);
            SVG.C8503o c8503o4 = c8504o0.f26329o;
            fM32056e = c8503o4 != null ? c8503o4.m32055d(this) : c8503o.m32055d(this);
            f11 = fM32057f;
            f12 = fM32058h;
        } else {
            SVG.C8503o c8503o5 = c8504o0.f26327m;
            float fM32056e2 = c8503o5 != null ? c8503o5.m32056e(this, 1.0f) : 0.5f;
            SVG.C8503o c8503o6 = c8504o0.f26328n;
            float fM32056e3 = c8503o6 != null ? c8503o6.m32056e(this, 1.0f) : 0.5f;
            SVG.C8503o c8503o7 = c8504o0.f26329o;
            f11 = fM32056e2;
            fM32056e = c8503o7 != null ? c8503o7.m32056e(this, 1.0f) : 0.5f;
            f12 = fM32056e3;
        }
        m32296S0();
        this.f26442d = m32283M(c8504o0);
        Matrix matrix = new Matrix();
        if (!z12) {
            matrix.preTranslate(c8475b.f26257a, c8475b.f26258b);
            matrix.preScale(c8475b.f26259c, c8475b.f26260d);
        }
        Matrix matrix2 = c8504o0.f26302j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = c8504o0.f26300h.size();
        if (size == 0) {
            m32294R0();
            if (z11) {
                this.f26442d.f26479b = false;
                return;
            } else {
                this.f26442d.f26480c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it = c8504o0.f26300h.iterator();
        float f13 = -1.0f;
        while (it.hasNext()) {
            SVG.C8479c0 c8479c0 = (SVG.C8479c0) ((SVG.C8498l0) it.next());
            Float f14 = c8479c0.f26270h;
            float fFloatValue = f14 != null ? f14.floatValue() : 0.0f;
            if (i11 == 0 || fFloatValue >= f13) {
                fArr[i11] = fFloatValue;
                f13 = fFloatValue;
            } else {
                fArr[i11] = f13;
            }
            m32296S0();
            m32303W0(this.f26442d, c8479c0);
            SVG.Style style = this.f26442d.f26478a;
            SVG.C8485f c8485f = (SVG.C8485f) style.f26203C;
            if (c8485f == null) {
                c8485f = SVG.C8485f.f26280b;
            }
            iArr[i11] = m32258x(c8485f.f26282a, style.f26204D.floatValue());
            i11++;
            m32294R0();
        }
        if (fM32056e == 0.0f || size == 1) {
            m32294R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        SVG.GradientSpread gradientSpread = c8504o0.f26303k;
        if (gradientSpread != null) {
            if (gradientSpread == SVG.GradientSpread.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (gradientSpread == SVG.GradientSpread.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        m32294R0();
        RadialGradient radialGradient = new RadialGradient(f11, f12, fM32056e, iArr, fArr, tileMode2);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(m32257w(this.f26442d.f26478a.f26217d.floatValue()));
    }

    /* renamed from: f0 */
    public final SVG.C8475b m32314f0(SVG.C8503o c8503o, SVG.C8503o c8503o2, SVG.C8503o c8503o3, SVG.C8503o c8503o4) {
        float fM32057f = c8503o != null ? c8503o.m32057f(this) : 0.0f;
        float fM32058h = c8503o2 != null ? c8503o2.m32058h(this) : 0.0f;
        SVG.C8475b c8475bM32295S = m32295S();
        return new SVG.C8475b(fM32057f, fM32058h, c8503o3 != null ? c8503o3.m32057f(this) : c8475bM32295S.f26259c, c8503o4 != null ? c8503o4.m32058h(this) : c8475bM32295S.f26260d);
    }

    /* renamed from: g0 */
    public final Path m32315g0(SVG.AbstractC8492i0 abstractC8492i0, boolean z11) {
        Path pathM32312d0;
        Path pathM32318j;
        this.f26443e.push(this.f26442d);
        h hVar = new h(this.f26442d);
        this.f26442d = hVar;
        m32303W0(hVar, abstractC8492i0);
        if (!m32260A() || !m32307Y0()) {
            this.f26442d = (h) this.f26443e.pop();
            return null;
        }
        if (abstractC8492i0 instanceof SVG.C8477b1) {
            if (!z11) {
                m32244F("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            SVG.C8477b1 c8477b1 = (SVG.C8477b1) abstractC8492i0;
            SVG.C8498l0 c8498l0M32024u = abstractC8492i0.f26316a.m32024u(c8477b1.f26261p);
            if (c8498l0M32024u == null) {
                m32244F("Use reference '%s' not found", c8477b1.f26261p);
                this.f26442d = (h) this.f26443e.pop();
                return null;
            }
            if (!(c8498l0M32024u instanceof SVG.AbstractC8492i0)) {
                this.f26442d = (h) this.f26443e.pop();
                return null;
            }
            pathM32312d0 = m32315g0((SVG.AbstractC8492i0) c8498l0M32024u, false);
            if (pathM32312d0 == null) {
                return null;
            }
            if (c8477b1.f26299h == null) {
                c8477b1.f26299h = m32324m(pathM32312d0);
            }
            Matrix matrix = c8477b1.f26315o;
            if (matrix != null) {
                pathM32312d0.transform(matrix);
            }
        } else if (abstractC8492i0 instanceof SVG.AbstractC8495k) {
            SVG.AbstractC8495k abstractC8495k = (SVG.AbstractC8495k) abstractC8492i0;
            if (abstractC8492i0 instanceof SVG.C8515u) {
                pathM32312d0 = new d(((SVG.C8515u) abstractC8492i0).f26354o).m32351f();
                if (abstractC8492i0.f26299h == null) {
                    abstractC8492i0.f26299h = m32324m(pathM32312d0);
                }
            } else {
                pathM32312d0 = abstractC8492i0 instanceof SVG.C8473a0 ? m32311c0((SVG.C8473a0) abstractC8492i0) : abstractC8492i0 instanceof SVG.C8481d ? m32306Y((SVG.C8481d) abstractC8492i0) : abstractC8492i0 instanceof SVG.C8491i ? m32308Z((SVG.C8491i) abstractC8492i0) : abstractC8492i0 instanceof SVG.C8523y ? m32310b0((SVG.C8523y) abstractC8492i0) : null;
            }
            if (pathM32312d0 == null) {
                return null;
            }
            if (abstractC8495k.f26299h == null) {
                abstractC8495k.f26299h = m32324m(pathM32312d0);
            }
            Matrix matrix2 = abstractC8495k.f26310n;
            if (matrix2 != null) {
                pathM32312d0.transform(matrix2);
            }
            pathM32312d0.setFillType(m32289P());
        } else {
            if (!(abstractC8492i0 instanceof SVG.C8516u0)) {
                m32244F("Invalid %s element found in clipPath definition", abstractC8492i0.mo32032o());
                return null;
            }
            SVG.C8516u0 c8516u0 = (SVG.C8516u0) abstractC8492i0;
            pathM32312d0 = m32312d0(c8516u0);
            if (pathM32312d0 == null) {
                return null;
            }
            Matrix matrix3 = c8516u0.f26356s;
            if (matrix3 != null) {
                pathM32312d0.transform(matrix3);
            }
            pathM32312d0.setFillType(m32289P());
        }
        if (this.f26442d.f26478a.f26205E != null && (pathM32318j = m32318j(abstractC8492i0, abstractC8492i0.f26299h)) != null) {
            pathM32312d0.op(pathM32318j, Path.Op.INTERSECT);
        }
        this.f26442d = (h) this.f26443e.pop();
        return pathM32312d0;
    }

    /* renamed from: h0 */
    public final void m32316h0() {
        this.f26444f.pop();
        this.f26445g.pop();
    }

    /* renamed from: i0 */
    public final void m32317i0(SVG.InterfaceC8490h0 interfaceC8490h0) {
        this.f26444f.push(interfaceC8490h0);
        this.f26445g.push(this.f26439a.getMatrix());
    }

    /* renamed from: j */
    public final Path m32318j(SVG.AbstractC8492i0 abstractC8492i0, SVG.C8475b c8475b) {
        Path pathM32315g0;
        SVG.C8498l0 c8498l0M32024u = abstractC8492i0.f26316a.m32024u(this.f26442d.f26478a.f26205E);
        if (c8498l0M32024u == null) {
            m32244F("ClipPath reference '%s' not found", this.f26442d.f26478a.f26205E);
            return null;
        }
        SVG.C8483e c8483e = (SVG.C8483e) c8498l0M32024u;
        this.f26443e.push(this.f26442d);
        this.f26442d = m32283M(c8483e);
        Boolean bool = c8483e.f26279p;
        boolean z11 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(c8475b.f26257a, c8475b.f26258b);
            matrix.preScale(c8475b.f26259c, c8475b.f26260d);
        }
        Matrix matrix2 = c8483e.f26315o;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (SVG.C8498l0 c8498l0 : c8483e.f26283i) {
            if ((c8498l0 instanceof SVG.AbstractC8492i0) && (pathM32315g0 = m32315g0((SVG.AbstractC8492i0) c8498l0, true)) != null) {
                path.op(pathM32315g0, Path.Op.UNION);
            }
        }
        if (this.f26442d.f26478a.f26205E != null) {
            if (c8483e.f26299h == null) {
                c8483e.f26299h = m32324m(path);
            }
            Path pathM32318j = m32318j(c8483e, c8483e.f26299h);
            if (pathM32318j != null) {
                path.op(pathM32318j, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f26442d = (h) this.f26443e.pop();
        return path;
    }

    /* renamed from: j0 */
    public final void m32319j0(SVG.AbstractC8492i0 abstractC8492i0) {
        m32321k0(abstractC8492i0, abstractC8492i0.f26299h);
    }

    /* renamed from: k */
    public final List m32320k(SVG.C8505p c8505p) {
        SVG.C8503o c8503o = c8505p.f26332o;
        float fM32057f = c8503o != null ? c8503o.m32057f(this) : 0.0f;
        SVG.C8503o c8503o2 = c8505p.f26333p;
        float fM32058h = c8503o2 != null ? c8503o2.m32058h(this) : 0.0f;
        SVG.C8503o c8503o3 = c8505p.f26334q;
        float fM32057f2 = c8503o3 != null ? c8503o3.m32057f(this) : 0.0f;
        SVG.C8503o c8503o4 = c8505p.f26335r;
        float fM32058h2 = c8503o4 != null ? c8503o4.m32058h(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f11 = fM32057f2 - fM32057f;
        float f12 = fM32058h2 - fM32058h;
        arrayList.add(new c(fM32057f, fM32058h, f11, f12));
        arrayList.add(new c(fM32057f2, fM32058h2, f11, f12));
        return arrayList;
    }

    /* renamed from: k0 */
    public final void m32321k0(SVG.AbstractC8492i0 abstractC8492i0, SVG.C8475b c8475b) {
        if (this.f26442d.f26478a.f26207G != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            this.f26439a.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.f26439a.saveLayer(null, paint2, 31);
            SVG.C8509r c8509r = (SVG.C8509r) this.f26441c.m32024u(this.f26442d.f26478a.f26207G);
            m32278J0(c8509r, abstractC8492i0, c8475b);
            this.f26439a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            this.f26439a.saveLayer(null, paint3, 31);
            m32278J0(c8509r, abstractC8492i0, c8475b);
            this.f26439a.restore();
            this.f26439a.restore();
        }
        m32294R0();
    }

    /* renamed from: l */
    public final List m32322l(SVG.C8523y c8523y) {
        int length = c8523y.f26372o.length;
        int i11 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = c8523y.f26372o;
        c cVar = new c(fArr[0], fArr[1], 0.0f, 0.0f);
        float f11 = 0.0f;
        float f12 = 0.0f;
        while (i11 < length) {
            float[] fArr2 = c8523y.f26372o;
            float f13 = fArr2[i11];
            float f14 = fArr2[i11 + 1];
            cVar.m32349a(f13, f14);
            arrayList.add(cVar);
            i11 += 2;
            cVar = new c(f13, f14, f13 - cVar.f26459a, f14 - cVar.f26460b);
            f11 = f13;
            f12 = f14;
        }
        if (!(c8523y instanceof SVG.C8525z)) {
            arrayList.add(cVar);
            return arrayList;
        }
        float[] fArr3 = c8523y.f26372o;
        float f15 = fArr3[0];
        if (f11 != f15) {
            float f16 = fArr3[1];
            if (f12 != f16) {
                cVar.m32349a(f15, f16);
                arrayList.add(cVar);
                c cVar2 = new c(f15, f16, f15 - cVar.f26459a, f16 - cVar.f26460b);
                cVar2.m32350b((c) arrayList.get(0));
                arrayList.add(cVar2);
                arrayList.set(0, cVar2);
            }
        }
        return arrayList;
    }

    /* renamed from: l0 */
    public final void m32323l0(SVG.C8498l0 c8498l0, j jVar) {
        float f11;
        float fM32058h;
        float fM32057f;
        SVG.Style.TextAnchor textAnchorM32287O;
        if (jVar.mo32353a((SVG.AbstractC8520w0) c8498l0)) {
            if (c8498l0 instanceof SVG.C8522x0) {
                m32296S0();
                m32282L0((SVG.C8522x0) c8498l0);
                m32294R0();
                return;
            }
            if (!(c8498l0 instanceof SVG.C8514t0)) {
                if (c8498l0 instanceof SVG.C8512s0) {
                    m32296S0();
                    SVG.C8512s0 c8512s0 = (SVG.C8512s0) c8498l0;
                    m32303W0(this.f26442d, c8512s0);
                    if (m32260A()) {
                        m32334r((SVG.AbstractC8492i0) c8512s0.mo32033e());
                        SVG.C8498l0 c8498l0M32024u = c8498l0.f26316a.m32024u(c8512s0.f26349o);
                        if (c8498l0M32024u == null || !(c8498l0M32024u instanceof SVG.AbstractC8520w0)) {
                            m32244F("Tref reference '%s' not found", c8512s0.f26349o);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            m32271G((SVG.AbstractC8520w0) c8498l0M32024u, sb2);
                            if (sb2.length() > 0) {
                                jVar.mo32352b(sb2.toString());
                            }
                        }
                    }
                    m32294R0();
                    return;
                }
                return;
            }
            m32259y("TSpan render", new Object[0]);
            m32296S0();
            SVG.C8514t0 c8514t0 = (SVG.C8514t0) c8498l0;
            m32303W0(this.f26442d, c8514t0);
            if (m32260A()) {
                List list = c8514t0.f26373o;
                boolean z11 = list != null && list.size() > 0;
                boolean z12 = jVar instanceof f;
                float fM32058h2 = 0.0f;
                if (z12) {
                    float fM32057f2 = !z11 ? ((f) jVar).f26471b : ((SVG.C8503o) c8514t0.f26373o.get(0)).m32057f(this);
                    List list2 = c8514t0.f26374p;
                    fM32058h = (list2 == null || list2.size() == 0) ? ((f) jVar).f26472c : ((SVG.C8503o) c8514t0.f26374p.get(0)).m32058h(this);
                    List list3 = c8514t0.f26375q;
                    fM32057f = (list3 == null || list3.size() == 0) ? 0.0f : ((SVG.C8503o) c8514t0.f26375q.get(0)).m32057f(this);
                    List list4 = c8514t0.f26376r;
                    if (list4 != null && list4.size() != 0) {
                        fM32058h2 = ((SVG.C8503o) c8514t0.f26376r.get(0)).m32058h(this);
                    }
                    f11 = fM32058h2;
                    fM32058h2 = fM32057f2;
                } else {
                    f11 = 0.0f;
                    fM32058h = 0.0f;
                    fM32057f = 0.0f;
                }
                if (z11 && (textAnchorM32287O = m32287O()) != SVG.Style.TextAnchor.Start) {
                    float fM32326n = m32326n(c8514t0);
                    if (textAnchorM32287O == SVG.Style.TextAnchor.Middle) {
                        fM32326n /= 2.0f;
                    }
                    fM32058h2 -= fM32326n;
                }
                m32334r((SVG.AbstractC8492i0) c8514t0.mo32033e());
                if (z12) {
                    f fVar = (f) jVar;
                    fVar.f26471b = fM32058h2 + fM32057f;
                    fVar.f26472c = fM32058h + f11;
                }
                boolean zM32325m0 = m32325m0();
                m32268E(c8514t0, jVar);
                if (zM32325m0) {
                    m32319j0(c8514t0);
                }
            }
            m32294R0();
        }
    }

    /* renamed from: m */
    public final SVG.C8475b m32324m(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new SVG.C8475b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    /* renamed from: m0 */
    public final boolean m32325m0() {
        SVG.C8498l0 c8498l0M32024u;
        if (!m32284M0()) {
            return false;
        }
        this.f26439a.saveLayerAlpha(null, m32257w(this.f26442d.f26478a.f26226m.floatValue()), 31);
        this.f26443e.push(this.f26442d);
        h hVar = new h(this.f26442d);
        this.f26442d = hVar;
        String str = hVar.f26478a.f26207G;
        if (str != null && ((c8498l0M32024u = this.f26441c.m32024u(str)) == null || !(c8498l0M32024u instanceof SVG.C8509r))) {
            m32244F("Mask reference '%s' not found", this.f26442d.f26478a.f26207G);
            this.f26442d.f26478a.f26207G = null;
        }
        return true;
    }

    /* renamed from: n */
    public final float m32326n(SVG.AbstractC8520w0 abstractC8520w0) {
        k kVar = new k(this, null);
        m32268E(abstractC8520w0, kVar);
        return kVar.f26492b;
    }

    /* renamed from: n0 */
    public final c m32327n0(c cVar, c cVar2, c cVar3) {
        float fM32266D = m32266D(cVar2.f26461c, cVar2.f26462d, cVar2.f26459a - cVar.f26459a, cVar2.f26460b - cVar.f26460b);
        if (fM32266D == 0.0f) {
            fM32266D = m32266D(cVar2.f26461c, cVar2.f26462d, cVar3.f26459a - cVar2.f26459a, cVar3.f26460b - cVar2.f26460b);
        }
        if (fM32266D > 0.0f || (fM32266D == 0.0f && (cVar2.f26461c > 0.0f || cVar2.f26462d >= 0.0f))) {
            return cVar2;
        }
        cVar2.f26461c = -cVar2.f26461c;
        cVar2.f26462d = -cVar2.f26462d;
        return cVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r12 != 8) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Matrix m32328o(com.caverock.androidsvg.SVG.C8475b r10, com.caverock.androidsvg.SVG.C8475b r11, com.caverock.androidsvg.PreserveAspectRatio r12) {
        /*
            r9 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r12 == 0) goto L9d
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = r12.m32001a()
            if (r1 != 0) goto Lf
            goto L9d
        Lf:
            float r1 = r10.f26259c
            float r2 = r11.f26259c
            float r1 = r1 / r2
            float r2 = r10.f26260d
            float r3 = r11.f26260d
            float r2 = r2 / r3
            float r3 = r11.f26257a
            float r3 = -r3
            float r4 = r11.f26258b
            float r4 = -r4
            com.caverock.androidsvg.PreserveAspectRatio r5 = com.caverock.androidsvg.PreserveAspectRatio.f26184d
            boolean r5 = r12.equals(r5)
            if (r5 == 0) goto L35
            float r11 = r10.f26257a
            float r10 = r10.f26258b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r2)
            r0.preTranslate(r3, r4)
            return r0
        L35:
            com.caverock.androidsvg.PreserveAspectRatio$Scale r5 = r12.m32002b()
            com.caverock.androidsvg.PreserveAspectRatio$Scale r6 = com.caverock.androidsvg.PreserveAspectRatio.Scale.slice
            if (r5 != r6) goto L42
            float r1 = java.lang.Math.max(r1, r2)
            goto L46
        L42:
            float r1 = java.lang.Math.min(r1, r2)
        L46:
            float r2 = r10.f26259c
            float r2 = r2 / r1
            float r5 = r10.f26260d
            float r5 = r5 / r1
            int[] r6 = com.caverock.androidsvg.C8542e.a.f26447a
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r7 = r12.m32001a()
            int r7 = r7.ordinal()
            r7 = r6[r7]
            r8 = 1073741824(0x40000000, float:2.0)
            switch(r7) {
                case 1: goto L63;
                case 2: goto L63;
                case 3: goto L63;
                case 4: goto L5e;
                case 5: goto L5e;
                case 6: goto L5e;
                default: goto L5d;
            }
        L5d:
            goto L68
        L5e:
            float r7 = r11.f26259c
            float r7 = r7 - r2
        L61:
            float r3 = r3 - r7
            goto L68
        L63:
            float r7 = r11.f26259c
            float r7 = r7 - r2
            float r7 = r7 / r8
            goto L61
        L68:
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r12 = r12.m32001a()
            int r12 = r12.ordinal()
            r12 = r6[r12]
            r2 = 2
            if (r12 == r2) goto L8b
            r2 = 3
            if (r12 == r2) goto L86
            r2 = 5
            if (r12 == r2) goto L8b
            r2 = 6
            if (r12 == r2) goto L86
            r2 = 7
            if (r12 == r2) goto L8b
            r2 = 8
            if (r12 == r2) goto L86
            goto L90
        L86:
            float r11 = r11.f26260d
            float r11 = r11 - r5
        L89:
            float r4 = r4 - r11
            goto L90
        L8b:
            float r11 = r11.f26260d
            float r11 = r11 - r5
            float r11 = r11 / r8
            goto L89
        L90:
            float r11 = r10.f26257a
            float r10 = r10.f26258b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r1)
            r0.preTranslate(r3, r4)
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.C8542e.m32328o(com.caverock.androidsvg.SVG$b, com.caverock.androidsvg.SVG$b, com.caverock.androidsvg.PreserveAspectRatio):android.graphics.Matrix");
    }

    /* renamed from: o0 */
    public final void m32329o0(SVG.C8481d c8481d) {
        m32259y("Circle render", new Object[0]);
        SVG.C8503o c8503o = c8481d.f26273q;
        if (c8503o == null || c8503o.m32060l()) {
            return;
        }
        m32303W0(this.f26442d, c8481d);
        if (m32260A() && m32307Y0()) {
            Matrix matrix = c8481d.f26310n;
            if (matrix != null) {
                this.f26439a.concat(matrix);
            }
            Path pathM32306Y = m32306Y(c8481d);
            m32300U0(c8481d);
            m32334r(c8481d);
            m32330p(c8481d);
            boolean zM32325m0 = m32325m0();
            if (this.f26442d.f26479b) {
                m32262B(c8481d, pathM32306Y);
            }
            if (this.f26442d.f26480c) {
                m32264C(pathM32306Y);
            }
            if (zM32325m0) {
                m32319j0(c8481d);
            }
        }
    }

    /* renamed from: p */
    public final void m32330p(SVG.AbstractC8492i0 abstractC8492i0) {
        m32332q(abstractC8492i0, abstractC8492i0.f26299h);
    }

    /* renamed from: p0 */
    public final void m32331p0(SVG.C8491i c8491i) {
        m32259y("Ellipse render", new Object[0]);
        SVG.C8503o c8503o = c8491i.f26297q;
        if (c8503o == null || c8491i.f26298r == null || c8503o.m32060l() || c8491i.f26298r.m32060l()) {
            return;
        }
        m32303W0(this.f26442d, c8491i);
        if (m32260A() && m32307Y0()) {
            Matrix matrix = c8491i.f26310n;
            if (matrix != null) {
                this.f26439a.concat(matrix);
            }
            Path pathM32308Z = m32308Z(c8491i);
            m32300U0(c8491i);
            m32334r(c8491i);
            m32330p(c8491i);
            boolean zM32325m0 = m32325m0();
            if (this.f26442d.f26479b) {
                m32262B(c8491i, pathM32308Z);
            }
            if (this.f26442d.f26480c) {
                m32264C(pathM32308Z);
            }
            if (zM32325m0) {
                m32319j0(c8491i);
            }
        }
    }

    /* renamed from: q */
    public final void m32332q(SVG.AbstractC8492i0 abstractC8492i0, SVG.C8475b c8475b) {
        Path pathM32318j;
        if (this.f26442d.f26478a.f26205E == null || (pathM32318j = m32318j(abstractC8492i0, c8475b)) == null) {
            return;
        }
        this.f26439a.clipPath(pathM32318j);
    }

    /* renamed from: q0 */
    public final void m32333q0(SVG.C8497l c8497l) {
        m32259y("Group render", new Object[0]);
        m32303W0(this.f26442d, c8497l);
        if (m32260A()) {
            Matrix matrix = c8497l.f26315o;
            if (matrix != null) {
                this.f26439a.concat(matrix);
            }
            m32330p(c8497l);
            boolean zM32325m0 = m32325m0();
            m32270F0(c8497l, true);
            if (zM32325m0) {
                m32319j0(c8497l);
            }
            m32300U0(c8497l);
        }
    }

    /* renamed from: r */
    public final void m32334r(SVG.AbstractC8492i0 abstractC8492i0) {
        SVG.AbstractC8500m0 abstractC8500m0 = this.f26442d.f26478a.f26215b;
        if (abstractC8500m0 instanceof SVG.C8513t) {
            m32346z(true, abstractC8492i0.f26299h, (SVG.C8513t) abstractC8500m0);
        }
        SVG.AbstractC8500m0 abstractC8500m02 = this.f26442d.f26478a.f26218e;
        if (abstractC8500m02 instanceof SVG.C8513t) {
            m32346z(false, abstractC8492i0.f26299h, (SVG.C8513t) abstractC8500m02);
        }
    }

    /* renamed from: r0 */
    public final void m32335r0(SVG.C8501n c8501n) {
        SVG.C8503o c8503o;
        String str;
        m32259y("Image render", new Object[0]);
        SVG.C8503o c8503o2 = c8501n.f26321s;
        if (c8503o2 == null || c8503o2.m32060l() || (c8503o = c8501n.f26322t) == null || c8503o.m32060l() || (str = c8501n.f26318p) == null) {
            return;
        }
        PreserveAspectRatio preserveAspectRatio = c8501n.f26324o;
        if (preserveAspectRatio == null) {
            preserveAspectRatio = PreserveAspectRatio.f26185e;
        }
        Bitmap bitmapM32336s = m32336s(str);
        if (bitmapM32336s == null) {
            SVG.m32003k();
            return;
        }
        SVG.C8475b c8475b = new SVG.C8475b(0.0f, 0.0f, bitmapM32336s.getWidth(), bitmapM32336s.getHeight());
        m32303W0(this.f26442d, c8501n);
        if (m32260A() && m32307Y0()) {
            Matrix matrix = c8501n.f26323u;
            if (matrix != null) {
                this.f26439a.concat(matrix);
            }
            SVG.C8503o c8503o3 = c8501n.f26319q;
            float fM32057f = c8503o3 != null ? c8503o3.m32057f(this) : 0.0f;
            SVG.C8503o c8503o4 = c8501n.f26320r;
            this.f26442d.f26483f = new SVG.C8475b(fM32057f, c8503o4 != null ? c8503o4.m32058h(this) : 0.0f, c8501n.f26321s.m32057f(this), c8501n.f26322t.m32057f(this));
            if (!this.f26442d.f26478a.f26235v.booleanValue()) {
                SVG.C8475b c8475b2 = this.f26442d.f26483f;
                m32288O0(c8475b2.f26257a, c8475b2.f26258b, c8475b2.f26259c, c8475b2.f26260d);
            }
            c8501n.f26299h = this.f26442d.f26483f;
            m32300U0(c8501n);
            m32330p(c8501n);
            boolean zM32325m0 = m32325m0();
            m32305X0();
            this.f26439a.save();
            this.f26439a.concat(m32328o(this.f26442d.f26483f, c8475b, preserveAspectRatio));
            this.f26439a.drawBitmap(bitmapM32336s, 0.0f, 0.0f, new Paint(this.f26442d.f26478a.f26213M != SVG.Style.RenderQuality.optimizeSpeed ? 2 : 0));
            this.f26439a.restore();
            if (zM32325m0) {
                m32319j0(c8501n);
            }
        }
    }

    /* renamed from: s */
    public final Bitmap m32336s(String str) {
        int iIndexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (iIndexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e11) {
            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e11);
            return null;
        }
    }

    /* renamed from: s0 */
    public final void m32337s0(SVG.C8505p c8505p) {
        m32259y("Line render", new Object[0]);
        m32303W0(this.f26442d, c8505p);
        if (m32260A() && m32307Y0() && this.f26442d.f26480c) {
            Matrix matrix = c8505p.f26310n;
            if (matrix != null) {
                this.f26439a.concat(matrix);
            }
            Path pathM32309a0 = m32309a0(c8505p);
            m32300U0(c8505p);
            m32334r(c8505p);
            m32330p(c8505p);
            boolean zM32325m0 = m32325m0();
            m32264C(pathM32309a0);
            m32276I0(c8505p);
            if (zM32325m0) {
                m32319j0(c8505p);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Typeface m32338t(java.lang.String r6, java.lang.Integer r7, com.caverock.androidsvg.SVG.Style.FontStyle r8) {
        /*
            r5 = this;
            com.caverock.androidsvg.SVG$Style$FontStyle r0 = com.caverock.androidsvg.SVG.Style.FontStyle.Italic
            r1 = 0
            r2 = 1
            if (r8 != r0) goto L8
            r8 = 1
            goto L9
        L8:
            r8 = 0
        L9:
            int r7 = r7.intValue()
            r0 = 500(0x1f4, float:7.0E-43)
            r3 = 2
            r4 = 3
            if (r7 <= r0) goto L19
            if (r8 == 0) goto L17
            r7 = 3
            goto L1e
        L17:
            r7 = 1
            goto L1e
        L19:
            if (r8 == 0) goto L1d
            r7 = 2
            goto L1e
        L1d:
            r7 = 0
        L1e:
            r6.getClass()
            int r8 = r6.hashCode()
            r0 = -1
            switch(r8) {
                case -1536685117: goto L57;
                case -1431958525: goto L4c;
                case -1081737434: goto L41;
                case 109326717: goto L36;
                case 1126973893: goto L2b;
                default: goto L29;
            }
        L29:
            r1 = -1
            goto L60
        L2b:
            java.lang.String r8 = "cursive"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L34
            goto L29
        L34:
            r1 = 4
            goto L60
        L36:
            java.lang.String r8 = "serif"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L3f
            goto L29
        L3f:
            r1 = 3
            goto L60
        L41:
            java.lang.String r8 = "fantasy"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L4a
            goto L29
        L4a:
            r1 = 2
            goto L60
        L4c:
            java.lang.String r8 = "monospace"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L55
            goto L29
        L55:
            r1 = 1
            goto L60
        L57:
            java.lang.String r8 = "sans-serif"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L60
            goto L29
        L60:
            switch(r1) {
                case 0: goto L81;
                case 1: goto L7a;
                case 2: goto L73;
                case 3: goto L6c;
                case 4: goto L65;
                default: goto L63;
            }
        L63:
            r6 = 0
            return r6
        L65:
            android.graphics.Typeface r6 = android.graphics.Typeface.SANS_SERIF
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
            return r6
        L6c:
            android.graphics.Typeface r6 = android.graphics.Typeface.SERIF
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
            return r6
        L73:
            android.graphics.Typeface r6 = android.graphics.Typeface.SANS_SERIF
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
            return r6
        L7a:
            android.graphics.Typeface r6 = android.graphics.Typeface.MONOSPACE
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
            return r6
        L81:
            android.graphics.Typeface r6 = android.graphics.Typeface.SANS_SERIF
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.C8542e.m32338t(java.lang.String, java.lang.Integer, com.caverock.androidsvg.SVG$Style$FontStyle):android.graphics.Typeface");
    }

    /* renamed from: t0 */
    public final void m32339t0(SVG.C8515u c8515u) {
        m32259y("Path render", new Object[0]);
        if (c8515u.f26354o == null) {
            return;
        }
        m32303W0(this.f26442d, c8515u);
        if (m32260A() && m32307Y0()) {
            h hVar = this.f26442d;
            if (hVar.f26480c || hVar.f26479b) {
                Matrix matrix = c8515u.f26310n;
                if (matrix != null) {
                    this.f26439a.concat(matrix);
                }
                Path pathM32351f = new d(c8515u.f26354o).m32351f();
                if (c8515u.f26299h == null) {
                    c8515u.f26299h = m32324m(pathM32351f);
                }
                m32300U0(c8515u);
                m32334r(c8515u);
                m32330p(c8515u);
                boolean zM32325m0 = m32325m0();
                if (this.f26442d.f26479b) {
                    pathM32351f.setFillType(m32299U());
                    m32262B(c8515u, pathM32351f);
                }
                if (this.f26442d.f26480c) {
                    m32264C(pathM32351f);
                }
                m32276I0(c8515u);
                if (zM32325m0) {
                    m32319j0(c8515u);
                }
            }
        }
    }

    /* renamed from: u */
    public final void m32340u(SVG.C8498l0 c8498l0) {
        Boolean bool;
        if ((c8498l0 instanceof SVG.AbstractC8494j0) && (bool = ((SVG.AbstractC8494j0) c8498l0).f26306d) != null) {
            this.f26442d.f26485h = bool.booleanValue();
        }
    }

    /* renamed from: u0 */
    public final void m32341u0(SVG.C8523y c8523y) {
        m32259y("PolyLine render", new Object[0]);
        m32303W0(this.f26442d, c8523y);
        if (m32260A() && m32307Y0()) {
            h hVar = this.f26442d;
            if (hVar.f26480c || hVar.f26479b) {
                Matrix matrix = c8523y.f26310n;
                if (matrix != null) {
                    this.f26439a.concat(matrix);
                }
                if (c8523y.f26372o.length < 2) {
                    return;
                }
                Path pathM32310b0 = m32310b0(c8523y);
                m32300U0(c8523y);
                pathM32310b0.setFillType(m32299U());
                m32334r(c8523y);
                m32330p(c8523y);
                boolean zM32325m0 = m32325m0();
                if (this.f26442d.f26479b) {
                    m32262B(c8523y, pathM32310b0);
                }
                if (this.f26442d.f26480c) {
                    m32264C(pathM32310b0);
                }
                m32276I0(c8523y);
                if (zM32325m0) {
                    m32319j0(c8523y);
                }
            }
        }
    }

    /* renamed from: v0 */
    public final void m32342v0(SVG.C8525z c8525z) {
        m32259y("Polygon render", new Object[0]);
        m32303W0(this.f26442d, c8525z);
        if (m32260A() && m32307Y0()) {
            h hVar = this.f26442d;
            if (hVar.f26480c || hVar.f26479b) {
                Matrix matrix = c8525z.f26310n;
                if (matrix != null) {
                    this.f26439a.concat(matrix);
                }
                if (c8525z.f26372o.length < 2) {
                    return;
                }
                Path pathM32310b0 = m32310b0(c8525z);
                m32300U0(c8525z);
                m32334r(c8525z);
                m32330p(c8525z);
                boolean zM32325m0 = m32325m0();
                if (this.f26442d.f26479b) {
                    m32262B(c8525z, pathM32310b0);
                }
                if (this.f26442d.f26480c) {
                    m32264C(pathM32310b0);
                }
                m32276I0(c8525z);
                if (zM32325m0) {
                    m32319j0(c8525z);
                }
            }
        }
    }

    /* renamed from: w0 */
    public final void m32343w0(SVG.C8473a0 c8473a0) {
        m32259y("Rect render", new Object[0]);
        SVG.C8503o c8503o = c8473a0.f26251q;
        if (c8503o == null || c8473a0.f26252r == null || c8503o.m32060l() || c8473a0.f26252r.m32060l()) {
            return;
        }
        m32303W0(this.f26442d, c8473a0);
        if (m32260A() && m32307Y0()) {
            Matrix matrix = c8473a0.f26310n;
            if (matrix != null) {
                this.f26439a.concat(matrix);
            }
            Path pathM32311c0 = m32311c0(c8473a0);
            m32300U0(c8473a0);
            m32334r(c8473a0);
            m32330p(c8473a0);
            boolean zM32325m0 = m32325m0();
            if (this.f26442d.f26479b) {
                m32262B(c8473a0, pathM32311c0);
            }
            if (this.f26442d.f26480c) {
                m32264C(pathM32311c0);
            }
            if (zM32325m0) {
                m32319j0(c8473a0);
            }
        }
    }

    /* renamed from: x0 */
    public final void m32344x0(SVG.C8482d0 c8482d0) {
        m32347z0(c8482d0, m32314f0(c8482d0.f26274q, c8482d0.f26275r, c8482d0.f26276s, c8482d0.f26277t), c8482d0.f26336p, c8482d0.f26324o);
    }

    /* renamed from: y0 */
    public final void m32345y0(SVG.C8482d0 c8482d0, SVG.C8475b c8475b) {
        m32347z0(c8482d0, c8475b, c8482d0.f26336p, c8482d0.f26324o);
    }

    /* renamed from: z */
    public final void m32346z(boolean z11, SVG.C8475b c8475b, SVG.C8513t c8513t) {
        SVG.C8498l0 c8498l0M32024u = this.f26441c.m32024u(c8513t.f26351a);
        if (c8498l0M32024u == null) {
            m32244F("%s reference '%s' not found", z11 ? "Fill" : "Stroke", c8513t.f26351a);
            SVG.AbstractC8500m0 abstractC8500m0 = c8513t.f26352b;
            if (abstractC8500m0 != null) {
                m32290P0(this.f26442d, z11, abstractC8500m0);
                return;
            } else if (z11) {
                this.f26442d.f26479b = false;
                return;
            } else {
                this.f26442d.f26480c = false;
                return;
            }
        }
        if (c8498l0M32024u instanceof SVG.C8496k0) {
            m32304X(z11, c8475b, (SVG.C8496k0) c8498l0M32024u);
        } else if (c8498l0M32024u instanceof SVG.C8504o0) {
            m32313e0(z11, c8475b, (SVG.C8504o0) c8498l0M32024u);
        } else if (c8498l0M32024u instanceof SVG.C8476b0) {
            m32292Q0(z11, (SVG.C8476b0) c8498l0M32024u);
        }
    }

    /* renamed from: z0 */
    public final void m32347z0(SVG.C8482d0 c8482d0, SVG.C8475b c8475b, SVG.C8475b c8475b2, PreserveAspectRatio preserveAspectRatio) {
        m32259y("Svg render", new Object[0]);
        if (c8475b.f26259c == 0.0f || c8475b.f26260d == 0.0f) {
            return;
        }
        if (preserveAspectRatio == null && (preserveAspectRatio = c8482d0.f26324o) == null) {
            preserveAspectRatio = PreserveAspectRatio.f26185e;
        }
        m32303W0(this.f26442d, c8482d0);
        if (m32260A()) {
            h hVar = this.f26442d;
            hVar.f26483f = c8475b;
            if (!hVar.f26478a.f26235v.booleanValue()) {
                SVG.C8475b c8475b3 = this.f26442d.f26483f;
                m32288O0(c8475b3.f26257a, c8475b3.f26258b, c8475b3.f26259c, c8475b3.f26260d);
            }
            m32332q(c8482d0, this.f26442d.f26483f);
            if (c8475b2 != null) {
                this.f26439a.concat(m32328o(this.f26442d.f26483f, c8475b2, preserveAspectRatio));
                this.f26442d.f26484g = c8482d0.f26336p;
            } else {
                Canvas canvas = this.f26439a;
                SVG.C8475b c8475b4 = this.f26442d.f26483f;
                canvas.translate(c8475b4.f26257a, c8475b4.f26258b);
            }
            boolean zM32325m0 = m32325m0();
            m32305X0();
            m32270F0(c8482d0, true);
            if (zM32325m0) {
                m32319j0(c8482d0);
            }
            m32300U0(c8482d0);
        }
    }

    /* renamed from: com.caverock.androidsvg.e$k */
    public class k extends j {

        /* renamed from: b */
        public float f26492b;

        public k() {
            super(C8542e.this, null);
            this.f26492b = 0.0f;
        }

        @Override // com.caverock.androidsvg.C8542e.j
        /* renamed from: b */
        public void mo32352b(String str) {
            this.f26492b += C8542e.this.f26442d.f26481d.measureText(str);
        }

        public /* synthetic */ k(C8542e c8542e, a aVar) {
            this();
        }
    }

    /* renamed from: com.caverock.androidsvg.e$h */
    public class h {

        /* renamed from: a */
        public SVG.Style f26478a;

        /* renamed from: b */
        public boolean f26479b;

        /* renamed from: c */
        public boolean f26480c;

        /* renamed from: d */
        public Paint f26481d;

        /* renamed from: e */
        public Paint f26482e;

        /* renamed from: f */
        public SVG.C8475b f26483f;

        /* renamed from: g */
        public SVG.C8475b f26484g;

        /* renamed from: h */
        public boolean f26485h;

        public h() {
            Paint paint = new Paint();
            this.f26481d = paint;
            paint.setFlags(193);
            this.f26481d.setHinting(0);
            this.f26481d.setStyle(Paint.Style.FILL);
            Paint paint2 = this.f26481d;
            Typeface typeface = Typeface.DEFAULT;
            paint2.setTypeface(typeface);
            Paint paint3 = new Paint();
            this.f26482e = paint3;
            paint3.setFlags(193);
            this.f26482e.setHinting(0);
            this.f26482e.setStyle(Paint.Style.STROKE);
            this.f26482e.setTypeface(typeface);
            this.f26478a = SVG.Style.m32030a();
        }

        public h(h hVar) {
            this.f26479b = hVar.f26479b;
            this.f26480c = hVar.f26480c;
            this.f26481d = new Paint(hVar.f26481d);
            this.f26482e = new Paint(hVar.f26482e);
            SVG.C8475b c8475b = hVar.f26483f;
            if (c8475b != null) {
                this.f26483f = new SVG.C8475b(c8475b);
            }
            SVG.C8475b c8475b2 = hVar.f26484g;
            if (c8475b2 != null) {
                this.f26484g = new SVG.C8475b(c8475b2);
            }
            this.f26485h = hVar.f26485h;
            try {
                this.f26478a = (SVG.Style) hVar.f26478a.clone();
            } catch (CloneNotSupportedException e11) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e11);
                this.f26478a = SVG.Style.m32030a();
            }
        }
    }
}
