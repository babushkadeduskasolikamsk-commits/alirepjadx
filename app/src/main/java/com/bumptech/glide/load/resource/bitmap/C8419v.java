package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.v */
/* loaded from: classes.dex */
public final class C8419v {

    /* renamed from: e */
    public static final boolean f25970e;

    /* renamed from: f */
    public static final boolean f25971f;

    /* renamed from: g */
    public static final File f25972g;

    /* renamed from: h */
    public static volatile C8419v f25973h;

    /* renamed from: b */
    public int f25975b;

    /* renamed from: c */
    public boolean f25976c = true;

    /* renamed from: d */
    public final AtomicBoolean f25977d = new AtomicBoolean(false);

    /* renamed from: a */
    public final int f25974a = SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL;

    static {
        int i11 = Build.VERSION.SDK_INT;
        f25970e = i11 < 29;
        f25971f = i11 >= 28;
        f25972g = new File("/proc/self/fd");
    }

    /* renamed from: b */
    public static C8419v m31738b() {
        if (f25973h == null) {
            synchronized (C8419v.class) {
                try {
                    if (f25973h == null) {
                        f25973h = new C8419v();
                    }
                } finally {
                }
            }
        }
        return f25973h;
    }

    /* renamed from: e */
    public static boolean m31739e() {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m31740a() {
        return f25970e && !this.f25977d.get();
    }

    /* renamed from: c */
    public final int m31741c() {
        if (m31739e()) {
            return 500;
        }
        return this.f25974a;
    }

    /* renamed from: d */
    public final synchronized boolean m31742d() {
        try {
            boolean z11 = true;
            int i11 = this.f25975b + 1;
            this.f25975b = i11;
            if (i11 >= 50) {
                this.f25975b = 0;
                if (f25972g.list().length >= m31741c()) {
                    z11 = false;
                }
                this.f25976c = z11;
                if (!z11) {
                    Log.isLoggable("Downsampler", 5);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f25976c;
    }

    /* renamed from: f */
    public boolean m31743f(int i11, int i12, boolean z11, boolean z12) {
        if (!z11) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (!f25971f) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (m31740a()) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (z12) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (i11 < 0 || i12 < 0) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (m31742d()) {
            return true;
        }
        Log.isLoggable("HardwareConfig", 2);
        return false;
    }

    /* renamed from: g */
    public boolean m31744g(int i11, int i12, BitmapFactory.Options options, boolean z11, boolean z12) {
        boolean zM31743f = m31743f(i11, i12, z11, z12);
        if (zM31743f) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zM31743f;
    }

    /* renamed from: h */
    public void m31745h() {
        AbstractC21946l.m70056b();
        this.f25977d.set(true);
    }
}
