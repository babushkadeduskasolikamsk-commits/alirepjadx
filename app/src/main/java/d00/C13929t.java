package d00;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import n00.AbstractC19276j;
import p613t2.AbstractC21672a;
import p798yz.AbstractC23279a;
import p798yz.AbstractC23280b;
import p798yz.AbstractC23281c;

/* renamed from: d00.t */
/* loaded from: classes5.dex */
public final class C13929t extends Button {
    public C13929t(Context context, AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    /* renamed from: b */
    public static final int m49364b(int i11, int i12, int i13, int i14) {
        if (i11 == 0) {
            return i12;
        }
        if (i11 == 1) {
            return i13;
        }
        if (i11 == 2) {
            return i14;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 22);
        sb2.append("Unknown color scheme: ");
        sb2.append(i11);
        throw new IllegalStateException(sb2.toString());
    }

    /* renamed from: a */
    public final void m49365a(Resources resources, int i11, int i12) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i13 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i13);
        setMinWidth(i13);
        int i14 = AbstractC23280b.f69287b;
        int i15 = AbstractC23280b.f69288c;
        int iM49364b = m49364b(i12, i14, i15, i15);
        int i16 = AbstractC23280b.f69289d;
        int i17 = AbstractC23280b.f69290e;
        int iM49364b2 = m49364b(i12, i16, i17, i17);
        if (i11 == 0 || i11 == 1) {
            iM49364b = iM49364b2;
        } else if (i11 != 2) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 21);
            sb2.append("Unknown button size: ");
            sb2.append(i11);
            throw new IllegalStateException(sb2.toString());
        }
        Drawable drawableM69447r = AbstractC21672a.m69447r(resources.getDrawable(iM49364b));
        AbstractC21672a.m69444o(drawableM69447r, resources.getColorStateList(AbstractC23279a.f69285c));
        AbstractC21672a.m69445p(drawableM69447r, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(drawableM69447r);
        int i18 = AbstractC23279a.f69283a;
        int i19 = AbstractC23279a.f69284b;
        setTextColor((ColorStateList) AbstractC13910m.m49335l(resources.getColorStateList(m49364b(i12, i18, i19, i19))));
        if (i11 == 0) {
            setText(resources.getString(AbstractC23281c.f69306p));
        } else if (i11 == 1) {
            setText(resources.getString(AbstractC23281c.f69307q));
        } else {
            if (i11 != 2) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 21);
                sb3.append("Unknown button size: ");
                sb3.append(i11);
                throw new IllegalStateException(sb3.toString());
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (AbstractC19276j.m61921c(getContext())) {
            setGravity(19);
        }
    }
}
