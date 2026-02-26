package l10;

import android.util.Property;
import android.view.ViewGroup;
import k10.AbstractC17639g;

/* renamed from: l10.d */
/* loaded from: classes5.dex */
public class C18837d extends Property {

    /* renamed from: a */
    public static final Property f54919a = new C18837d("childrenAlpha");

    public C18837d(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(ViewGroup viewGroup) {
        Float f11 = (Float) viewGroup.getTag(AbstractC17639g.f51045G);
        return f11 != null ? f11 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(ViewGroup viewGroup, Float f11) {
        float fFloatValue = f11.floatValue();
        viewGroup.setTag(AbstractC17639g.f51045G, f11);
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            viewGroup.getChildAt(i11).setAlpha(fFloatValue);
        }
    }
}
