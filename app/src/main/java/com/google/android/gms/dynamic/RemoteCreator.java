package com.google.android.gms.dynamic;

import a00.AbstractC0019g;
import android.content.Context;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import d00.AbstractC13910m;

/* loaded from: classes5.dex */
public abstract class RemoteCreator {

    /* renamed from: a */
    public final String f28378a;

    /* renamed from: b */
    public Object f28379b;

    @KeepForSdk
    public static class RemoteCreatorException extends Exception {
        @KeepForSdk
        public RemoteCreatorException(@NonNull String str) {
            super(str);
        }

        @KeepForSdk
        public RemoteCreatorException(@NonNull String str, @NonNull Throwable th2) {
            super(str, th2);
        }
    }

    public RemoteCreator(String str) {
        this.f28378a = str;
    }

    /* renamed from: a */
    public abstract Object mo34205a(IBinder iBinder);

    /* renamed from: b */
    public final Object m34206b(Context context) throws RemoteCreatorException {
        if (this.f28379b == null) {
            AbstractC13910m.m49335l(context);
            Context contextM50e = AbstractC0019g.m50e(context);
            if (contextM50e == null) {
                throw new RemoteCreatorException("Could not get remote context.");
            }
            try {
                this.f28379b = mo34205a((IBinder) contextM50e.getClassLoader().loadClass(this.f28378a).newInstance());
            } catch (ClassNotFoundException e11) {
                throw new RemoteCreatorException("Could not load creator class.", e11);
            } catch (IllegalAccessException e12) {
                throw new RemoteCreatorException("Could not access creator.", e12);
            } catch (InstantiationException e13) {
                throw new RemoteCreatorException("Could not instantiate creator.", e13);
            }
        }
        return this.f28379b;
    }
}
