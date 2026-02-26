package com.google.firebase.messaging;

import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.collection.C1377a;
import com.google.android.gms.tasks.Task;
import i10.InterfaceC15256c;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
class RequestDeduplicator {
    private final Executor executor;

    @GuardedBy
    private final Map<String, Task> getTokenRequests = new C1377a();

    public interface GetTokenRequest {
        Task start();
    }

    public RequestDeduplicator(Executor executor) {
        this.executor = executor;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m43662a(RequestDeduplicator requestDeduplicator, String str, Task task) {
        synchronized (requestDeduplicator) {
            requestDeduplicator.getTokenRequests.remove(str);
        }
        return task;
    }

    public synchronized Task getOrStartGetTokenRequest(final String str, GetTokenRequest getTokenRequest) {
        Task task = this.getTokenRequests.get(str);
        if (task != null) {
            Log.isLoggable(Constants.TAG, 3);
            return task;
        }
        Log.isLoggable(Constants.TAG, 3);
        Task taskMo37727k = getTokenRequest.start().mo37727k(this.executor, new InterfaceC15256c() { // from class: com.google.firebase.messaging.e0
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task2) {
                return RequestDeduplicator.m43662a(this.f36562a, str, task2);
            }
        });
        this.getTokenRequests.put(str, taskMo37727k);
        return taskMo37727k;
    }
}
