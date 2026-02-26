package com.adjust.sdk.oaid;

import android.content.Context;
import com.adjust.sdk.ILogger;
import com.bun.miitmdid.core.MdidSdkHelper;
import com.bun.miitmdid.interfaces.IIdentifierListener;
import com.bun.miitmdid.interfaces.IdSupplier;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class MsaSdkClient {
    public static OaidInfo getOaidInfo(Context context, final ILogger iLogger, long j11) {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(1);
        try {
            if (isError(MdidSdkHelper.InitSdk(context, false, new IIdentifierListener() { // from class: com.adjust.sdk.oaid.MsaSdkClient.1
                public void onSupport(IdSupplier idSupplier) {
                    if (idSupplier != null) {
                        try {
                            if (idSupplier.getOAID() != null) {
                                linkedBlockingQueue.offer(new OaidInfo(idSupplier.getOAID(), !idSupplier.isLimited()));
                                return;
                            }
                        } catch (Exception e11) {
                            iLogger.error("Fail to add %s", e11.getMessage());
                            return;
                        }
                    }
                    linkedBlockingQueue.offer(new OaidInfo(null, false));
                }
            }), iLogger)) {
                return null;
            }
            return (OaidInfo) linkedBlockingQueue.poll(j11, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e11) {
            iLogger.error("Waiting to read oaid from callback interrupted: %s", e11.getMessage());
            return null;
        } catch (NoClassDefFoundError e12) {
            iLogger.error("Couldn't find msa sdk " + e12.getMessage(), new Object[0]);
            return null;
        } catch (Throwable th2) {
            iLogger.error("Oaid reading process failed %s", th2.getMessage());
            return null;
        }
    }

    private static boolean isError(int i11, ILogger iLogger) {
        switch (i11) {
            case 1008611:
                iLogger.error("msa sdk error - INIT_ERROR_MANUFACTURER_NOSUPPORT", new Object[0]);
                return true;
            case 1008612:
                iLogger.error("msa sdk error - INIT_ERROR_DEVICE_NOSUPPORT", new Object[0]);
                return true;
            case 1008613:
                iLogger.error("msa sdk error - INIT_ERROR_LOAD_CONFIGFILE", new Object[0]);
                return true;
            case 1008614:
            default:
                return false;
            case 1008615:
                iLogger.error("msa sdk error - INIT_ERROR_SDK_CALL_ERROR", new Object[0]);
                return true;
            case 1008616:
                iLogger.error("msa sdk error - INIT_ERROR_CERT_ERROR", new Object[0]);
                return true;
        }
    }
}
