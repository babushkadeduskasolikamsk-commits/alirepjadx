package p602s6;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.airbnb.lottie.AbstractC3967a;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.MutablePair;
import java.util.HashMap;
import java.util.Map;
import p669v6.AbstractC22411d;

/* renamed from: s6.a */
/* loaded from: classes3.dex */
public class C21445a {

    /* renamed from: d */
    public final AssetManager f63485d;

    /* renamed from: e */
    public AbstractC3967a f63486e;

    /* renamed from: a */
    public final MutablePair f63482a = new MutablePair();

    /* renamed from: b */
    public final Map f63483b = new HashMap();

    /* renamed from: c */
    public final Map f63484c = new HashMap();

    /* renamed from: f */
    public String f63487f = ".ttf";

    public C21445a(Drawable.Callback callback, AbstractC3967a abstractC3967a) {
        this.f63486e = abstractC3967a;
        if (callback instanceof View) {
            this.f63485d = ((View) callback).getContext().getAssets();
        } else {
            AbstractC22411d.m71478c("LottieDrawable must be inside of a view for images to work.");
            this.f63485d = null;
        }
    }

    /* renamed from: a */
    public final Typeface m68871a(Font font) {
        Typeface typefaceCreateFromAsset;
        String family = font.getFamily();
        Typeface typeface = (Typeface) this.f63484c.get(family);
        if (typeface != null) {
            return typeface;
        }
        String style = font.getStyle();
        String name = font.getName();
        AbstractC3967a abstractC3967a = this.f63486e;
        if (abstractC3967a != null) {
            typefaceCreateFromAsset = abstractC3967a.mo16668b(family, style, name);
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = this.f63486e.m16667a(family);
            }
        } else {
            typefaceCreateFromAsset = null;
        }
        AbstractC3967a abstractC3967a2 = this.f63486e;
        if (abstractC3967a2 != null && typefaceCreateFromAsset == null) {
            String strM16670d = abstractC3967a2.m16670d(family, style, name);
            if (strM16670d == null) {
                strM16670d = this.f63486e.m16669c(family);
            }
            if (strM16670d != null) {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.f63485d, strM16670d);
            }
        }
        if (font.getTypeface() != null) {
            return font.getTypeface();
        }
        if (typefaceCreateFromAsset == null) {
            typefaceCreateFromAsset = Typeface.createFromAsset(this.f63485d, "fonts/" + family + this.f63487f);
        }
        this.f63484c.put(family, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    /* renamed from: b */
    public Typeface m68872b(Font font) {
        this.f63482a.set(font.getFamily(), font.getStyle());
        Typeface typeface = (Typeface) this.f63483b.get(this.f63482a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM68875e = m68875e(m68871a(font), font.getStyle());
        this.f63483b.put(this.f63482a, typefaceM68875e);
        return typefaceM68875e;
    }

    /* renamed from: c */
    public void m68873c(String str) {
        this.f63487f = str;
    }

    /* renamed from: d */
    public void m68874d(AbstractC3967a abstractC3967a) {
        this.f63486e = abstractC3967a;
    }

    /* renamed from: e */
    public final Typeface m68875e(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i11 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i11 ? typeface : Typeface.create(typeface, i11);
    }
}
