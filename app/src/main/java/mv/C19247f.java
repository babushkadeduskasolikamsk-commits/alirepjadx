package mv;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.resource.bitmap.C8403f;
import java.security.MessageDigest;
import p197ev.InterfaceC14304h;
import tv.AbstractC21945k;

/* renamed from: mv.f */
/* loaded from: classes.dex */
public class C19247f implements InterfaceC14304h {

    /* renamed from: b */
    public final InterfaceC14304h f56341b;

    public C19247f(InterfaceC14304h interfaceC14304h) {
        this.f56341b = (InterfaceC14304h) AbstractC21945k.m70053d(interfaceC14304h);
    }

    @Override // p197ev.InterfaceC14304h
    /* renamed from: a */
    public InterfaceC8365s mo31700a(Context context, InterfaceC8365s interfaceC8365s, int i11, int i12) {
        C19244c c19244c = (C19244c) interfaceC8365s.get();
        InterfaceC8365s c8403f = new C8403f(c19244c.getFirstFrame(), ComponentCallbacks2C8299c.m31203c(context).m31217f());
        InterfaceC8365s interfaceC8365sMo31700a = this.f56341b.mo31700a(context, c8403f, i11, i12);
        if (!c8403f.equals(interfaceC8365sMo31700a)) {
            c8403f.mo31592l();
        }
        c19244c.m61750f(this.f56341b, (Bitmap) interfaceC8365sMo31700a.get());
        return interfaceC8365s;
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        if (obj instanceof C19247f) {
            return this.f56341b.equals(((C19247f) obj).f56341b);
        }
        return false;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return this.f56341b.hashCode();
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f56341b.updateDiskCacheKey(messageDigest);
    }
}
