package com.adjust.sdk.scheduler;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public abstract class AsyncTaskExecutor<Params, Result> {

    /* renamed from: com.adjust.sdk.scheduler.AsyncTaskExecutor$a */
    public class RunnableC3948a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Object[] f13320a;

        /* renamed from: b */
        public final /* synthetic */ Handler f13321b;

        /* renamed from: com.adjust.sdk.scheduler.AsyncTaskExecutor$a$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ Object f13323a;

            public a(Object obj) {
                this.f13323a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                AsyncTaskExecutor.this.onPostExecute(this.f13323a);
            }
        }

        public RunnableC3948a(Object[] objArr, Handler handler) {
            this.f13320a = objArr;
            this.f13321b = handler;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.f13321b.post(new a(AsyncTaskExecutor.this.doInBackground(this.f13320a)));
        }
    }

    public abstract Result doInBackground(Params[] paramsArr);

    @SafeVarargs
    public final AsyncTaskExecutor<Params, Result> execute(Params... paramsArr) {
        onPreExecute();
        Executors.newSingleThreadExecutor().execute(new RunnableC3948a(paramsArr, new Handler(Looper.getMainLooper())));
        return this;
    }

    public void onPostExecute(Result result) {
    }

    public void onPreExecute() {
    }
}
