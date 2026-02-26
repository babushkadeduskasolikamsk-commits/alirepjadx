package j20;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.C11065a;
import com.google.android.material.tabs.TabLayout;
import l10.AbstractC18834a;

/* renamed from: j20.b */
/* loaded from: classes5.dex */
public class C17387b extends C11065a {
    @Override // com.google.android.material.tabs.C11065a
    /* renamed from: d */
    public void mo39977d(TabLayout tabLayout, View view, View view2, float f11, Drawable drawable) {
        if (f11 >= 0.5f) {
            view = view2;
        }
        RectF rectFM39974a = C11065a.m39974a(tabLayout, view);
        float fM60535b = f11 < 0.5f ? AbstractC18834a.m60535b(1.0f, 0.0f, 0.0f, 0.5f, f11) : AbstractC18834a.m60535b(0.0f, 1.0f, 0.5f, 1.0f, f11);
        drawable.setBounds((int) rectFM39974a.left, drawable.getBounds().top, (int) rectFM39974a.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (fM60535b * 255.0f));
    }
}
