package j20;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.C11065a;
import com.google.android.material.tabs.TabLayout;
import l10.AbstractC18834a;

/* renamed from: j20.a */
/* loaded from: classes5.dex */
public class C17386a extends C11065a {
    /* renamed from: e */
    public static float m56587e(float f11) {
        return (float) (1.0d - Math.cos((f11 * 3.141592653589793d) / 2.0d));
    }

    /* renamed from: f */
    public static float m56588f(float f11) {
        return (float) Math.sin((f11 * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.C11065a
    /* renamed from: d */
    public void mo39977d(TabLayout tabLayout, View view, View view2, float f11, Drawable drawable) {
        float fM56588f;
        float fM56587e;
        RectF rectFM39974a = C11065a.m39974a(tabLayout, view);
        RectF rectFM39974a2 = C11065a.m39974a(tabLayout, view2);
        if (rectFM39974a.left < rectFM39974a2.left) {
            fM56588f = m56587e(f11);
            fM56587e = m56588f(f11);
        } else {
            fM56588f = m56588f(f11);
            fM56587e = m56587e(f11);
        }
        drawable.setBounds(AbstractC18834a.m60536c((int) rectFM39974a.left, (int) rectFM39974a2.left, fM56588f), drawable.getBounds().top, AbstractC18834a.m60536c((int) rectFM39974a.right, (int) rectFM39974a2.right, fM56587e), drawable.getBounds().bottom);
    }
}
