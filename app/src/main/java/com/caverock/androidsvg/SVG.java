package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import com.caverock.androidsvg.CSSParser;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class SVG {

    /* renamed from: g */
    public static boolean f26194g = true;

    /* renamed from: a */
    public C8482d0 f26195a = null;

    /* renamed from: b */
    public String f26196b = "";

    /* renamed from: c */
    public String f26197c = "";

    /* renamed from: d */
    public float f26198d = 96.0f;

    /* renamed from: e */
    public CSSParser.C8469n f26199e = new CSSParser.C8469n();

    /* renamed from: f */
    public Map f26200f = new HashMap();

    public enum GradientSpread {
        pad,
        reflect,
        repeat
    }

    public static class Style implements Cloneable {

        /* renamed from: A */
        public Boolean f26201A;

        /* renamed from: B */
        public Boolean f26202B;

        /* renamed from: C */
        public AbstractC8500m0 f26203C;

        /* renamed from: D */
        public Float f26204D;

        /* renamed from: E */
        public String f26205E;

        /* renamed from: F */
        public FillRule f26206F;

        /* renamed from: G */
        public String f26207G;

        /* renamed from: H */
        public AbstractC8500m0 f26208H;

        /* renamed from: I */
        public Float f26209I;

        /* renamed from: J */
        public AbstractC8500m0 f26210J;

        /* renamed from: K */
        public Float f26211K;

        /* renamed from: L */
        public VectorEffect f26212L;

        /* renamed from: M */
        public RenderQuality f26213M;

        /* renamed from: a */
        public long f26214a = 0;

        /* renamed from: b */
        public AbstractC8500m0 f26215b;

        /* renamed from: c */
        public FillRule f26216c;

        /* renamed from: d */
        public Float f26217d;

        /* renamed from: e */
        public AbstractC8500m0 f26218e;

        /* renamed from: f */
        public Float f26219f;

        /* renamed from: g */
        public C8503o f26220g;

        /* renamed from: h */
        public LineCap f26221h;

        /* renamed from: i */
        public LineJoin f26222i;

        /* renamed from: j */
        public Float f26223j;

        /* renamed from: k */
        public C8503o[] f26224k;

        /* renamed from: l */
        public C8503o f26225l;

        /* renamed from: m */
        public Float f26226m;

        /* renamed from: n */
        public C8485f f26227n;

        /* renamed from: o */
        public List f26228o;

        /* renamed from: p */
        public C8503o f26229p;

        /* renamed from: q */
        public Integer f26230q;

        /* renamed from: r */
        public FontStyle f26231r;

        /* renamed from: s */
        public TextDecoration f26232s;

        /* renamed from: t */
        public TextDirection f26233t;

        /* renamed from: u */
        public TextAnchor f26234u;

        /* renamed from: v */
        public Boolean f26235v;

        /* renamed from: w */
        public C8478c f26236w;

        /* renamed from: x */
        public String f26237x;

        /* renamed from: y */
        public String f26238y;

        /* renamed from: z */
        public String f26239z;

        public enum FillRule {
            NonZero,
            EvenOdd
        }

        public enum FontStyle {
            Normal,
            Italic,
            Oblique
        }

        public enum LineCap {
            Butt,
            Round,
            Square
        }

        public enum LineJoin {
            Miter,
            Round,
            Bevel
        }

        public enum RenderQuality {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        public enum TextAnchor {
            Start,
            Middle,
            End
        }

        public enum TextDecoration {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        public enum TextDirection {
            LTR,
            RTL
        }

        public enum VectorEffect {
            None,
            NonScalingStroke
        }

        /* renamed from: a */
        public static Style m32030a() {
            Style style = new Style();
            style.f26214a = -1L;
            C8485f c8485f = C8485f.f26280b;
            style.f26215b = c8485f;
            FillRule fillRule = FillRule.NonZero;
            style.f26216c = fillRule;
            Float fValueOf = Float.valueOf(1.0f);
            style.f26217d = fValueOf;
            style.f26218e = null;
            style.f26219f = fValueOf;
            style.f26220g = new C8503o(1.0f);
            style.f26221h = LineCap.Butt;
            style.f26222i = LineJoin.Miter;
            style.f26223j = Float.valueOf(4.0f);
            style.f26224k = null;
            style.f26225l = new C8503o(0.0f);
            style.f26226m = fValueOf;
            style.f26227n = c8485f;
            style.f26228o = null;
            style.f26229p = new C8503o(12.0f, Unit.pt);
            style.f26230q = 400;
            style.f26231r = FontStyle.Normal;
            style.f26232s = TextDecoration.None;
            style.f26233t = TextDirection.LTR;
            style.f26234u = TextAnchor.Start;
            Boolean bool = Boolean.TRUE;
            style.f26235v = bool;
            style.f26236w = null;
            style.f26237x = null;
            style.f26238y = null;
            style.f26239z = null;
            style.f26201A = bool;
            style.f26202B = bool;
            style.f26203C = c8485f;
            style.f26204D = fValueOf;
            style.f26205E = null;
            style.f26206F = fillRule;
            style.f26207G = null;
            style.f26208H = null;
            style.f26209I = fValueOf;
            style.f26210J = null;
            style.f26211K = fValueOf;
            style.f26212L = VectorEffect.None;
            style.f26213M = RenderQuality.auto;
            return style;
        }

        /* renamed from: c */
        public void m32031c(boolean z11) {
            Float fValueOf = Float.valueOf(1.0f);
            Boolean bool = Boolean.TRUE;
            this.f26201A = bool;
            if (!z11) {
                bool = Boolean.FALSE;
            }
            this.f26235v = bool;
            this.f26236w = null;
            this.f26205E = null;
            this.f26226m = fValueOf;
            this.f26203C = C8485f.f26280b;
            this.f26204D = fValueOf;
            this.f26207G = null;
            this.f26208H = null;
            this.f26209I = fValueOf;
            this.f26210J = null;
            this.f26211K = fValueOf;
            this.f26212L = VectorEffect.None;
        }

        public Object clone() {
            Style style = (Style) super.clone();
            C8503o[] c8503oArr = this.f26224k;
            if (c8503oArr != null) {
                style.f26224k = (C8503o[]) c8503oArr.clone();
            }
            return style;
        }
    }

    public enum Unit {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    /* renamed from: com.caverock.androidsvg.SVG$a */
    public static /* synthetic */ class C8472a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26248a;

        static {
            int[] iArr = new int[Unit.values().length];
            f26248a = iArr;
            try {
                iArr[Unit.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26248a[Unit.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26248a[Unit.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26248a[Unit.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26248a[Unit.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26248a[Unit.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26248a[Unit.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26248a[Unit.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26248a[Unit.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$a0 */
    public static class C8473a0 extends AbstractC8495k {

        /* renamed from: o */
        public C8503o f26249o;

        /* renamed from: p */
        public C8503o f26250p;

        /* renamed from: q */
        public C8503o f26251q;

        /* renamed from: r */
        public C8503o f26252r;

        /* renamed from: s */
        public C8503o f26253s;

        /* renamed from: t */
        public C8503o f26254t;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "rect";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$a1 */
    public static class C8474a1 extends C8498l0 implements InterfaceC8518v0 {

        /* renamed from: c */
        public String f26255c;

        /* renamed from: d */
        public InterfaceC8526z0 f26256d;

        public C8474a1(String str) {
            this.f26255c = str;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8518v0
        /* renamed from: e */
        public InterfaceC8526z0 mo32033e() {
            return this.f26256d;
        }

        public String toString() {
            return "TextChild: '" + this.f26255c + "'";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$b0 */
    public static class C8476b0 extends AbstractC8494j0 implements InterfaceC8490h0 {
        @Override // com.caverock.androidsvg.SVG.InterfaceC8490h0
        /* renamed from: a */
        public List mo32039a() {
            return Collections.EMPTY_LIST;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8490h0
        /* renamed from: i */
        public void mo32040i(C8498l0 c8498l0) {
        }

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "solidColor";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$b1 */
    public static class C8477b1 extends C8497l {

        /* renamed from: p */
        public String f26261p;

        /* renamed from: q */
        public C8503o f26262q;

        /* renamed from: r */
        public C8503o f26263r;

        /* renamed from: s */
        public C8503o f26264s;

        /* renamed from: t */
        public C8503o f26265t;

        @Override // com.caverock.androidsvg.SVG.C8497l, com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "use";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$c */
    public static class C8478c {

        /* renamed from: a */
        public C8503o f26266a;

        /* renamed from: b */
        public C8503o f26267b;

        /* renamed from: c */
        public C8503o f26268c;

        /* renamed from: d */
        public C8503o f26269d;

        public C8478c(C8503o c8503o, C8503o c8503o2, C8503o c8503o3, C8503o c8503o4) {
            this.f26266a = c8503o;
            this.f26267b = c8503o2;
            this.f26268c = c8503o3;
            this.f26269d = c8503o4;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$c0 */
    public static class C8479c0 extends AbstractC8494j0 implements InterfaceC8490h0 {

        /* renamed from: h */
        public Float f26270h;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8490h0
        /* renamed from: a */
        public List mo32039a() {
            return Collections.EMPTY_LIST;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8490h0
        /* renamed from: i */
        public void mo32040i(C8498l0 c8498l0) {
        }

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return UCCore.EVENT_STOP;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$c1 */
    public static class C8480c1 extends AbstractC8506p0 implements InterfaceC8511s {
        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "view";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$d */
    public static class C8481d extends AbstractC8495k {

        /* renamed from: o */
        public C8503o f26271o;

        /* renamed from: p */
        public C8503o f26272p;

        /* renamed from: q */
        public C8503o f26273q;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "circle";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$d0 */
    public static class C8482d0 extends AbstractC8506p0 {

        /* renamed from: q */
        public C8503o f26274q;

        /* renamed from: r */
        public C8503o f26275r;

        /* renamed from: s */
        public C8503o f26276s;

        /* renamed from: t */
        public C8503o f26277t;

        /* renamed from: u */
        public String f26278u;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "svg";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$e */
    public static class C8483e extends C8497l implements InterfaceC8511s {

        /* renamed from: p */
        public Boolean f26279p;

        @Override // com.caverock.androidsvg.SVG.C8497l, com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "clipPath";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$e0 */
    public interface InterfaceC8484e0 {
        /* renamed from: b */
        Set mo32041b();

        /* renamed from: c */
        String mo32042c();

        /* renamed from: d */
        void mo32043d(Set set);

        /* renamed from: f */
        void mo32044f(Set set);

        /* renamed from: g */
        Set mo32045g();

        /* renamed from: h */
        void mo32046h(Set set);

        /* renamed from: j */
        void mo32047j(Set set);

        /* renamed from: k */
        void mo32048k(String str);

        /* renamed from: m */
        Set mo32049m();

        /* renamed from: n */
        Set mo32050n();
    }

    /* renamed from: com.caverock.androidsvg.SVG$f */
    public static class C8485f extends AbstractC8500m0 {

        /* renamed from: b */
        public static final C8485f f26280b = new C8485f(UCExtension.EXTEND_INPUT_TYPE_MASK);

        /* renamed from: c */
        public static final C8485f f26281c = new C8485f(0);

        /* renamed from: a */
        public int f26282a;

        public C8485f(int i11) {
            this.f26282a = i11;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.f26282a));
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$f0 */
    public static abstract class AbstractC8486f0 extends AbstractC8492i0 implements InterfaceC8490h0, InterfaceC8484e0 {

        /* renamed from: i */
        public List f26283i = new ArrayList();

        /* renamed from: j */
        public Set f26284j = null;

        /* renamed from: k */
        public String f26285k = null;

        /* renamed from: l */
        public Set f26286l = null;

        /* renamed from: m */
        public Set f26287m = null;

        /* renamed from: n */
        public Set f26288n = null;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8490h0
        /* renamed from: a */
        public List mo32039a() {
            return this.f26283i;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: b */
        public Set mo32041b() {
            return null;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: c */
        public String mo32042c() {
            return this.f26285k;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: d */
        public void mo32043d(Set set) {
            this.f26288n = set;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: f */
        public void mo32044f(Set set) {
            this.f26284j = set;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: g */
        public Set mo32045g() {
            return this.f26284j;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: h */
        public void mo32046h(Set set) {
            this.f26286l = set;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8490h0
        /* renamed from: i */
        public void mo32040i(C8498l0 c8498l0) {
            this.f26283i.add(c8498l0);
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: j */
        public void mo32047j(Set set) {
            this.f26287m = set;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: k */
        public void mo32048k(String str) {
            this.f26285k = str;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: m */
        public Set mo32049m() {
            return this.f26287m;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: n */
        public Set mo32050n() {
            return this.f26288n;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$g */
    public static class C8487g extends AbstractC8500m0 {

        /* renamed from: a */
        public static C8487g f26289a = new C8487g();

        /* renamed from: a */
        public static C8487g m32051a() {
            return f26289a;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$g0 */
    public static abstract class AbstractC8488g0 extends AbstractC8492i0 implements InterfaceC8484e0 {

        /* renamed from: i */
        public Set f26290i = null;

        /* renamed from: j */
        public String f26291j = null;

        /* renamed from: k */
        public Set f26292k = null;

        /* renamed from: l */
        public Set f26293l = null;

        /* renamed from: m */
        public Set f26294m = null;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: b */
        public Set mo32041b() {
            return this.f26292k;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: c */
        public String mo32042c() {
            return this.f26291j;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: d */
        public void mo32043d(Set set) {
            this.f26294m = set;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: f */
        public void mo32044f(Set set) {
            this.f26290i = set;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: g */
        public Set mo32045g() {
            return this.f26290i;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: h */
        public void mo32046h(Set set) {
            this.f26292k = set;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: j */
        public void mo32047j(Set set) {
            this.f26293l = set;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: k */
        public void mo32048k(String str) {
            this.f26291j = str;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: m */
        public Set mo32049m() {
            return this.f26293l;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8484e0
        /* renamed from: n */
        public Set mo32050n() {
            return this.f26294m;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$h */
    public static class C8489h extends C8497l implements InterfaceC8511s {
        @Override // com.caverock.androidsvg.SVG.C8497l, com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "defs";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$h0 */
    public interface InterfaceC8490h0 {
        /* renamed from: a */
        List mo32039a();

        /* renamed from: i */
        void mo32040i(C8498l0 c8498l0);
    }

    /* renamed from: com.caverock.androidsvg.SVG$i */
    public static class C8491i extends AbstractC8495k {

        /* renamed from: o */
        public C8503o f26295o;

        /* renamed from: p */
        public C8503o f26296p;

        /* renamed from: q */
        public C8503o f26297q;

        /* renamed from: r */
        public C8503o f26298r;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "ellipse";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$i0 */
    public static abstract class AbstractC8492i0 extends AbstractC8494j0 {

        /* renamed from: h */
        public C8475b f26299h = null;
    }

    /* renamed from: com.caverock.androidsvg.SVG$j */
    public static abstract class AbstractC8493j extends AbstractC8494j0 implements InterfaceC8490h0 {

        /* renamed from: h */
        public List f26300h = new ArrayList();

        /* renamed from: i */
        public Boolean f26301i;

        /* renamed from: j */
        public Matrix f26302j;

        /* renamed from: k */
        public GradientSpread f26303k;

        /* renamed from: l */
        public String f26304l;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8490h0
        /* renamed from: a */
        public List mo32039a() {
            return this.f26300h;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8490h0
        /* renamed from: i */
        public void mo32040i(C8498l0 c8498l0) throws SVGParseException {
            if (c8498l0 instanceof C8479c0) {
                this.f26300h.add(c8498l0);
                return;
            }
            throw new SVGParseException("Gradient elements cannot contain " + c8498l0 + " elements.");
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$j0 */
    public static abstract class AbstractC8494j0 extends C8498l0 {

        /* renamed from: c */
        public String f26305c = null;

        /* renamed from: d */
        public Boolean f26306d = null;

        /* renamed from: e */
        public Style f26307e = null;

        /* renamed from: f */
        public Style f26308f = null;

        /* renamed from: g */
        public List f26309g = null;

        public String toString() {
            return mo32032o();
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$k */
    public static abstract class AbstractC8495k extends AbstractC8488g0 implements InterfaceC8499m {

        /* renamed from: n */
        public Matrix f26310n;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8499m
        /* renamed from: l */
        public void mo32052l(Matrix matrix) {
            this.f26310n = matrix;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$k0 */
    public static class C8496k0 extends AbstractC8493j {

        /* renamed from: m */
        public C8503o f26311m;

        /* renamed from: n */
        public C8503o f26312n;

        /* renamed from: o */
        public C8503o f26313o;

        /* renamed from: p */
        public C8503o f26314p;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "linearGradient";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$l */
    public static class C8497l extends AbstractC8486f0 implements InterfaceC8499m {

        /* renamed from: o */
        public Matrix f26315o;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8499m
        /* renamed from: l */
        public void mo32052l(Matrix matrix) {
            this.f26315o = matrix;
        }

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "group";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$l0 */
    public static class C8498l0 {

        /* renamed from: a */
        public SVG f26316a;

        /* renamed from: b */
        public InterfaceC8490h0 f26317b;

        /* renamed from: o */
        public abstract String mo32032o();
    }

    /* renamed from: com.caverock.androidsvg.SVG$m */
    public interface InterfaceC8499m {
        /* renamed from: l */
        void mo32052l(Matrix matrix);
    }

    /* renamed from: com.caverock.androidsvg.SVG$m0 */
    public static abstract class AbstractC8500m0 implements Cloneable {
    }

    /* renamed from: com.caverock.androidsvg.SVG$n */
    public static class C8501n extends AbstractC8502n0 implements InterfaceC8499m {

        /* renamed from: p */
        public String f26318p;

        /* renamed from: q */
        public C8503o f26319q;

        /* renamed from: r */
        public C8503o f26320r;

        /* renamed from: s */
        public C8503o f26321s;

        /* renamed from: t */
        public C8503o f26322t;

        /* renamed from: u */
        public Matrix f26323u;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8499m
        /* renamed from: l */
        public void mo32052l(Matrix matrix) {
            this.f26323u = matrix;
        }

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "image";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$n0 */
    public static abstract class AbstractC8502n0 extends AbstractC8486f0 {

        /* renamed from: o */
        public PreserveAspectRatio f26324o = null;
    }

    /* renamed from: com.caverock.androidsvg.SVG$o0 */
    public static class C8504o0 extends AbstractC8493j {

        /* renamed from: m */
        public C8503o f26327m;

        /* renamed from: n */
        public C8503o f26328n;

        /* renamed from: o */
        public C8503o f26329o;

        /* renamed from: p */
        public C8503o f26330p;

        /* renamed from: q */
        public C8503o f26331q;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "radialGradient";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$p */
    public static class C8505p extends AbstractC8495k {

        /* renamed from: o */
        public C8503o f26332o;

        /* renamed from: p */
        public C8503o f26333p;

        /* renamed from: q */
        public C8503o f26334q;

        /* renamed from: r */
        public C8503o f26335r;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "line";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$p0 */
    public static abstract class AbstractC8506p0 extends AbstractC8502n0 {

        /* renamed from: p */
        public C8475b f26336p;
    }

    /* renamed from: com.caverock.androidsvg.SVG$q */
    public static class C8507q extends AbstractC8506p0 implements InterfaceC8511s {

        /* renamed from: q */
        public boolean f26337q;

        /* renamed from: r */
        public C8503o f26338r;

        /* renamed from: s */
        public C8503o f26339s;

        /* renamed from: t */
        public C8503o f26340t;

        /* renamed from: u */
        public C8503o f26341u;

        /* renamed from: v */
        public Float f26342v;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "marker";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$q0 */
    public static class C8508q0 extends C8497l {
        @Override // com.caverock.androidsvg.SVG.C8497l, com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return UCCore.LEGACY_EVENT_SWITCH;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$r */
    public static class C8509r extends AbstractC8486f0 implements InterfaceC8511s {

        /* renamed from: o */
        public Boolean f26343o;

        /* renamed from: p */
        public Boolean f26344p;

        /* renamed from: q */
        public C8503o f26345q;

        /* renamed from: r */
        public C8503o f26346r;

        /* renamed from: s */
        public C8503o f26347s;

        /* renamed from: t */
        public C8503o f26348t;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "mask";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$r0 */
    public static class C8510r0 extends AbstractC8506p0 implements InterfaceC8511s {
        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "symbol";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$s */
    public interface InterfaceC8511s {
    }

    /* renamed from: com.caverock.androidsvg.SVG$s0 */
    public static class C8512s0 extends AbstractC8520w0 implements InterfaceC8518v0 {

        /* renamed from: o */
        public String f26349o;

        /* renamed from: p */
        public InterfaceC8526z0 f26350p;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8518v0
        /* renamed from: e */
        public InterfaceC8526z0 mo32033e() {
            return this.f26350p;
        }

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "tref";
        }

        /* renamed from: p */
        public void m32061p(InterfaceC8526z0 interfaceC8526z0) {
            this.f26350p = interfaceC8526z0;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$t */
    public static class C8513t extends AbstractC8500m0 {

        /* renamed from: a */
        public String f26351a;

        /* renamed from: b */
        public AbstractC8500m0 f26352b;

        public C8513t(String str, AbstractC8500m0 abstractC8500m0) {
            this.f26351a = str;
            this.f26352b = abstractC8500m0;
        }

        public String toString() {
            return this.f26351a + " " + this.f26352b;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$t0 */
    public static class C8514t0 extends AbstractC8524y0 implements InterfaceC8518v0 {

        /* renamed from: s */
        public InterfaceC8526z0 f26353s;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8518v0
        /* renamed from: e */
        public InterfaceC8526z0 mo32033e() {
            return this.f26353s;
        }

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "tspan";
        }

        /* renamed from: p */
        public void m32062p(InterfaceC8526z0 interfaceC8526z0) {
            this.f26353s = interfaceC8526z0;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$u */
    public static class C8515u extends AbstractC8495k {

        /* renamed from: o */
        public C8517v f26354o;

        /* renamed from: p */
        public Float f26355p;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "path";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$u0 */
    public static class C8516u0 extends AbstractC8524y0 implements InterfaceC8526z0, InterfaceC8499m {

        /* renamed from: s */
        public Matrix f26356s;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8499m
        /* renamed from: l */
        public void mo32052l(Matrix matrix) {
            this.f26356s = matrix;
        }

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "text";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$v */
    public static class C8517v implements InterfaceC8519w {

        /* renamed from: b */
        public int f26358b = 0;

        /* renamed from: d */
        public int f26360d = 0;

        /* renamed from: a */
        public byte[] f26357a = new byte[8];

        /* renamed from: c */
        public float[] f26359c = new float[16];

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: a */
        public void mo32063a(float f11, float f12, float f13, float f14) {
            m32068f((byte) 3);
            m32069g(4);
            float[] fArr = this.f26359c;
            int i11 = this.f26360d;
            int i12 = i11 + 1;
            this.f26360d = i12;
            fArr[i11] = f11;
            int i13 = i11 + 2;
            this.f26360d = i13;
            fArr[i12] = f12;
            int i14 = i11 + 3;
            this.f26360d = i14;
            fArr[i13] = f13;
            this.f26360d = i11 + 4;
            fArr[i14] = f14;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: b */
        public void mo32064b(float f11, float f12) {
            m32068f((byte) 0);
            m32069g(2);
            float[] fArr = this.f26359c;
            int i11 = this.f26360d;
            int i12 = i11 + 1;
            this.f26360d = i12;
            fArr[i11] = f11;
            this.f26360d = i11 + 2;
            fArr[i12] = f12;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: c */
        public void mo32065c(float f11, float f12, float f13, float f14, float f15, float f16) {
            m32068f((byte) 2);
            m32069g(6);
            float[] fArr = this.f26359c;
            int i11 = this.f26360d;
            int i12 = i11 + 1;
            this.f26360d = i12;
            fArr[i11] = f11;
            int i13 = i11 + 2;
            this.f26360d = i13;
            fArr[i12] = f12;
            int i14 = i11 + 3;
            this.f26360d = i14;
            fArr[i13] = f13;
            int i15 = i11 + 4;
            this.f26360d = i15;
            fArr[i14] = f14;
            int i16 = i11 + 5;
            this.f26360d = i16;
            fArr[i15] = f15;
            this.f26360d = i11 + 6;
            fArr[i16] = f16;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        public void close() {
            m32068f((byte) 8);
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: d */
        public void mo32066d(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15) {
            m32068f((byte) ((z11 ? 2 : 0) | 4 | (z12 ? 1 : 0)));
            m32069g(5);
            float[] fArr = this.f26359c;
            int i11 = this.f26360d;
            int i12 = i11 + 1;
            this.f26360d = i12;
            fArr[i11] = f11;
            int i13 = i11 + 2;
            this.f26360d = i13;
            fArr[i12] = f12;
            int i14 = i11 + 3;
            this.f26360d = i14;
            fArr[i13] = f13;
            int i15 = i11 + 4;
            this.f26360d = i15;
            fArr[i14] = f14;
            this.f26360d = i11 + 5;
            fArr[i15] = f15;
        }

        @Override // com.caverock.androidsvg.SVG.InterfaceC8519w
        /* renamed from: e */
        public void mo32067e(float f11, float f12) {
            m32068f((byte) 1);
            m32069g(2);
            float[] fArr = this.f26359c;
            int i11 = this.f26360d;
            int i12 = i11 + 1;
            this.f26360d = i12;
            fArr[i11] = f11;
            this.f26360d = i11 + 2;
            fArr[i12] = f12;
        }

        /* renamed from: f */
        public final void m32068f(byte b11) {
            int i11 = this.f26358b;
            byte[] bArr = this.f26357a;
            if (i11 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f26357a = bArr2;
            }
            byte[] bArr3 = this.f26357a;
            int i12 = this.f26358b;
            this.f26358b = i12 + 1;
            bArr3[i12] = b11;
        }

        /* renamed from: g */
        public final void m32069g(int i11) {
            float[] fArr = this.f26359c;
            if (fArr.length < this.f26360d + i11) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f26359c = fArr2;
            }
        }

        /* renamed from: h */
        public void m32070h(InterfaceC8519w interfaceC8519w) {
            int i11 = 0;
            for (int i12 = 0; i12 < this.f26358b; i12++) {
                byte b11 = this.f26357a[i12];
                if (b11 == 0) {
                    float[] fArr = this.f26359c;
                    int i13 = i11 + 1;
                    float f11 = fArr[i11];
                    i11 += 2;
                    interfaceC8519w.mo32064b(f11, fArr[i13]);
                } else if (b11 == 1) {
                    float[] fArr2 = this.f26359c;
                    int i14 = i11 + 1;
                    float f12 = fArr2[i11];
                    i11 += 2;
                    interfaceC8519w.mo32067e(f12, fArr2[i14]);
                } else if (b11 == 2) {
                    float[] fArr3 = this.f26359c;
                    interfaceC8519w.mo32065c(fArr3[i11], fArr3[i11 + 1], fArr3[i11 + 2], fArr3[i11 + 3], fArr3[i11 + 4], fArr3[i11 + 5]);
                    i11 += 6;
                } else if (b11 == 3) {
                    float[] fArr4 = this.f26359c;
                    float f13 = fArr4[i11];
                    float f14 = fArr4[i11 + 1];
                    int i15 = i11 + 3;
                    float f15 = fArr4[i11 + 2];
                    i11 += 4;
                    interfaceC8519w.mo32063a(f13, f14, f15, fArr4[i15]);
                } else if (b11 != 8) {
                    boolean z11 = (b11 & 2) != 0;
                    boolean z12 = (b11 & 1) != 0;
                    float[] fArr5 = this.f26359c;
                    interfaceC8519w.mo32066d(fArr5[i11], fArr5[i11 + 1], fArr5[i11 + 2], z11, z12, fArr5[i11 + 3], fArr5[i11 + 4]);
                    i11 += 5;
                } else {
                    interfaceC8519w.close();
                }
            }
        }

        /* renamed from: i */
        public boolean m32071i() {
            return this.f26358b == 0;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$v0 */
    public interface InterfaceC8518v0 {
        /* renamed from: e */
        InterfaceC8526z0 mo32033e();
    }

    /* renamed from: com.caverock.androidsvg.SVG$w */
    public interface InterfaceC8519w {
        /* renamed from: a */
        void mo32063a(float f11, float f12, float f13, float f14);

        /* renamed from: b */
        void mo32064b(float f11, float f12);

        /* renamed from: c */
        void mo32065c(float f11, float f12, float f13, float f14, float f15, float f16);

        void close();

        /* renamed from: d */
        void mo32066d(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15);

        /* renamed from: e */
        void mo32067e(float f11, float f12);
    }

    /* renamed from: com.caverock.androidsvg.SVG$w0 */
    public static abstract class AbstractC8520w0 extends AbstractC8486f0 {
        @Override // com.caverock.androidsvg.SVG.AbstractC8486f0, com.caverock.androidsvg.SVG.InterfaceC8490h0
        /* renamed from: i */
        public void mo32040i(C8498l0 c8498l0) throws SVGParseException {
            if (c8498l0 instanceof InterfaceC8518v0) {
                this.f26283i.add(c8498l0);
                return;
            }
            throw new SVGParseException("Text content elements cannot contain " + c8498l0 + " elements.");
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$x */
    public static class C8521x extends AbstractC8506p0 implements InterfaceC8511s {

        /* renamed from: q */
        public Boolean f26361q;

        /* renamed from: r */
        public Boolean f26362r;

        /* renamed from: s */
        public Matrix f26363s;

        /* renamed from: t */
        public C8503o f26364t;

        /* renamed from: u */
        public C8503o f26365u;

        /* renamed from: v */
        public C8503o f26366v;

        /* renamed from: w */
        public C8503o f26367w;

        /* renamed from: x */
        public String f26368x;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "pattern";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$x0 */
    public static class C8522x0 extends AbstractC8520w0 implements InterfaceC8518v0 {

        /* renamed from: o */
        public String f26369o;

        /* renamed from: p */
        public C8503o f26370p;

        /* renamed from: q */
        public InterfaceC8526z0 f26371q;

        @Override // com.caverock.androidsvg.SVG.InterfaceC8518v0
        /* renamed from: e */
        public InterfaceC8526z0 mo32033e() {
            return this.f26371q;
        }

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "textPath";
        }

        /* renamed from: p */
        public void m32072p(InterfaceC8526z0 interfaceC8526z0) {
            this.f26371q = interfaceC8526z0;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$y */
    public static class C8523y extends AbstractC8495k {

        /* renamed from: o */
        public float[] f26372o;

        @Override // com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "polyline";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$y0 */
    public static abstract class AbstractC8524y0 extends AbstractC8520w0 {

        /* renamed from: o */
        public List f26373o;

        /* renamed from: p */
        public List f26374p;

        /* renamed from: q */
        public List f26375q;

        /* renamed from: r */
        public List f26376r;
    }

    /* renamed from: com.caverock.androidsvg.SVG$z */
    public static class C8525z extends C8523y {
        @Override // com.caverock.androidsvg.SVG.C8523y, com.caverock.androidsvg.SVG.C8498l0
        /* renamed from: o */
        public String mo32032o() {
            return "polygon";
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$z0 */
    public interface InterfaceC8526z0 {
    }

    /* renamed from: k */
    public static AbstractC8543f m32003k() {
        return null;
    }

    /* renamed from: l */
    public static SVG m32004l(InputStream inputStream) {
        return new SVGParser().m32198z(inputStream, f26194g);
    }

    /* renamed from: m */
    public static SVG m32005m(Context context, int i11) {
        return m32006n(context.getResources(), i11);
    }

    /* renamed from: n */
    public static SVG m32006n(Resources resources, int i11) throws Resources.NotFoundException, IOException {
        SVGParser sVGParser = new SVGParser();
        InputStream inputStreamOpenRawResource = resources.openRawResource(i11);
        try {
            return sVGParser.m32198z(inputStreamOpenRawResource, f26194g);
        } finally {
            try {
                inputStreamOpenRawResource.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: o */
    public static SVG m32007o(String str) {
        return new SVGParser().m32198z(new ByteArrayInputStream(str.getBytes()), f26194g);
    }

    /* renamed from: A */
    public void m32008A(String str) {
        this.f26196b = str;
    }

    /* renamed from: a */
    public void m32009a(CSSParser.C8469n c8469n) {
        this.f26199e.m31987b(c8469n);
    }

    /* renamed from: b */
    public void m32010b() {
        this.f26199e.m31990e(CSSParser.Source.RenderOptions);
    }

    /* renamed from: c */
    public final String m32011c(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", "").replace("\\A", "\n");
    }

    /* renamed from: d */
    public List m32012d() {
        return this.f26199e.m31988c();
    }

    /* renamed from: e */
    public final C8475b m32013e(float f11) {
        Unit unit;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        float fM32054c;
        Unit unit5;
        C8482d0 c8482d0 = this.f26195a;
        C8503o c8503o = c8482d0.f26276s;
        C8503o c8503o2 = c8482d0.f26277t;
        if (c8503o == null || c8503o.m32060l() || (unit = c8503o.f26326b) == (unit2 = Unit.percent) || unit == (unit3 = Unit.em) || unit == (unit4 = Unit.ex)) {
            return new C8475b(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fM32054c2 = c8503o.m32054c(f11);
        if (c8503o2 == null) {
            C8475b c8475b = this.f26195a.f26336p;
            fM32054c = c8475b != null ? (c8475b.f26260d * fM32054c2) / c8475b.f26259c : fM32054c2;
        } else {
            if (c8503o2.m32060l() || (unit5 = c8503o2.f26326b) == unit2 || unit5 == unit3 || unit5 == unit4) {
                return new C8475b(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fM32054c = c8503o2.m32054c(f11);
        }
        return new C8475b(0.0f, 0.0f, fM32054c2, fM32054c);
    }

    /* renamed from: f */
    public float m32014f() {
        if (this.f26195a != null) {
            return m32013e(this.f26198d).f26260d;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* renamed from: g */
    public RectF m32015g() {
        C8482d0 c8482d0 = this.f26195a;
        if (c8482d0 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        C8475b c8475b = c8482d0.f26336p;
        if (c8475b == null) {
            return null;
        }
        return c8475b.m32037d();
    }

    /* renamed from: h */
    public float m32016h() {
        if (this.f26195a != null) {
            return m32013e(this.f26198d).f26259c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final AbstractC8494j0 m32017i(InterfaceC8490h0 interfaceC8490h0, String str) {
        AbstractC8494j0 abstractC8494j0M32017i;
        AbstractC8494j0 abstractC8494j0 = (AbstractC8494j0) interfaceC8490h0;
        if (str.equals(abstractC8494j0.f26305c)) {
            return abstractC8494j0;
        }
        for (Object obj : interfaceC8490h0.mo32039a()) {
            if (obj instanceof AbstractC8494j0) {
                AbstractC8494j0 abstractC8494j02 = (AbstractC8494j0) obj;
                if (str.equals(abstractC8494j02.f26305c)) {
                    return abstractC8494j02;
                }
                if ((obj instanceof InterfaceC8490h0) && (abstractC8494j0M32017i = m32017i((InterfaceC8490h0) obj, str)) != null) {
                    return abstractC8494j0M32017i;
                }
            }
        }
        return null;
    }

    /* renamed from: j */
    public AbstractC8494j0 m32018j(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f26195a.f26305c)) {
            return this.f26195a;
        }
        if (this.f26200f.containsKey(str)) {
            return (AbstractC8494j0) this.f26200f.get(str);
        }
        AbstractC8494j0 abstractC8494j0M32017i = m32017i(this.f26195a, str);
        this.f26200f.put(str, abstractC8494j0M32017i);
        return abstractC8494j0M32017i;
    }

    /* renamed from: p */
    public C8482d0 m32019p() {
        return this.f26195a;
    }

    /* renamed from: q */
    public boolean m32020q() {
        return !this.f26199e.m31989d();
    }

    /* renamed from: r */
    public void m32021r(Canvas canvas, C8541d c8541d) {
        if (c8541d == null) {
            c8541d = new C8541d();
        }
        if (!c8541d.m32242g()) {
            c8541d.m32243h(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new C8542e(canvas, this.f26198d).m32272G0(this, c8541d);
    }

    /* renamed from: s */
    public Picture m32022s(int i11, int i12, C8541d c8541d) {
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i11, i12);
        if (c8541d == null || c8541d.f26437f == null) {
            c8541d = c8541d == null ? new C8541d() : new C8541d(c8541d);
            c8541d.m32243h(0.0f, 0.0f, i11, i12);
        }
        new C8542e(canvasBeginRecording, this.f26198d).m32272G0(this, c8541d);
        picture.endRecording();
        return picture;
    }

    /* renamed from: t */
    public Picture m32023t(C8541d c8541d) {
        C8503o c8503o;
        C8475b c8475b = (c8541d == null || !c8541d.m32241f()) ? this.f26195a.f26336p : c8541d.f26435d;
        if (c8541d != null && c8541d.m32242g()) {
            return m32022s((int) Math.ceil(c8541d.f26437f.m32035b()), (int) Math.ceil(c8541d.f26437f.m32036c()), c8541d);
        }
        C8482d0 c8482d0 = this.f26195a;
        C8503o c8503o2 = c8482d0.f26276s;
        if (c8503o2 != null) {
            Unit unit = c8503o2.f26326b;
            Unit unit2 = Unit.percent;
            if (unit != unit2 && (c8503o = c8482d0.f26277t) != null && c8503o.f26326b != unit2) {
                return m32022s((int) Math.ceil(c8503o2.m32054c(this.f26198d)), (int) Math.ceil(this.f26195a.f26277t.m32054c(this.f26198d)), c8541d);
            }
        }
        if (c8503o2 != null && c8475b != null) {
            return m32022s((int) Math.ceil(c8503o2.m32054c(this.f26198d)), (int) Math.ceil((c8475b.f26260d * r1) / c8475b.f26259c), c8541d);
        }
        C8503o c8503o3 = c8482d0.f26277t;
        if (c8503o3 == null || c8475b == null) {
            return m32022s(512, 512, c8541d);
        }
        return m32022s((int) Math.ceil((c8475b.f26259c * r1) / c8475b.f26260d), (int) Math.ceil(c8503o3.m32054c(this.f26198d)), c8541d);
    }

    /* renamed from: u */
    public C8498l0 m32024u(String str) {
        if (str == null) {
            return null;
        }
        String strM32011c = m32011c(str);
        if (strM32011c.length() <= 1 || !strM32011c.startsWith("#")) {
            return null;
        }
        return m32018j(strM32011c.substring(1));
    }

    /* renamed from: v */
    public void m32025v(String str) {
        this.f26197c = str;
    }

    /* renamed from: w */
    public void m32026w(String str) {
        C8482d0 c8482d0 = this.f26195a;
        if (c8482d0 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        c8482d0.f26277t = SVGParser.m32117o0(str);
    }

    /* renamed from: x */
    public void m32027x(float f11, float f12, float f13, float f14) {
        C8482d0 c8482d0 = this.f26195a;
        if (c8482d0 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        c8482d0.f26336p = new C8475b(f11, f12, f13, f14);
    }

    /* renamed from: y */
    public void m32028y(String str) {
        C8482d0 c8482d0 = this.f26195a;
        if (c8482d0 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        c8482d0.f26276s = SVGParser.m32117o0(str);
    }

    /* renamed from: z */
    public void m32029z(C8482d0 c8482d0) {
        this.f26195a = c8482d0;
    }

    /* renamed from: com.caverock.androidsvg.SVG$o */
    public static class C8503o implements Cloneable {

        /* renamed from: a */
        public float f26325a;

        /* renamed from: b */
        public Unit f26326b;

        public C8503o(float f11, Unit unit) {
            this.f26325a = f11;
            this.f26326b = unit;
        }

        /* renamed from: a */
        public float m32053a() {
            return this.f26325a;
        }

        /* renamed from: c */
        public float m32054c(float f11) {
            int i11 = C8472a.f26248a[this.f26326b.ordinal()];
            if (i11 == 1) {
                return this.f26325a;
            }
            switch (i11) {
                case 4:
                    return this.f26325a * f11;
                case 5:
                    return (this.f26325a * f11) / 2.54f;
                case 6:
                    return (this.f26325a * f11) / 25.4f;
                case 7:
                    return (this.f26325a * f11) / 72.0f;
                case 8:
                    return (this.f26325a * f11) / 6.0f;
                default:
                    return this.f26325a;
            }
        }

        /* renamed from: d */
        public float m32055d(C8542e c8542e) {
            if (this.f26326b != Unit.percent) {
                return m32057f(c8542e);
            }
            C8475b c8475bM32295S = c8542e.m32295S();
            if (c8475bM32295S == null) {
                return this.f26325a;
            }
            float f11 = c8475bM32295S.f26259c;
            if (f11 == c8475bM32295S.f26260d) {
                return (this.f26325a * f11) / 100.0f;
            }
            return (this.f26325a * ((float) (Math.sqrt((f11 * f11) + (r7 * r7)) / 1.414213562373095d))) / 100.0f;
        }

        /* renamed from: e */
        public float m32056e(C8542e c8542e, float f11) {
            return this.f26326b == Unit.percent ? (this.f26325a * f11) / 100.0f : m32057f(c8542e);
        }

        /* renamed from: f */
        public float m32057f(C8542e c8542e) {
            switch (C8472a.f26248a[this.f26326b.ordinal()]) {
                case 9:
                    C8475b c8475bM32295S = c8542e.m32295S();
                    if (c8475bM32295S != null) {
                        break;
                    } else {
                        break;
                    }
            }
            return this.f26325a;
        }

        /* renamed from: h */
        public float m32058h(C8542e c8542e) {
            if (this.f26326b != Unit.percent) {
                return m32057f(c8542e);
            }
            C8475b c8475bM32295S = c8542e.m32295S();
            return c8475bM32295S == null ? this.f26325a : (this.f26325a * c8475bM32295S.f26260d) / 100.0f;
        }

        /* renamed from: j */
        public boolean m32059j() {
            return this.f26325a < 0.0f;
        }

        /* renamed from: l */
        public boolean m32060l() {
            return this.f26325a == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f26325a) + this.f26326b;
        }

        public C8503o(float f11) {
            this.f26325a = f11;
            this.f26326b = Unit.px;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVG$b */
    public static class C8475b {

        /* renamed from: a */
        public float f26257a;

        /* renamed from: b */
        public float f26258b;

        /* renamed from: c */
        public float f26259c;

        /* renamed from: d */
        public float f26260d;

        public C8475b(float f11, float f12, float f13, float f14) {
            this.f26257a = f11;
            this.f26258b = f12;
            this.f26259c = f13;
            this.f26260d = f14;
        }

        /* renamed from: a */
        public static C8475b m32034a(float f11, float f12, float f13, float f14) {
            return new C8475b(f11, f12, f13 - f11, f14 - f12);
        }

        /* renamed from: b */
        public float m32035b() {
            return this.f26257a + this.f26259c;
        }

        /* renamed from: c */
        public float m32036c() {
            return this.f26258b + this.f26260d;
        }

        /* renamed from: d */
        public RectF m32037d() {
            return new RectF(this.f26257a, this.f26258b, m32035b(), m32036c());
        }

        /* renamed from: e */
        public void m32038e(C8475b c8475b) {
            float f11 = c8475b.f26257a;
            if (f11 < this.f26257a) {
                this.f26257a = f11;
            }
            float f12 = c8475b.f26258b;
            if (f12 < this.f26258b) {
                this.f26258b = f12;
            }
            if (c8475b.m32035b() > m32035b()) {
                this.f26259c = c8475b.m32035b() - this.f26257a;
            }
            if (c8475b.m32036c() > m32036c()) {
                this.f26260d = c8475b.m32036c() - this.f26258b;
            }
        }

        public String toString() {
            return "[" + this.f26257a + " " + this.f26258b + " " + this.f26259c + " " + this.f26260d + "]";
        }

        public C8475b(C8475b c8475b) {
            this.f26257a = c8475b.f26257a;
            this.f26258b = c8475b.f26258b;
            this.f26259c = c8475b.f26259c;
            this.f26260d = c8475b.f26260d;
        }
    }
}
