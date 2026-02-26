package p450o6;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import kotlin.KotlinVersion;
import p669v6.AbstractC22416i;

/* renamed from: o6.a */
/* loaded from: classes3.dex */
public class C19577a extends Paint {
    public C19577a() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i11) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(AbstractC22416i.m71510c(i11, 0, KotlinVersion.MAX_COMPONENT_VALUE));
        } else {
            setColor((AbstractC22416i.m71510c(i11, 0, KotlinVersion.MAX_COMPONENT_VALUE) << 24) | (getColor() & 16777215));
        }
    }

    public C19577a(int i11) {
        super(i11);
    }

    public C19577a(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public C19577a(int i11, PorterDuff.Mode mode) {
        super(i11);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }
}
