package com.p125uc.webview.export.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.extension.UCCore;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p315j$.util.Objects;

@Api
/* loaded from: classes5.dex */
public class MediaPlayerService extends Service {

    /* renamed from: a */
    private Constructor<?> f39578a;

    /* renamed from: b */
    private boolean f39579b;

    /* renamed from: c */
    private IBinder f39580c;

    /* renamed from: d */
    private Method f39581d;

    /* renamed from: e */
    private Method f39582e;

    /* renamed from: a */
    private static Class<?> m47434a(String str, ClassLoader classLoader) {
        try {
            return classLoader != null ? Class.forName(str, false, classLoader) : Class.forName(str);
        } catch (Exception e11) {
            Log.e("ucmedia", "MPS -- getClass exception: " + e11);
            return null;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        DexClassLoader dexClassLoader;
        Objects.toString(intent);
        if (!this.f39579b) {
            String stringExtra = intent.getStringExtra("impl.class");
            String stringExtra2 = intent.getStringExtra("dex.path");
            String stringExtra3 = intent.getStringExtra("odex.path");
            String stringExtra4 = intent.getStringExtra("lib.path");
            if (stringExtra2 == null || stringExtra2.length() == 0 || stringExtra3 == null || stringExtra3.length() == 0) {
                dexClassLoader = null;
            } else {
                File file = new File(stringExtra3);
                if (!file.exists()) {
                    file.mkdirs();
                }
                dexClassLoader = new DexClassLoader(stringExtra2, stringExtra3, stringExtra4, MediaPlayerService.class.getClassLoader());
            }
            Class<?> clsM47434a = m47434a(stringExtra, dexClassLoader);
            if (clsM47434a != null) {
                try {
                    Constructor<?> declaredConstructor = clsM47434a.getDeclaredConstructor(null);
                    this.f39578a = declaredConstructor;
                    if (declaredConstructor != null) {
                        declaredConstructor.setAccessible(true);
                    }
                    try {
                        Method method = clsM47434a.getMethod(UCCore.LEGACY_EVENT_INIT, Context.class);
                        this.f39581d = method;
                        method.setAccessible(true);
                        try {
                            Method method2 = clsM47434a.getMethod("onUnbind", null);
                            this.f39582e = method2;
                            method2.setAccessible(true);
                            this.f39579b = true;
                        } catch (Throwable th2) {
                            Log.e("ucmedia", "MPS -- Initialize service failed, exception: " + th2);
                        }
                    } catch (Throwable th3) {
                        Log.e("ucmedia", "MPS -- Initialize service failed, exception: " + th3);
                    }
                } catch (Exception e11) {
                    Log.e("ucmedia", "MPS -- Initialize service failed, exception: " + e11);
                }
            }
        }
        Constructor<?> constructor = this.f39578a;
        if (constructor != null) {
            try {
                IBinder iBinder = (IBinder) constructor.newInstance(null);
                this.f39580c = iBinder;
                Method method3 = this.f39581d;
                if (method3 != null) {
                    try {
                        method3.invoke(iBinder, getApplicationContext());
                    } catch (Exception e12) {
                        Log.e("ucmedia", "MPS -- invoke init failed, exception: " + e12);
                    }
                }
                return this.f39580c;
            } catch (Exception e13) {
                Log.e("ucmedia", "MPS -- onBind exception: " + e13);
            }
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Objects.toString(intent);
        IBinder iBinder = this.f39580c;
        if (iBinder != null) {
            try {
                this.f39582e.invoke(iBinder, null);
            } catch (Exception e11) {
                Log.e("ucmedia", "MPS -- invoke onUnbind failed, exception: " + e11);
            }
            this.f39580c = null;
        }
        return super.onUnbind(intent);
    }
}
