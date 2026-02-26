package com.p129ut.mini.multiprocess;

import android.util.SparseArray;
import com.p129ut.mini.multiprocess.model.VirtualActivity;

/* loaded from: classes.dex */
public class VirtualActivityMgr {
    private static SparseArray<SparseArray<VirtualActivity>> mPidVirtualActivityArray = new SparseArray<>();

    public static synchronized VirtualActivity getVirtualActivity(int i11, int i12) {
        VirtualActivity virtualActivity;
        try {
            SparseArray<VirtualActivity> sparseArray = mPidVirtualActivityArray.get(i11);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                mPidVirtualActivityArray.put(i11, sparseArray);
            }
            virtualActivity = sparseArray.get(i12);
            if (virtualActivity == null) {
                virtualActivity = new VirtualActivity();
                sparseArray.put(i12, virtualActivity);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return virtualActivity;
    }

    public static synchronized void onDestroyContainer(int i11, int i12) {
        SparseArray<VirtualActivity> sparseArray = mPidVirtualActivityArray.get(i11);
        if (sparseArray != null) {
            sparseArray.remove(i12);
        }
    }

    public static synchronized void onDestroyProcess(int i11) {
        SparseArray<VirtualActivity> sparseArray = mPidVirtualActivityArray.get(i11);
        if (sparseArray != null) {
            sparseArray.clear();
            mPidVirtualActivityArray.remove(i11);
        }
    }
}
