package org.android.spdy;

import android.content.Context;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.dynamicdatastore.IDynamicDataStoreComponent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class SecurityGuardCacherImp implements QuicCacher {
    static final int XQC_SESSION_CACHE = 2;
    static final int XQC_TOKEN_CACHE = 1;
    static final int XQC_TRANS_PARA_CACHE = 3;
    private Class IDynamicDataStoreComponent;
    private Class SecurityGuardManager;
    private Object ddsComp;
    private Method getDynamicDataStoreComp;
    private Method getInstance;
    private Method getStringDDpEx;
    private volatile boolean init_ok = false;
    private Method putStringDDpEx;
    private Method removeStringDDpEx;
    private Object sgMgr;

    @Override // org.android.spdy.QuicCacher
    public synchronized void init(Context context) {
        Object objInvoke;
        if (this.init_ok) {
            return;
        }
        try {
            int i11 = SecurityGuardManager.f38579e;
            this.SecurityGuardManager = SecurityGuardManager.class;
            Method declaredMethod = SecurityGuardManager.class.getDeclaredMethod("getInstance", Context.class);
            this.getInstance = declaredMethod;
            objInvoke = declaredMethod.invoke(null, context);
            this.sgMgr = objInvoke;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (objInvoke == null) {
            return;
        }
        Method declaredMethod2 = this.SecurityGuardManager.getDeclaredMethod("getDynamicDataStoreComp", null);
        this.getDynamicDataStoreComp = declaredMethod2;
        Object objInvoke2 = declaredMethod2.invoke(this.sgMgr, null);
        this.ddsComp = objInvoke2;
        if (objInvoke2 == null) {
            return;
        }
        this.IDynamicDataStoreComponent = IDynamicDataStoreComponent.class;
        Class<?> cls = Integer.TYPE;
        this.putStringDDpEx = IDynamicDataStoreComponent.class.getDeclaredMethod("putStringDDpEx", String.class, String.class, cls);
        this.getStringDDpEx = this.IDynamicDataStoreComponent.getDeclaredMethod("getStringDDpEx", String.class, cls);
        this.removeStringDDpEx = this.IDynamicDataStoreComponent.getDeclaredMethod("removeStringDDpEx", String.class, cls);
        this.init_ok = true;
    }

    @Override // org.android.spdy.QuicCacher
    public byte[] load(String str) {
        if (!this.init_ok) {
            return null;
        }
        try {
            String str2 = (String) this.getStringDDpEx.invoke(this.ddsComp, str, 0);
            if (str2 != null) {
                return str2.getBytes("ISO-8859-1");
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    @Override // org.android.spdy.QuicCacher
    public void remove(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.init_ok) {
            try {
                this.removeStringDDpEx.invoke(this.ddsComp, str, 0);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // org.android.spdy.QuicCacher
    public boolean store(String str, String str2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!this.init_ok) {
            return false;
        }
        try {
            this.putStringDDpEx.invoke(this.ddsComp, str, str2, 0);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
