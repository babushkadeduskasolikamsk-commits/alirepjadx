package com.aliexpress.framework.module.common.async;

import android.content.Context;
import android.os.AsyncTask;
import com.alibaba.sky.auth.user.pojo.AuthInfo;
import com.aliexpress.common.p085io.net.akita.exception.AkServerStatusException;
import com.aliexpress.service.utils.AbstractC8190i;
import p153db.C14002a;
import p214fb.InterfaceC14462a;

/* renamed from: com.aliexpress.framework.module.common.async.a */
/* loaded from: classes4.dex */
public abstract class AbstractAsyncTaskC7945a extends AsyncTask {
    private static final String TAG_TOKEN_INVALID = "TokenInvalid";
    protected Exception mAkException = null;
    protected Context mContext = null;

    /* renamed from: com.aliexpress.framework.module.common.async.a$a */
    public class a implements InterfaceC14462a {
        public a() {
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: a */
        public void mo20202a(int i11, String str, Integer num, String str2, String str3) {
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: b */
        public void mo20203b(AuthInfo authInfo) {
        }
    }

    public AsyncTask<Integer, Integer, Object> fire() {
        return execute(0);
    }

    public AsyncTask<Integer, Integer, Object> fireOnParallel() {
        return executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, 0);
    }

    @Override // android.os.AsyncTask
    public void onCancelled(Object obj) {
        onUITaskEnd();
    }

    public abstract Object onDoAsync();

    public void onHandleException(Exception exc) {
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        super.onPostExecute(obj);
        Exception exc = this.mAkException;
        if (exc != null) {
            onHandleException(exc);
        } else {
            try {
                onUIAfter(obj);
            } catch (Exception e11) {
                onHandleException(e11);
            }
        }
        onUITaskEnd();
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        onUITaskStart();
        try {
            onUIBefore();
        } catch (Exception e11) {
            this.mAkException = e11;
        }
    }

    public abstract void onUIAfter(Object obj);

    public abstract void onUIBefore();

    public void onUITaskEnd() {
    }

    public void onUITaskStart() {
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Integer... numArr) {
        try {
            if (this.mAkException == null) {
                return onDoAsync();
            }
            return null;
        } catch (AkServerStatusException e11) {
            if (e11.code != 401) {
                this.mAkException = e11;
                return null;
            }
            AbstractC8190i.m30867e(TAG_TOKEN_INVALID, this + " SimpleAsyncTask request throw AkServerStatusException accessToken invalid code: " + e11.code, new Object[0]);
            if (!C14002a.m49571a().m49572b(2, new a())) {
                this.mAkException = e11;
                AbstractC8190i.m30865c(TAG_TOKEN_INVALID, this + " refreshToken failed", new Object[0]);
                return null;
            }
            try {
                AbstractC8190i.m30867e(TAG_TOKEN_INVALID, this + " 401 retry request begin", new Object[0]);
                Object objOnDoAsync = onDoAsync();
                AbstractC8190i.m30867e(TAG_TOKEN_INVALID, this + " 401 retry request success", new Object[0]);
                return objOnDoAsync;
            } catch (Exception e12) {
                this.mAkException = e12;
                AbstractC8190i.m30865c(TAG_TOKEN_INVALID, this + " 401 retry request failed AkException: " + e12, new Object[0]);
                return null;
            }
        } catch (Exception e13) {
            this.mAkException = e13;
            return null;
        }
    }

    public AsyncTask<Integer, Integer, Object> fire(Context context) {
        this.mContext = context;
        return fire();
    }

    public AsyncTask<Integer, Integer, Object> fireOnParallel(Context context) {
        this.mContext = context;
        return fireOnParallel();
    }
}
