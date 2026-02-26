package com.google.android.play.core.splitinstall.internal;

import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes5.dex */
public final class zzbx extends RuntimeException {
    private zzbx(Exception exc) {
        super("TunnelExceptions should always be unwrapped to deal with the checked exception underneath, this message should never be seen if TunnelException is used properly.", exc);
    }

    public static Object zzc(Callable callable) {
        callable.getClass();
        try {
            return callable.call();
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new zzbx(e12);
        }
    }

    @Override // java.lang.Throwable
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized Exception getCause() {
        Throwable cause;
        cause = super.getCause();
        cause.getClass();
        return (Exception) cause;
    }

    public final Exception zzb(Class cls) {
        int iIndexOf;
        String string;
        int i11 = 0;
        Class[] clsArr = {cls};
        for (int i12 = 0; i12 <= 0; i12++) {
            Class cls2 = clsArr[i12];
            if (RuntimeException.class.isAssignableFrom(cls2)) {
                Object[] objArr = new Object[2];
                objArr[0] = "getCause";
                objArr[1] = cls2;
                for (int i13 = 0; i13 < 2; i13++) {
                    Object obj = objArr[i13];
                    if (obj == null) {
                        string = "null";
                    } else {
                        try {
                            string = obj.toString();
                        } catch (Exception e11) {
                            String str = obj.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(obj));
                            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(str), (Throwable) e11);
                            string = "<" + str + " threw " + e11.getClass().getName() + ">";
                        }
                    }
                    objArr[i13] = string;
                }
                StringBuilder sb2 = new StringBuilder(SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM);
                int i14 = 0;
                while (i11 < 2 && (iIndexOf = "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s".indexOf("%s", i14)) != -1) {
                    sb2.append((CharSequence) "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", i14, iIndexOf);
                    sb2.append(objArr[i11]);
                    i14 = iIndexOf + 2;
                    i11++;
                }
                sb2.append((CharSequence) "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", i14, 86);
                if (i11 < 2) {
                    sb2.append(" [");
                    sb2.append(objArr[i11]);
                    for (int i15 = i11 + 1; i15 < 2; i15++) {
                        sb2.append(AVFSCacheConstants.COMMA_SEP);
                        sb2.append(objArr[i15]);
                    }
                    sb2.append(']');
                }
                throw new IllegalArgumentException(sb2.toString());
            }
        }
        if (cls.isInstance(getCause())) {
            return (Exception) cls.cast(getCause());
        }
        Exception cause = getCause();
        ClassCastException classCastException = new ClassCastException(String.format("getCause(%s) doesn't match underlying exception", cls));
        classCastException.initCause(cause);
        throw classCastException;
    }
}
