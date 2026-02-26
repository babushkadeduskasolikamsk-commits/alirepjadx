package io.appmetrica.analytics.impl;

import android.content.Context;
import android.util.SparseArray;
import io.appmetrica.analytics.AppMetrica;

/* renamed from: io.appmetrica.analytics.impl.tc */
/* loaded from: classes6.dex */
public abstract class AbstractC16605tc {
    /* renamed from: a */
    public abstract void mo53713a(int i11);

    /* renamed from: a */
    public final synchronized void m55429a(Context context) {
        try {
            int iMo53714b = mo53714b();
            int libraryApiLevel = AppMetrica.getLibraryApiLevel();
            if (iMo53714b != libraryApiLevel) {
                if (iMo53714b < libraryApiLevel) {
                    SparseArray sparseArrayMo53715c = mo53715c();
                    while (true) {
                        iMo53714b++;
                        if (iMo53714b > libraryApiLevel) {
                            break;
                        }
                        C15579Dj c15579Dj = (C15579Dj) sparseArrayMo53715c.get(iMo53714b);
                        if (c15579Dj != null) {
                            c15579Dj.m53748a(context);
                        }
                    }
                }
                mo53713a(libraryApiLevel);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public abstract int mo53714b();

    /* renamed from: c */
    public abstract SparseArray mo53715c();

    /* renamed from: a */
    public final int m55428a() {
        return AppMetrica.getLibraryApiLevel();
    }
}
