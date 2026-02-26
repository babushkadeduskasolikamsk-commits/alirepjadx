package v10;

import android.graphics.drawable.Drawable;
import p419n0.AbstractC19265c;

/* renamed from: v10.d */
/* loaded from: classes5.dex */
public class C22330d extends AbstractC19265c {

    /* renamed from: b */
    public final int f66374b;

    /* renamed from: c */
    public final int f66375c;

    public C22330d(Drawable drawable, int i11, int i12) {
        super(drawable);
        this.f66374b = i11;
        this.f66375c = i12;
    }

    @Override // p419n0.AbstractC19265c, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f66375c;
    }

    @Override // p419n0.AbstractC19265c, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f66374b;
    }
}
