package p375kv;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.InterfaceC8361o;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import mv.C19244c;
import tv.AbstractC21945k;

/* renamed from: kv.e */
/* loaded from: classes4.dex */
public abstract class AbstractC18786e implements InterfaceC8365s, InterfaceC8361o {

    /* renamed from: a */
    public final Drawable f54418a;

    public AbstractC18786e(Drawable drawable) {
        this.f54418a = (Drawable) AbstractC21945k.m70053d(drawable);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8361o
    /* renamed from: a */
    public void mo31593a() {
        Drawable drawable = this.f54418a;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof C19244c) {
            ((C19244c) drawable).getFirstFrame().prepareToDraw();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f54418a.getConstantState();
        return constantState == null ? this.f54418a : constantState.newDrawable();
    }
}
