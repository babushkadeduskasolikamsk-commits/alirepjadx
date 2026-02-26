package p602s6;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.C3984i0;
import com.airbnb.lottie.InterfaceC3969b;
import java.io.IOException;
import java.util.Map;
import p669v6.AbstractC22411d;
import p669v6.AbstractC22418k;

/* renamed from: s6.b */
/* loaded from: classes3.dex */
public class C21446b {

    /* renamed from: d */
    public static final Object f63488d = new Object();

    /* renamed from: a */
    public final Context f63489a;

    /* renamed from: b */
    public final String f63490b;

    /* renamed from: c */
    public final Map f63491c;

    public C21446b(Drawable.Callback callback, String str, InterfaceC3969b interfaceC3969b, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f63490b = str;
        } else {
            this.f63490b = str + '/';
        }
        this.f63491c = map;
        m68879d(interfaceC3969b);
        if (callback instanceof View) {
            this.f63489a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f63489a = null;
        }
    }

    /* renamed from: a */
    public Bitmap m68876a(String str) {
        C3984i0 c3984i0 = (C3984i0) this.f63491c.get(str);
        if (c3984i0 == null) {
            return null;
        }
        Bitmap bitmapM16707b = c3984i0.m16707b();
        if (bitmapM16707b != null) {
            return bitmapM16707b;
        }
        Context context = this.f63489a;
        if (context == null) {
            return null;
        }
        String strM16708c = c3984i0.m16708c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strM16708c.startsWith("data:") && strM16708c.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM16708c.substring(strM16708c.indexOf(44) + 1), 0);
                try {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    if (bitmapDecodeByteArray != null) {
                        return m68878c(str, AbstractC22418k.m71532m(bitmapDecodeByteArray, c3984i0.m16711f(), c3984i0.m16709d()));
                    }
                    AbstractC22411d.m71478c("Decoded image `" + str + "` is null.");
                    return null;
                } catch (IllegalArgumentException e11) {
                    AbstractC22411d.m71479d("Unable to decode image `" + str + "`.", e11);
                    return null;
                }
            } catch (IllegalArgumentException e12) {
                AbstractC22411d.m71479d("data URL did not have correct base64 format.", e12);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f63490b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f63490b + strM16708c), null, options);
                if (bitmapDecodeStream != null) {
                    return m68878c(str, AbstractC22418k.m71532m(bitmapDecodeStream, c3984i0.m16711f(), c3984i0.m16709d()));
                }
                AbstractC22411d.m71478c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e13) {
                AbstractC22411d.m71479d("Unable to decode image `" + str + "`.", e13);
                return null;
            }
        } catch (IOException e14) {
            AbstractC22411d.m71479d("Unable to open asset.", e14);
            return null;
        }
    }

    /* renamed from: b */
    public boolean m68877b(Context context) {
        if (context == null) {
            return this.f63489a == null;
        }
        if (this.f63489a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f63489a;
    }

    /* renamed from: c */
    public final Bitmap m68878c(String str, Bitmap bitmap) {
        synchronized (f63488d) {
            ((C3984i0) this.f63491c.get(str)).m16712g(bitmap);
        }
        return bitmap;
    }

    /* renamed from: d */
    public void m68879d(InterfaceC3969b interfaceC3969b) {
    }
}
