package com.taobao.tao.remotebusiness.login;

import android.content.Context;
import androidx.annotation.NonNull;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;

/* loaded from: classes.dex */
public final class DefaultLoginImpl extends AbsRemoteLogin {
    private static final String TAG = "mtopsdk.DefaultLoginImpl";
    public static volatile DefaultLoginImpl instance;

    private DefaultLoginImpl(Context context, Mtop mtop) throws NoSuchMethodException, ClassNotFoundException {
        super(context, mtop);
    }

    public static DefaultLoginImpl getDefaultLoginImpl(@NonNull Context context) {
        if (instance == null) {
            synchronized (DefaultLoginImpl.class) {
                try {
                    if (instance == null) {
                        if (context == null) {
                            context = AbstractC19213c.m61572e();
                            if (context == null) {
                                TBSdkLog.m61546d(TAG, "[getDefaultLoginImpl]context can't be null.reflect context is still null.");
                                Mtop mtopInstance = Mtop.instance("INNER", (Context) null);
                                if (mtopInstance.m61607h().f56980e == null) {
                                    TBSdkLog.m61546d(TAG, "[getDefaultLoginImpl]context can't be null.wait INNER mtopInstance init.");
                                    mtopInstance.m61604d();
                                }
                                context = mtopInstance.m61607h().f56980e;
                                if (context == null) {
                                    TBSdkLog.m61546d(TAG, "[getDefaultLoginImpl]context can't be null.wait INNER mtopInstance init finish,context is still null");
                                    return instance;
                                }
                                TBSdkLog.m61546d(TAG, "[getDefaultLoginImpl]context can't be null.wait INNER mtopInstance init finish.context=" + context);
                            }
                            instance = new DefaultLoginImpl(context, null);
                        } else {
                            instance = new DefaultLoginImpl(context, null);
                        }
                    }
                } catch (Exception e11) {
                    TBSdkLog.m61549g(TAG, "[getDefaultLoginImpl]get DefaultLoginImpl instance error", e11);
                } finally {
                }
            }
        }
        return instance;
    }
}
