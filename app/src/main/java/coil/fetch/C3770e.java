package coil.fetch;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.fetch.InterfaceC3773h;
import coil.request.C3799k;
import coil.util.AbstractC3826j;
import coil.util.C3828l;
import kotlin.coroutines.Continuation;

/* renamed from: coil.fetch.e */
/* loaded from: classes3.dex */
public final class C3770e implements InterfaceC3773h {

    /* renamed from: a */
    public final Drawable f12863a;

    /* renamed from: b */
    public final C3799k f12864b;

    /* renamed from: coil.fetch.e$a */
    public static final class a implements InterfaceC3773h.a {
        @Override // coil.fetch.InterfaceC3773h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC3773h mo16264a(Drawable drawable, C3799k c3799k, ImageLoader imageLoader) {
            return new C3770e(drawable, c3799k);
        }
    }

    public C3770e(Drawable drawable, C3799k c3799k) {
        this.f12863a = drawable;
        this.f12864b = c3799k;
    }

    @Override // coil.fetch.InterfaceC3773h
    /* renamed from: a */
    public Object mo16249a(Continuation continuation) {
        Drawable bitmapDrawable;
        boolean zM16549t = AbstractC3826j.m16549t(this.f12863a);
        if (zM16549t) {
            bitmapDrawable = new BitmapDrawable(this.f12864b.m16449g().getResources(), C3828l.f13118a.m16556a(this.f12863a, this.f12864b.m16448f(), this.f12864b.m16457o(), this.f12864b.m16456n(), this.f12864b.m16445c()));
        } else {
            bitmapDrawable = this.f12863a;
        }
        return new C3771f(bitmapDrawable, zM16549t, DataSource.MEMORY);
    }
}
