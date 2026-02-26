package coil.fetch;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.fetch.InterfaceC3773h;
import coil.request.C3799k;
import kotlin.coroutines.Continuation;

/* renamed from: coil.fetch.b */
/* loaded from: classes3.dex */
public final class C3767b implements InterfaceC3773h {

    /* renamed from: a */
    public final Bitmap f12857a;

    /* renamed from: b */
    public final C3799k f12858b;

    /* renamed from: coil.fetch.b$a */
    public static final class a implements InterfaceC3773h.a {
        @Override // coil.fetch.InterfaceC3773h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC3773h mo16264a(Bitmap bitmap, C3799k c3799k, ImageLoader imageLoader) {
            return new C3767b(bitmap, c3799k);
        }
    }

    public C3767b(Bitmap bitmap, C3799k c3799k) {
        this.f12857a = bitmap;
        this.f12858b = c3799k;
    }

    @Override // coil.fetch.InterfaceC3773h
    /* renamed from: a */
    public Object mo16249a(Continuation continuation) {
        return new C3771f(new BitmapDrawable(this.f12858b.m16449g().getResources(), this.f12857a), false, DataSource.MEMORY);
    }
}
