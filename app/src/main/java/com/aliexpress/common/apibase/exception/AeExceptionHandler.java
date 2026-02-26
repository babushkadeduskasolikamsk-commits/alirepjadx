package com.aliexpress.common.apibase.exception;

import android.content.Context;
import android.widget.Toast;
import com.aliexpress.common.apibase.pojo.OceanParam2ServerError;
import com.aliexpress.common.p085io.net.akita.exception.AbstractC7856a;
import com.aliexpress.common.p085io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.p085io.net.akita.exception.AkServerStatusException;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import p563rq.AbstractC20861f;

/* loaded from: classes4.dex */
public class AeExceptionHandler extends AbstractC7856a {
    private static final String TAG = "AeExceptionHandler";

    public AeExceptionHandler(Context context) {
        super(context);
    }

    public void handle(Exception exc) {
        String str;
        if (this.mContext == null) {
            return;
        }
        if (exc instanceof AkInvokeException) {
            if (exc.getCause() != null) {
                exc.getCause().printStackTrace();
                AbstractC8190i.m30864b(TAG, ((AkInvokeException) exc).code + " " + exc.getCause().toString(), exc, new Object[0]);
                return;
            }
            return;
        }
        if (exc instanceof AkServerStatusException) {
            OceanParam2ServerError oceanParam2ServerError = (OceanParam2ServerError) ((AkServerStatusException) exc).getServerError(OceanParam2ServerError.class);
            if (oceanParam2ServerError != null) {
                str = "HTTP SERVER_STATUS ERROR: " + oceanParam2ServerError.error_code + " " + oceanParam2ServerError.error_message;
            } else {
                str = "HTTP SERVER_STATUS ERROR: Cannot get head message and code.";
            }
            AbstractC8190i.m30864b(TAG, str, exc, new Object[0]);
            Toast.makeText(this.mContext, AbstractC20861f.f61786x, 0).show();
            return;
        }
        if (exc instanceof AeResultException) {
            String message = ((AeResultException) exc).getMessage();
            if ("HAVE_HINT_WHEN_BUILD_ORDER_DETAIL_VIEW".equals(message)) {
                Toast.makeText(this.mContext, "Sorry, your order cannot be placed at this time.", 0).show();
            } else {
                Toast.makeText(this.mContext, message, 0).show();
            }
            AbstractC8190i.m30864b(TAG, message, exc, new Object[0]);
            return;
        }
        if (exc instanceof AeBusinessException) {
            AeBusinessException aeBusinessException = (AeBusinessException) exc;
            AbstractC8190i.m30864b(TAG, aeBusinessException.toString(), aeBusinessException, new Object[0]);
            Toast.makeText(this.mContext, aeBusinessException.toString(), 0).show();
        } else if (exc != null) {
            AbstractC8190i.m30864b(TAG, exc.toString(), exc, new Object[0]);
            Toast.makeText(this.mContext, exc.toString(), 0).show();
        }
    }

    public String handleToString(Exception exc) {
        String str;
        if (this.mContext == null) {
            return "";
        }
        if (exc instanceof AkInvokeException) {
            if (exc.getCause() != null) {
                exc.getCause().printStackTrace();
                String str2 = ((AkInvokeException) exc).code + " " + exc.getCause().toString();
                AbstractC8190i.m30864b(TAG, str2, exc, new Object[0]);
                return str2;
            }
        } else {
            if (exc instanceof AkServerStatusException) {
                AkServerStatusException akServerStatusException = (AkServerStatusException) exc;
                OceanParam2ServerError oceanParam2ServerError = (OceanParam2ServerError) akServerStatusException.getServerError(OceanParam2ServerError.class);
                if (oceanParam2ServerError != null) {
                    str = "HTTP SERVER_STATUS ERROR: " + oceanParam2ServerError.error_code + " " + oceanParam2ServerError.error_message;
                } else {
                    str = "HTTP SERVER_STATUS ERROR: Cannot get head message and code.other message: " + akServerStatusException.code + akServerStatusException.toString();
                }
                AbstractC8190i.m30864b(TAG, str, exc, new Object[0]);
                return str;
            }
            if (exc instanceof AeResultException) {
                AeResultException aeResultException = (AeResultException) exc;
                String str3 = "WSMOBILE RESULT ERROR: " + aeResultException.code + AVFSCacheConstants.COMMA_SEP + aeResultException.getMessage();
                AbstractC8190i.m30864b(TAG, str3, exc, new Object[0]);
                return str3;
            }
            if (exc instanceof AeBusinessException) {
                AeBusinessException aeBusinessException = (AeBusinessException) exc;
                AbstractC8190i.m30864b(TAG, aeBusinessException.toString(), aeBusinessException, new Object[0]);
                return aeBusinessException.toString();
            }
            if (exc != null) {
                AbstractC8190i.m30864b(TAG, exc.toString(), exc, new Object[0]);
                return exc.toString();
            }
        }
        return "";
    }
}
