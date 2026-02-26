package p735x7;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.ComponentCallbacks2C8308j;
import com.bumptech.glide.manager.InterfaceC8433j;
import com.bumptech.glide.manager.InterfaceC8438o;
import com.bumptech.glide.request.C8448g;
import com.bumptech.glide.request.InterfaceC8447f;
import java.io.File;

/* renamed from: x7.f */
/* loaded from: classes.dex */
public class C22926f extends ComponentCallbacks2C8308j {
    public C22926f(ComponentCallbacks2C8299c componentCallbacks2C8299c, InterfaceC8433j interfaceC8433j, InterfaceC8438o interfaceC8438o, Context context) {
        super(componentCallbacks2C8299c, interfaceC8433j, interfaceC8438o, context);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C8308j
    /* renamed from: B */
    public void mo31310B(C8448g c8448g) {
        if (c8448g instanceof C22924d) {
            super.mo31310B(c8448g);
        } else {
            super.mo31310B(new C22924d().mo31301a(c8448g));
        }
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C8308j
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C22926f mo31314b(InterfaceC8447f interfaceC8447f) {
        return (C22926f) super.mo31314b(interfaceC8447f);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C8308j
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public C22925e mo31315c(Class cls) {
        return new C22925e(this.f25582a, this, cls, this.f25583b);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C8308j
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C22925e mo31316j() {
        return (C22925e) super.mo31316j();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C8308j
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public C22925e mo31317l() {
        return (C22925e) super.mo31317l();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C8308j
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public C22925e mo31324s(Bitmap bitmap) {
        return (C22925e) super.mo31324s(bitmap);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C8308j
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public C22925e mo31325t(Uri uri) {
        return (C22925e) super.mo31325t(uri);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C8308j
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public C22925e mo31326u(File file) {
        return (C22925e) super.mo31326u(file);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C8308j
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public C22925e mo31327v(Object obj) {
        return (C22925e) super.mo31327v(obj);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C8308j
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public C22925e mo31328w(String str) {
        return (C22925e) super.mo31328w(str);
    }
}
