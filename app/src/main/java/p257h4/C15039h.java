package p257h4;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.RestrictTo;
import androidx.collection.C1377a;
import androidx.core.content.res.AbstractC1576a;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import kotlin.KotlinVersion;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p541r2.AbstractC20623i;
import p541r2.C20618d;
import p598s2.AbstractC21376e;
import p613t2.AbstractC21672a;

/* renamed from: h4.h */
/* loaded from: classes.dex */
public class C15039h extends AbstractC15038g {

    /* renamed from: k */
    public static final PorterDuff.Mode f44491k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public h f44492b;

    /* renamed from: c */
    public PorterDuffColorFilter f44493c;

    /* renamed from: d */
    public ColorFilter f44494d;

    /* renamed from: e */
    public boolean f44495e;

    /* renamed from: f */
    public boolean f44496f;

    /* renamed from: g */
    public Drawable.ConstantState f44497g;

    /* renamed from: h */
    public final float[] f44498h;

    /* renamed from: i */
    public final Matrix f44499i;

    /* renamed from: j */
    public final Rect f44500j;

    /* renamed from: h4.h$b */
    /* loaded from: classes3.dex */
    public static class b extends f {
        public b() {
        }

        /* renamed from: f */
        private void m52560f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f44527b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f44526a = AbstractC21376e.m68602d(string2);
            }
            this.f44528c = AbstractC20623i.m65991k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // p257h4.C15039h.f
        /* renamed from: c */
        public boolean mo52561c() {
            return true;
        }

        /* renamed from: e */
        public void m52562e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (AbstractC20623i.m65998r(xmlPullParser, "pathData")) {
                TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC15032a.f44462d);
                m52560f(typedArrayM65999s, xmlPullParser);
                typedArrayM65999s.recycle();
            }
        }

        public b(b bVar) {
            super(bVar);
        }
    }

    /* renamed from: h4.h$e */
    /* loaded from: classes3.dex */
    public static abstract class e {
        public e() {
        }

        /* renamed from: a */
        public boolean mo52563a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo52564b(int[] iArr) {
            return false;
        }
    }

    /* renamed from: h4.h$h */
    /* loaded from: classes3.dex */
    public static class h extends Drawable.ConstantState {

        /* renamed from: a */
        public int f44547a;

        /* renamed from: b */
        public g f44548b;

        /* renamed from: c */
        public ColorStateList f44549c;

        /* renamed from: d */
        public PorterDuff.Mode f44550d;

        /* renamed from: e */
        public boolean f44551e;

        /* renamed from: f */
        public Bitmap f44552f;

        /* renamed from: g */
        public ColorStateList f44553g;

        /* renamed from: h */
        public PorterDuff.Mode f44554h;

        /* renamed from: i */
        public int f44555i;

        /* renamed from: j */
        public boolean f44556j;

        /* renamed from: k */
        public boolean f44557k;

        /* renamed from: l */
        public Paint f44558l;

        public h(h hVar) {
            this.f44549c = null;
            this.f44550d = C15039h.f44491k;
            if (hVar != null) {
                this.f44547a = hVar.f44547a;
                g gVar = new g(hVar.f44548b);
                this.f44548b = gVar;
                if (hVar.f44548b.f44535e != null) {
                    gVar.f44535e = new Paint(hVar.f44548b.f44535e);
                }
                if (hVar.f44548b.f44534d != null) {
                    this.f44548b.f44534d = new Paint(hVar.f44548b.f44534d);
                }
                this.f44549c = hVar.f44549c;
                this.f44550d = hVar.f44550d;
                this.f44551e = hVar.f44551e;
            }
        }

        /* renamed from: a */
        public boolean m52580a(int i11, int i12) {
            return i11 == this.f44552f.getWidth() && i12 == this.f44552f.getHeight();
        }

        /* renamed from: b */
        public boolean m52581b() {
            return !this.f44557k && this.f44553g == this.f44549c && this.f44554h == this.f44550d && this.f44556j == this.f44551e && this.f44555i == this.f44548b.getRootAlpha();
        }

        /* renamed from: c */
        public void m52582c(int i11, int i12) {
            if (this.f44552f == null || !m52580a(i11, i12)) {
                this.f44552f = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
                this.f44557k = true;
            }
        }

        /* renamed from: d */
        public void m52583d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f44552f, (Rect) null, rect, m52584e(colorFilter));
        }

        /* renamed from: e */
        public Paint m52584e(ColorFilter colorFilter) {
            if (!m52585f() && colorFilter == null) {
                return null;
            }
            if (this.f44558l == null) {
                Paint paint = new Paint();
                this.f44558l = paint;
                paint.setFilterBitmap(true);
            }
            this.f44558l.setAlpha(this.f44548b.getRootAlpha());
            this.f44558l.setColorFilter(colorFilter);
            return this.f44558l;
        }

        /* renamed from: f */
        public boolean m52585f() {
            return this.f44548b.getRootAlpha() < 255;
        }

        /* renamed from: g */
        public boolean m52586g() {
            return this.f44548b.m52578f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f44547a;
        }

        /* renamed from: h */
        public boolean m52587h(int[] iArr) {
            boolean zM52579g = this.f44548b.m52579g(iArr);
            this.f44557k |= zM52579g;
            return zM52579g;
        }

        /* renamed from: i */
        public void m52588i() {
            this.f44553g = this.f44549c;
            this.f44554h = this.f44550d;
            this.f44555i = this.f44548b.getRootAlpha();
            this.f44556j = this.f44551e;
            this.f44557k = false;
        }

        /* renamed from: j */
        public void m52589j(int i11, int i12) {
            this.f44552f.eraseColor(0);
            this.f44548b.m52574b(new Canvas(this.f44552f), i11, i12, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C15039h(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C15039h(this);
        }

        public h() {
            this.f44549c = null;
            this.f44550d = C15039h.f44491k;
            this.f44548b = new g();
        }
    }

    public C15039h() {
        this.f44496f = true;
        this.f44498h = new float[9];
        this.f44499i = new Matrix();
        this.f44500j = new Rect();
        this.f44492b = new h();
    }

    /* renamed from: a */
    public static int m52551a(int i11, float f11) {
        return (i11 & 16777215) | (((int) (Color.alpha(i11) * f11)) << 24);
    }

    /* renamed from: b */
    public static C15039h m52552b(Resources resources, int i11, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C15039h c15039h = new C15039h();
            c15039h.f44490a = AbstractC1576a.m7004f(resources, i11, theme);
            c15039h.f44497g = new i(c15039h.f44490a.getConstantState());
            return c15039h;
        }
        try {
            XmlResourceParser xml = resources.getXml(i11);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return m52553c(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e11) {
            Log.e("VectorDrawableCompat", "parser error", e11);
            return null;
        } catch (XmlPullParserException e12) {
            Log.e("VectorDrawableCompat", "parser error", e12);
            return null;
        }
    }

    /* renamed from: c */
    public static C15039h m52553c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C15039h c15039h = new C15039h();
        c15039h.inflate(resources, xmlPullParser, attributeSet, theme);
        return c15039h;
    }

    /* renamed from: g */
    public static PorterDuff.Mode m52554g(int i11, PorterDuff.Mode mode) {
        if (i11 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i11 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i11 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i11) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f44490a;
        if (drawable == null) {
            return false;
        }
        AbstractC21672a.m69431b(drawable);
        return false;
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* renamed from: d */
    public Object m52555d(String str) {
        return this.f44492b.f44548b.f44546p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f44500j);
        if (this.f44500j.width() <= 0 || this.f44500j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f44494d;
        if (colorFilter == null) {
            colorFilter = this.f44493c;
        }
        canvas.getMatrix(this.f44499i);
        this.f44499i.getValues(this.f44498h);
        float fAbs = Math.abs(this.f44498h[0]);
        float fAbs2 = Math.abs(this.f44498h[4]);
        float fAbs3 = Math.abs(this.f44498h[1]);
        float fAbs4 = Math.abs(this.f44498h[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.f44500j.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.f44500j.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f44500j;
        canvas.translate(rect.left, rect.top);
        if (m52557f()) {
            canvas.translate(this.f44500j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f44500j.offsetTo(0, 0);
        this.f44492b.m52582c(iMin, iMin2);
        if (!this.f44496f) {
            this.f44492b.m52589j(iMin, iMin2);
        } else if (!this.f44492b.m52581b()) {
            this.f44492b.m52589j(iMin, iMin2);
            this.f44492b.m52588i();
        }
        this.f44492b.m52583d(canvas, colorFilter, this.f44500j);
        canvas.restoreToCount(iSave);
    }

    /* renamed from: e */
    public final void m52556e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f44492b;
        g gVar = hVar.f44548b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f44538h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z11 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.m52567g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f44514b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f44546p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f44547a = cVar.f44529d | hVar.f44547a;
                    z11 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.m52562e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f44514b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f44546p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f44547a = bVar.f44529d | hVar.f44547a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.m52569c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f44514b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f44546p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f44547a = dVar2.f44523k | hVar.f44547a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z11) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* renamed from: f */
    public final boolean m52557f() {
        return isAutoMirrored() && AbstractC21672a.m69435f(this) == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f44490a;
        return drawable != null ? AbstractC21672a.m69433d(drawable) : this.f44492b.f44548b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f44492b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f44490a;
        return drawable != null ? AbstractC21672a.m69434e(drawable) : this.f44494d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f44490a != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f44490a.getConstantState());
        }
        this.f44492b.f44547a = getChangingConfigurations();
        return this.f44492b;
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f44492b.f44548b.f44540j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f44492b.f44548b.f44539i;
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @RestrictTo
    public float getPixelSize() {
        g gVar;
        h hVar = this.f44492b;
        if (hVar == null || (gVar = hVar.f44548b) == null) {
            return 1.0f;
        }
        float f11 = gVar.f44539i;
        if (f11 == 0.0f) {
            return 1.0f;
        }
        float f12 = gVar.f44540j;
        if (f12 == 0.0f) {
            return 1.0f;
        }
        float f13 = gVar.f44542l;
        if (f13 == 0.0f) {
            return 1.0f;
        }
        float f14 = gVar.f44541k;
        if (f14 == 0.0f) {
            return 1.0f;
        }
        return Math.min(f14 / f11, f13 / f12);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* renamed from: h */
    public final void m52558h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f44492b;
        g gVar = hVar.f44548b;
        hVar.f44550d = m52554g(AbstractC20623i.m65991k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListM65987g = AbstractC20623i.m65987g(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListM65987g != null) {
            hVar.f44549c = colorStateListM65987g;
        }
        hVar.f44551e = AbstractC20623i.m65985e(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f44551e);
        gVar.f44541k = AbstractC20623i.m65990j(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f44541k);
        float fM65990j = AbstractC20623i.m65990j(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f44542l);
        gVar.f44542l = fM65990j;
        if (gVar.f44541k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fM65990j <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f44539i = typedArray.getDimension(3, gVar.f44539i);
        float dimension = typedArray.getDimension(2, gVar.f44540j);
        gVar.f44540j = dimension;
        if (gVar.f44539i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(AbstractC20623i.m65990j(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f44544n = string;
            gVar.f44546p.put(string, gVar);
        }
    }

    /* renamed from: i */
    public PorterDuffColorFilter m52559i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f44490a;
        return drawable != null ? AbstractC21672a.m69437h(drawable) : this.f44492b.f44551e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f44492b;
        if (hVar == null) {
            return false;
        }
        if (hVar.m52586g()) {
            return true;
        }
        ColorStateList colorStateList = this.f44492b.f44549c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f44495e && super.mutate() == this) {
            this.f44492b = new h(this.f44492b);
            this.f44495e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z11;
        PorterDuff.Mode mode;
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f44492b;
        ColorStateList colorStateList = hVar.f44549c;
        if (colorStateList == null || (mode = hVar.f44550d) == null) {
            z11 = false;
        } else {
            this.f44493c = m52559i(this.f44493c, colorStateList, mode);
            invalidateSelf();
            z11 = true;
        }
        if (!hVar.m52586g() || !hVar.m52587h(iArr)) {
            return z11;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j11) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j11);
        } else {
            super.scheduleSelf(runnable, j11);
        }
    }

    public void setAllowCaching(boolean z11) {
        this.f44496f = z11;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.setAlpha(i11);
        } else if (this.f44492b.f44548b.getRootAlpha() != i11) {
            this.f44492b.f44548b.setRootAlpha(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z11) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69439j(drawable, z11);
        } else {
            this.f44492b.f44551e = z11;
        }
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i11) {
        super.setChangingConfigurations(i11);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i11, PorterDuff.Mode mode) {
        super.setColorFilter(i11, mode);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z11) {
        super.setFilterBitmap(z11);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f11, float f12) {
        super.setHotspot(f11, f12);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i11, int i12, int i13, int i14) {
        super.setHotspotBounds(i11, i12, i13, i14);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i11) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69443n(drawable, i11);
        } else {
            setTintList(ColorStateList.valueOf(i11));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69444o(drawable, colorStateList);
            return;
        }
        h hVar = this.f44492b;
        if (hVar.f44549c != colorStateList) {
            hVar.f44549c = colorStateList;
            this.f44493c = m52559i(this.f44493c, colorStateList, hVar.f44550d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69445p(drawable, mode);
            return;
        }
        h hVar = this.f44492b;
        if (hVar.f44550d != mode) {
            hVar.f44550d = mode;
            this.f44493c = m52559i(this.f44493c, hVar.f44549c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.setVisible(z11, z12) : super.setVisible(z11, z12);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* renamed from: h4.h$i */
    /* loaded from: classes3.dex */
    public static class i extends Drawable.ConstantState {

        /* renamed from: a */
        public final Drawable.ConstantState f44559a;

        public i(Drawable.ConstantState constantState) {
            this.f44559a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f44559a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f44559a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C15039h c15039h = new C15039h();
            c15039h.f44490a = (VectorDrawable) this.f44559a.newDrawable();
            return c15039h;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C15039h c15039h = new C15039h();
            c15039h.f44490a = (VectorDrawable) this.f44559a.newDrawable(resources);
            return c15039h;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C15039h c15039h = new C15039h();
            c15039h.f44490a = (VectorDrawable) this.f44559a.newDrawable(resources, theme);
            return c15039h;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f44494d = colorFilter;
            invalidateSelf();
        }
    }

    /* renamed from: h4.h$f */
    /* loaded from: classes3.dex */
    public static abstract class f extends e {

        /* renamed from: a */
        public AbstractC21376e.b[] f44526a;

        /* renamed from: b */
        public String f44527b;

        /* renamed from: c */
        public int f44528c;

        /* renamed from: d */
        public int f44529d;

        public f() {
            super();
            this.f44526a = null;
            this.f44528c = 0;
        }

        /* renamed from: c */
        public boolean mo52561c() {
            return false;
        }

        /* renamed from: d */
        public void m52572d(Path path) {
            path.reset();
            AbstractC21376e.b[] bVarArr = this.f44526a;
            if (bVarArr != null) {
                AbstractC21376e.b.m68612e(bVarArr, path);
            }
        }

        public AbstractC21376e.b[] getPathData() {
            return this.f44526a;
        }

        public String getPathName() {
            return this.f44527b;
        }

        public void setPathData(AbstractC21376e.b[] bVarArr) {
            if (AbstractC21376e.m68600b(this.f44526a, bVarArr)) {
                AbstractC21376e.m68608j(this.f44526a, bVarArr);
            } else {
                this.f44526a = AbstractC21376e.m68604f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f44526a = null;
            this.f44528c = 0;
            this.f44527b = fVar.f44527b;
            this.f44529d = fVar.f44529d;
            this.f44526a = AbstractC21376e.m68604f(fVar.f44526a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69436g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f44492b;
        hVar.f44548b = new g();
        TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC15032a.f44459a);
        m52558h(typedArrayM65999s, xmlPullParser, theme);
        typedArrayM65999s.recycle();
        hVar.f44547a = getChangingConfigurations();
        hVar.f44557k = true;
        m52556e(resources, xmlPullParser, attributeSet, theme);
        this.f44493c = m52559i(this.f44493c, hVar.f44549c, hVar.f44550d);
    }

    public C15039h(h hVar) {
        this.f44496f = true;
        this.f44498h = new float[9];
        this.f44499i = new Matrix();
        this.f44500j = new Rect();
        this.f44492b = hVar;
        this.f44493c = m52559i(this.f44493c, hVar.f44549c, hVar.f44550d);
    }

    /* renamed from: h4.h$c */
    /* loaded from: classes3.dex */
    public static class c extends f {

        /* renamed from: e */
        public int[] f44501e;

        /* renamed from: f */
        public C20618d f44502f;

        /* renamed from: g */
        public float f44503g;

        /* renamed from: h */
        public C20618d f44504h;

        /* renamed from: i */
        public float f44505i;

        /* renamed from: j */
        public float f44506j;

        /* renamed from: k */
        public float f44507k;

        /* renamed from: l */
        public float f44508l;

        /* renamed from: m */
        public float f44509m;

        /* renamed from: n */
        public Paint.Cap f44510n;

        /* renamed from: o */
        public Paint.Join f44511o;

        /* renamed from: p */
        public float f44512p;

        public c() {
            this.f44503g = 0.0f;
            this.f44505i = 1.0f;
            this.f44506j = 1.0f;
            this.f44507k = 0.0f;
            this.f44508l = 1.0f;
            this.f44509m = 0.0f;
            this.f44510n = Paint.Cap.BUTT;
            this.f44511o = Paint.Join.MITER;
            this.f44512p = 4.0f;
        }

        @Override // p257h4.C15039h.e
        /* renamed from: a */
        public boolean mo52563a() {
            return this.f44504h.m65970i() || this.f44502f.m65970i();
        }

        @Override // p257h4.C15039h.e
        /* renamed from: b */
        public boolean mo52564b(int[] iArr) {
            return this.f44502f.m65971j(iArr) | this.f44504h.m65971j(iArr);
        }

        /* renamed from: e */
        public final Paint.Cap m52565e(int i11, Paint.Cap cap) {
            return i11 != 0 ? i11 != 1 ? i11 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        /* renamed from: f */
        public final Paint.Join m52566f(int i11, Paint.Join join) {
            return i11 != 0 ? i11 != 1 ? i11 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        /* renamed from: g */
        public void m52567g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC15032a.f44461c);
            m52568h(typedArrayM65999s, xmlPullParser, theme);
            typedArrayM65999s.recycle();
        }

        public float getFillAlpha() {
            return this.f44506j;
        }

        @ColorInt
        public int getFillColor() {
            return this.f44504h.m65967e();
        }

        public float getStrokeAlpha() {
            return this.f44505i;
        }

        @ColorInt
        public int getStrokeColor() {
            return this.f44502f.m65967e();
        }

        public float getStrokeWidth() {
            return this.f44503g;
        }

        public float getTrimPathEnd() {
            return this.f44508l;
        }

        public float getTrimPathOffset() {
            return this.f44509m;
        }

        public float getTrimPathStart() {
            return this.f44507k;
        }

        /* renamed from: h */
        public final void m52568h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f44501e = null;
            if (AbstractC20623i.m65998r(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f44527b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f44526a = AbstractC21376e.m68602d(string2);
                }
                this.f44504h = AbstractC20623i.m65989i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f44506j = AbstractC20623i.m65990j(typedArray, xmlPullParser, "fillAlpha", 12, this.f44506j);
                this.f44510n = m52565e(AbstractC20623i.m65991k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f44510n);
                this.f44511o = m52566f(AbstractC20623i.m65991k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f44511o);
                this.f44512p = AbstractC20623i.m65990j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f44512p);
                this.f44502f = AbstractC20623i.m65989i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f44505i = AbstractC20623i.m65990j(typedArray, xmlPullParser, "strokeAlpha", 11, this.f44505i);
                this.f44503g = AbstractC20623i.m65990j(typedArray, xmlPullParser, "strokeWidth", 4, this.f44503g);
                this.f44508l = AbstractC20623i.m65990j(typedArray, xmlPullParser, "trimPathEnd", 6, this.f44508l);
                this.f44509m = AbstractC20623i.m65990j(typedArray, xmlPullParser, "trimPathOffset", 7, this.f44509m);
                this.f44507k = AbstractC20623i.m65990j(typedArray, xmlPullParser, "trimPathStart", 5, this.f44507k);
                this.f44528c = AbstractC20623i.m65991k(typedArray, xmlPullParser, "fillType", 13, this.f44528c);
            }
        }

        public void setFillAlpha(float f11) {
            this.f44506j = f11;
        }

        public void setFillColor(int i11) {
            this.f44504h.m65972k(i11);
        }

        public void setStrokeAlpha(float f11) {
            this.f44505i = f11;
        }

        public void setStrokeColor(int i11) {
            this.f44502f.m65972k(i11);
        }

        public void setStrokeWidth(float f11) {
            this.f44503g = f11;
        }

        public void setTrimPathEnd(float f11) {
            this.f44508l = f11;
        }

        public void setTrimPathOffset(float f11) {
            this.f44509m = f11;
        }

        public void setTrimPathStart(float f11) {
            this.f44507k = f11;
        }

        public c(c cVar) {
            super(cVar);
            this.f44503g = 0.0f;
            this.f44505i = 1.0f;
            this.f44506j = 1.0f;
            this.f44507k = 0.0f;
            this.f44508l = 1.0f;
            this.f44509m = 0.0f;
            this.f44510n = Paint.Cap.BUTT;
            this.f44511o = Paint.Join.MITER;
            this.f44512p = 4.0f;
            this.f44501e = cVar.f44501e;
            this.f44502f = cVar.f44502f;
            this.f44503g = cVar.f44503g;
            this.f44505i = cVar.f44505i;
            this.f44504h = cVar.f44504h;
            this.f44528c = cVar.f44528c;
            this.f44506j = cVar.f44506j;
            this.f44507k = cVar.f44507k;
            this.f44508l = cVar.f44508l;
            this.f44509m = cVar.f44509m;
            this.f44510n = cVar.f44510n;
            this.f44511o = cVar.f44511o;
            this.f44512p = cVar.f44512p;
        }
    }

    /* renamed from: h4.h$g */
    /* loaded from: classes3.dex */
    public static class g {

        /* renamed from: q */
        public static final Matrix f44530q = new Matrix();

        /* renamed from: a */
        public final Path f44531a;

        /* renamed from: b */
        public final Path f44532b;

        /* renamed from: c */
        public final Matrix f44533c;

        /* renamed from: d */
        public Paint f44534d;

        /* renamed from: e */
        public Paint f44535e;

        /* renamed from: f */
        public PathMeasure f44536f;

        /* renamed from: g */
        public int f44537g;

        /* renamed from: h */
        public final d f44538h;

        /* renamed from: i */
        public float f44539i;

        /* renamed from: j */
        public float f44540j;

        /* renamed from: k */
        public float f44541k;

        /* renamed from: l */
        public float f44542l;

        /* renamed from: m */
        public int f44543m;

        /* renamed from: n */
        public String f44544n;

        /* renamed from: o */
        public Boolean f44545o;

        /* renamed from: p */
        public final C1377a f44546p;

        public g() {
            this.f44533c = new Matrix();
            this.f44539i = 0.0f;
            this.f44540j = 0.0f;
            this.f44541k = 0.0f;
            this.f44542l = 0.0f;
            this.f44543m = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f44544n = null;
            this.f44545o = null;
            this.f44546p = new C1377a();
            this.f44538h = new d();
            this.f44531a = new Path();
            this.f44532b = new Path();
        }

        /* renamed from: a */
        public static float m52573a(float f11, float f12, float f13, float f14) {
            return (f11 * f14) - (f12 * f13);
        }

        /* renamed from: b */
        public void m52574b(Canvas canvas, int i11, int i12, ColorFilter colorFilter) {
            m52575c(this.f44538h, f44530q, canvas, i11, i12, colorFilter);
        }

        /* renamed from: c */
        public final void m52575c(d dVar, Matrix matrix, Canvas canvas, int i11, int i12, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f44513a.set(matrix);
            dVar2.f44513a.preConcat(dVar2.f44522j);
            canvas.save();
            int i13 = 0;
            while (i13 < dVar2.f44514b.size()) {
                e eVar = (e) dVar2.f44514b.get(i13);
                if (eVar instanceof d) {
                    m52575c((d) eVar, dVar2.f44513a, canvas, i11, i12, colorFilter);
                } else if (eVar instanceof f) {
                    m52576d(dVar2, (f) eVar, canvas, i11, i12, colorFilter);
                }
                i13++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        /* renamed from: d */
        public final void m52576d(d dVar, f fVar, Canvas canvas, int i11, int i12, ColorFilter colorFilter) {
            float f11 = i11 / this.f44541k;
            float f12 = i12 / this.f44542l;
            float fMin = Math.min(f11, f12);
            Matrix matrix = dVar.f44513a;
            this.f44533c.set(matrix);
            this.f44533c.postScale(f11, f12);
            float fM52577e = m52577e(matrix);
            if (fM52577e == 0.0f) {
                return;
            }
            fVar.m52572d(this.f44531a);
            Path path = this.f44531a;
            this.f44532b.reset();
            if (fVar.mo52561c()) {
                this.f44532b.setFillType(fVar.f44528c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f44532b.addPath(path, this.f44533c);
                canvas.clipPath(this.f44532b);
                return;
            }
            c cVar = (c) fVar;
            float f13 = cVar.f44507k;
            if (f13 != 0.0f || cVar.f44508l != 1.0f) {
                float f14 = cVar.f44509m;
                float f15 = (f13 + f14) % 1.0f;
                float f16 = (cVar.f44508l + f14) % 1.0f;
                if (this.f44536f == null) {
                    this.f44536f = new PathMeasure();
                }
                this.f44536f.setPath(this.f44531a, false);
                float length = this.f44536f.getLength();
                float f17 = f15 * length;
                float f18 = f16 * length;
                path.reset();
                if (f17 > f18) {
                    this.f44536f.getSegment(f17, length, path, true);
                    this.f44536f.getSegment(0.0f, f18, path, true);
                } else {
                    this.f44536f.getSegment(f17, f18, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f44532b.addPath(path, this.f44533c);
            if (cVar.f44504h.m65973l()) {
                C20618d c20618d = cVar.f44504h;
                if (this.f44535e == null) {
                    Paint paint = new Paint(1);
                    this.f44535e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f44535e;
                if (c20618d.m65969h()) {
                    Shader shaderM65968f = c20618d.m65968f();
                    shaderM65968f.setLocalMatrix(this.f44533c);
                    paint2.setShader(shaderM65968f);
                    paint2.setAlpha(Math.round(cVar.f44506j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
                    paint2.setColor(C15039h.m52551a(c20618d.m65967e(), cVar.f44506j));
                }
                paint2.setColorFilter(colorFilter);
                this.f44532b.setFillType(cVar.f44528c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f44532b, paint2);
            }
            if (cVar.f44502f.m65973l()) {
                C20618d c20618d2 = cVar.f44502f;
                if (this.f44534d == null) {
                    Paint paint3 = new Paint(1);
                    this.f44534d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f44534d;
                Paint.Join join = cVar.f44511o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f44510n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f44512p);
                if (c20618d2.m65969h()) {
                    Shader shaderM65968f2 = c20618d2.m65968f();
                    shaderM65968f2.setLocalMatrix(this.f44533c);
                    paint4.setShader(shaderM65968f2);
                    paint4.setAlpha(Math.round(cVar.f44505i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
                    paint4.setColor(C15039h.m52551a(c20618d2.m65967e(), cVar.f44505i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f44503g * fMin * fM52577e);
                canvas.drawPath(this.f44532b, paint4);
            }
        }

        /* renamed from: e */
        public final float m52577e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fM52573a = m52573a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fM52573a) / fMax;
            }
            return 0.0f;
        }

        /* renamed from: f */
        public boolean m52578f() {
            if (this.f44545o == null) {
                this.f44545o = Boolean.valueOf(this.f44538h.mo52563a());
            }
            return this.f44545o.booleanValue();
        }

        /* renamed from: g */
        public boolean m52579g(int[] iArr) {
            return this.f44538h.mo52564b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f44543m;
        }

        public void setAlpha(float f11) {
            setRootAlpha((int) (f11 * 255.0f));
        }

        public void setRootAlpha(int i11) {
            this.f44543m = i11;
        }

        public g(g gVar) {
            this.f44533c = new Matrix();
            this.f44539i = 0.0f;
            this.f44540j = 0.0f;
            this.f44541k = 0.0f;
            this.f44542l = 0.0f;
            this.f44543m = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f44544n = null;
            this.f44545o = null;
            C1377a c1377a = new C1377a();
            this.f44546p = c1377a;
            this.f44538h = new d(gVar.f44538h, c1377a);
            this.f44531a = new Path(gVar.f44531a);
            this.f44532b = new Path(gVar.f44532b);
            this.f44539i = gVar.f44539i;
            this.f44540j = gVar.f44540j;
            this.f44541k = gVar.f44541k;
            this.f44542l = gVar.f44542l;
            this.f44537g = gVar.f44537g;
            this.f44543m = gVar.f44543m;
            this.f44544n = gVar.f44544n;
            String str = gVar.f44544n;
            if (str != null) {
                c1377a.put(str, this);
            }
            this.f44545o = gVar.f44545o;
        }
    }

    /* renamed from: h4.h$d */
    /* loaded from: classes3.dex */
    public static class d extends e {

        /* renamed from: a */
        public final Matrix f44513a;

        /* renamed from: b */
        public final ArrayList f44514b;

        /* renamed from: c */
        public float f44515c;

        /* renamed from: d */
        public float f44516d;

        /* renamed from: e */
        public float f44517e;

        /* renamed from: f */
        public float f44518f;

        /* renamed from: g */
        public float f44519g;

        /* renamed from: h */
        public float f44520h;

        /* renamed from: i */
        public float f44521i;

        /* renamed from: j */
        public final Matrix f44522j;

        /* renamed from: k */
        public int f44523k;

        /* renamed from: l */
        public int[] f44524l;

        /* renamed from: m */
        public String f44525m;

        public d(d dVar, C1377a c1377a) {
            f bVar;
            super();
            this.f44513a = new Matrix();
            this.f44514b = new ArrayList();
            this.f44515c = 0.0f;
            this.f44516d = 0.0f;
            this.f44517e = 0.0f;
            this.f44518f = 1.0f;
            this.f44519g = 1.0f;
            this.f44520h = 0.0f;
            this.f44521i = 0.0f;
            Matrix matrix = new Matrix();
            this.f44522j = matrix;
            this.f44525m = null;
            this.f44515c = dVar.f44515c;
            this.f44516d = dVar.f44516d;
            this.f44517e = dVar.f44517e;
            this.f44518f = dVar.f44518f;
            this.f44519g = dVar.f44519g;
            this.f44520h = dVar.f44520h;
            this.f44521i = dVar.f44521i;
            this.f44524l = dVar.f44524l;
            String str = dVar.f44525m;
            this.f44525m = str;
            this.f44523k = dVar.f44523k;
            if (str != null) {
                c1377a.put(str, this);
            }
            matrix.set(dVar.f44522j);
            ArrayList arrayList = dVar.f44514b;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                Object obj = arrayList.get(i11);
                if (obj instanceof d) {
                    this.f44514b.add(new d((d) obj, c1377a));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f44514b.add(bVar);
                    Object obj2 = bVar.f44527b;
                    if (obj2 != null) {
                        c1377a.put(obj2, bVar);
                    }
                }
            }
        }

        @Override // p257h4.C15039h.e
        /* renamed from: a */
        public boolean mo52563a() {
            for (int i11 = 0; i11 < this.f44514b.size(); i11++) {
                if (((e) this.f44514b.get(i11)).mo52563a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // p257h4.C15039h.e
        /* renamed from: b */
        public boolean mo52564b(int[] iArr) {
            boolean zMo52564b = false;
            for (int i11 = 0; i11 < this.f44514b.size(); i11++) {
                zMo52564b |= ((e) this.f44514b.get(i11)).mo52564b(iArr);
            }
            return zMo52564b;
        }

        /* renamed from: c */
        public void m52569c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC15032a.f44460b);
            m52571e(typedArrayM65999s, xmlPullParser);
            typedArrayM65999s.recycle();
        }

        /* renamed from: d */
        public final void m52570d() {
            this.f44522j.reset();
            this.f44522j.postTranslate(-this.f44516d, -this.f44517e);
            this.f44522j.postScale(this.f44518f, this.f44519g);
            this.f44522j.postRotate(this.f44515c, 0.0f, 0.0f);
            this.f44522j.postTranslate(this.f44520h + this.f44516d, this.f44521i + this.f44517e);
        }

        /* renamed from: e */
        public final void m52571e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f44524l = null;
            this.f44515c = AbstractC20623i.m65990j(typedArray, xmlPullParser, "rotation", 5, this.f44515c);
            this.f44516d = typedArray.getFloat(1, this.f44516d);
            this.f44517e = typedArray.getFloat(2, this.f44517e);
            this.f44518f = AbstractC20623i.m65990j(typedArray, xmlPullParser, "scaleX", 3, this.f44518f);
            this.f44519g = AbstractC20623i.m65990j(typedArray, xmlPullParser, "scaleY", 4, this.f44519g);
            this.f44520h = AbstractC20623i.m65990j(typedArray, xmlPullParser, "translateX", 6, this.f44520h);
            this.f44521i = AbstractC20623i.m65990j(typedArray, xmlPullParser, "translateY", 7, this.f44521i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f44525m = string;
            }
            m52570d();
        }

        public String getGroupName() {
            return this.f44525m;
        }

        public Matrix getLocalMatrix() {
            return this.f44522j;
        }

        public float getPivotX() {
            return this.f44516d;
        }

        public float getPivotY() {
            return this.f44517e;
        }

        public float getRotation() {
            return this.f44515c;
        }

        public float getScaleX() {
            return this.f44518f;
        }

        public float getScaleY() {
            return this.f44519g;
        }

        public float getTranslateX() {
            return this.f44520h;
        }

        public float getTranslateY() {
            return this.f44521i;
        }

        public void setPivotX(float f11) {
            if (f11 != this.f44516d) {
                this.f44516d = f11;
                m52570d();
            }
        }

        public void setPivotY(float f11) {
            if (f11 != this.f44517e) {
                this.f44517e = f11;
                m52570d();
            }
        }

        public void setRotation(float f11) {
            if (f11 != this.f44515c) {
                this.f44515c = f11;
                m52570d();
            }
        }

        public void setScaleX(float f11) {
            if (f11 != this.f44518f) {
                this.f44518f = f11;
                m52570d();
            }
        }

        public void setScaleY(float f11) {
            if (f11 != this.f44519g) {
                this.f44519g = f11;
                m52570d();
            }
        }

        public void setTranslateX(float f11) {
            if (f11 != this.f44520h) {
                this.f44520h = f11;
                m52570d();
            }
        }

        public void setTranslateY(float f11) {
            if (f11 != this.f44521i) {
                this.f44521i = f11;
                m52570d();
            }
        }

        public d() {
            super();
            this.f44513a = new Matrix();
            this.f44514b = new ArrayList();
            this.f44515c = 0.0f;
            this.f44516d = 0.0f;
            this.f44517e = 0.0f;
            this.f44518f = 1.0f;
            this.f44519g = 1.0f;
            this.f44520h = 0.0f;
            this.f44521i = 0.0f;
            this.f44522j = new Matrix();
            this.f44525m = null;
        }
    }
}
