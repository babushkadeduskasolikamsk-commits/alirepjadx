package com.taobao.process.interaction.ipc.uniform;

import android.os.DeadObjectException;
import com.taobao.process.interaction.data.IPCParameter;
import com.taobao.process.interaction.data.IPCResult;
import com.taobao.process.interaction.data.IPCResultDesc;
import com.taobao.process.interaction.utils.log.PLogger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes5.dex */
public class IPCCallable {
    private static final String TAG = "IPCCallable";
    private Lock callLock = new ReentrantLock();
    private IIPCManager ipcManager;

    public IPCCallable(IIPCManager iIPCManager) {
        this.ipcManager = iIPCManager;
    }

    public IPCResult call(IPCParameter iPCParameter) {
        try {
            this.callLock.lock();
            try {
                IPCResult iPCResultCall = this.ipcManager.call(iPCParameter);
                if (iPCResultCall != null) {
                    return iPCResultCall;
                }
                throw new IllegalStateException("remote return ipcResult is null!");
            } finally {
                this.callLock.unlock();
            }
        } catch (Exception e11) {
            PLogger.m46644e(TAG, "IPCCallable call exception!", e11);
            IPCResult iPCResult = new IPCResult();
            if (e11 instanceof DeadObjectException) {
                iPCResult.resultCode = 201;
                iPCResult.resultMsg = IPCResultDesc.DEAD_OBJECT_MSG;
            } else {
                iPCResult.resultCode = 200;
                iPCResult.resultMsg = e11.getMessage();
            }
            return iPCResult;
        }
    }
}
