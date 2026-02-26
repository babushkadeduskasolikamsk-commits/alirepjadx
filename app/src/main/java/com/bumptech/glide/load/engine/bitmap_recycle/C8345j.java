package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p315j$.util.Objects;

/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.j */
/* loaded from: classes.dex */
public class C8345j implements InterfaceC8339d {

    /* renamed from: k */
    public static final Bitmap.Config f25719k = Bitmap.Config.ARGB_8888;

    /* renamed from: a */
    public final InterfaceC8346k f25720a;

    /* renamed from: b */
    public final Set f25721b;

    /* renamed from: c */
    public final long f25722c;

    /* renamed from: d */
    public final a f25723d;

    /* renamed from: e */
    public long f25724e;

    /* renamed from: f */
    public long f25725f;

    /* renamed from: g */
    public int f25726g;

    /* renamed from: h */
    public int f25727h;

    /* renamed from: i */
    public int f25728i;

    /* renamed from: j */
    public int f25729j;

    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.j$a */
    public interface a {
        /* renamed from: a */
        void mo31499a(Bitmap bitmap);

        /* renamed from: b */
        void mo31500b(Bitmap bitmap);
    }

    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.j$b */
    public static final class b implements a {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C8345j.a
        /* renamed from: a */
        public void mo31499a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C8345j.a
        /* renamed from: b */
        public void mo31500b(Bitmap bitmap) {
        }
    }

    public C8345j(long j11, InterfaceC8346k interfaceC8346k, Set set) {
        this.f25722c = j11;
        this.f25724e = j11;
        this.f25720a = interfaceC8346k;
        this.f25721b = set;
        this.f25723d = new b();
    }

    /* renamed from: e */
    public static void m31487e(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    /* renamed from: f */
    public static Bitmap m31488f(int i11, int i12, Bitmap.Config config) {
        if (config == null) {
            config = f25719k;
        }
        return Bitmap.createBitmap(i11, i12, config);
    }

    /* renamed from: j */
    public static Set m31489j() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i11 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i11 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: k */
    public static InterfaceC8346k m31490k() {
        return new C8348m();
    }

    /* renamed from: n */
    public static void m31491n(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    /* renamed from: o */
    public static void m31492o(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m31491n(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    /* renamed from: a */
    public void mo31454a(int i11) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i11 >= 40 || (Build.VERSION.SDK_INT >= 23 && i11 >= 20)) {
            clearMemory();
        } else if (i11 >= 20 || i11 == 15) {
            m31498p(m31497m() / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    /* renamed from: b */
    public synchronized void mo31455b(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f25720a.mo31505e(bitmap) <= this.f25724e && this.f25721b.contains(bitmap.getConfig())) {
                int iMo31505e = this.f25720a.mo31505e(bitmap);
                this.f25720a.mo31502b(bitmap);
                this.f25723d.mo31500b(bitmap);
                this.f25728i++;
                this.f25725f += iMo31505e;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    this.f25720a.mo31501a(bitmap);
                }
                m31493g();
                m31495i();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f25720a.mo31501a(bitmap);
                bitmap.isMutable();
                this.f25721b.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    /* renamed from: c */
    public Bitmap mo31456c(int i11, int i12, Bitmap.Config config) {
        Bitmap bitmapM31496l = m31496l(i11, i12, config);
        if (bitmapM31496l == null) {
            return m31488f(i11, i12, config);
        }
        bitmapM31496l.eraseColor(0);
        return bitmapM31496l;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    public void clearMemory() {
        Log.isLoggable("LruBitmapPool", 3);
        m31498p(0L);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    /* renamed from: d */
    public Bitmap mo31457d(int i11, int i12, Bitmap.Config config) {
        Bitmap bitmapM31496l = m31496l(i11, i12, config);
        return bitmapM31496l == null ? m31488f(i11, i12, config) : bitmapM31496l;
    }

    /* renamed from: g */
    public final void m31493g() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m31494h();
        }
    }

    /* renamed from: h */
    public final void m31494h() {
        Objects.toString(this.f25720a);
    }

    /* renamed from: i */
    public final void m31495i() {
        m31498p(this.f25724e);
    }

    /* renamed from: l */
    public final synchronized Bitmap m31496l(int i11, int i12, Bitmap.Config config) {
        Bitmap bitmapMo31503c;
        try {
            m31487e(config);
            bitmapMo31503c = this.f25720a.mo31503c(i11, i12, config != null ? config : f25719k);
            if (bitmapMo31503c == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f25720a.mo31504d(i11, i12, config);
                }
                this.f25727h++;
            } else {
                this.f25726g++;
                this.f25725f -= this.f25720a.mo31505e(bitmapMo31503c);
                this.f25723d.mo31499a(bitmapMo31503c);
                m31492o(bitmapMo31503c);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f25720a.mo31504d(i11, i12, config);
            }
            m31493g();
        } catch (Throwable th2) {
            throw th2;
        }
        return bitmapMo31503c;
    }

    /* renamed from: m */
    public long m31497m() {
        return this.f25724e;
    }

    /* renamed from: p */
    public final synchronized void m31498p(long j11) {
        while (this.f25725f > j11) {
            try {
                Bitmap bitmapRemoveLast = this.f25720a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        m31494h();
                    }
                    this.f25725f = 0L;
                    return;
                } else {
                    this.f25723d.mo31499a(bitmapRemoveLast);
                    this.f25725f -= this.f25720a.mo31505e(bitmapRemoveLast);
                    this.f25729j++;
                    if (Log.isLoggable("LruBitmapPool", 3)) {
                        this.f25720a.mo31501a(bitmapRemoveLast);
                    }
                    m31493g();
                    bitmapRemoveLast.recycle();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    public synchronized void setSizeMultiplier(float f11) {
        this.f25724e = Math.round(this.f25722c * f11);
        m31495i();
    }

    public C8345j(long j11) {
        this(j11, m31490k(), m31489j());
    }
}
