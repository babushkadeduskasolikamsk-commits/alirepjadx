package com.taobao.process.interaction.extension.invoke;

import android.os.Handler;
import android.os.Looper;
import com.taobao.process.interaction.annotation.ThreadType;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.extension.invoke.ExtensionInvoker;
import com.taobao.process.interaction.utils.executor.ExecutorType;
import com.taobao.process.interaction.utils.executor.RVExecutorService;
import com.taobao.process.interaction.utils.log.PLogger;
import java.lang.reflect.Method;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes5.dex */
public class ScheduleExtensionInvoker extends ExtensionInvoker {
    private static final String TAG = ":ExtensionInvoker:Schedule";
    private RVExecutorService mExecutorService;

    /* renamed from: com.taobao.process.interaction.extension.invoke.ScheduleExtensionInvoker$4 */
    public static /* synthetic */ class C129394 {

        /* renamed from: $SwitchMap$com$taobao$process$interaction$utils$executor$ExecutorType */
        static final /* synthetic */ int[] f38559x40874c71;

        static {
            int[] iArr = new int[ExecutorType.values().length];
            f38559x40874c71 = iArr;
            try {
                iArr[ExecutorType.SYNC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38559x40874c71[ExecutorType.UI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ScheduleExtensionInvoker(ExtensionInvoker extensionInvoker) {
        super(extensionInvoker);
        this.mExecutorService = (RVExecutorService) PRProxy.get(RVExecutorService.class);
    }

    @Override // com.taobao.process.interaction.extension.invoke.ExtensionInvoker
    public ExtensionInvoker.InvokeResult onInvoke(final Object obj, final Method method, final Object[] objArr) {
        System.currentTimeMillis();
        ThreadType threadType = (ThreadType) method.getAnnotation(ThreadType.class);
        ExecutorType executorTypeValue = threadType != null ? threadType.value() : ExecutorType.SYNC;
        int i11 = C129394.f38559x40874c71[executorTypeValue.ordinal()];
        if (i11 == 1) {
            return ExtensionInvoker.InvokeResult.proceed();
        }
        if (i11 == 2) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                return ExtensionInvoker.InvokeResult.proceed();
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.extension.invoke.ScheduleExtensionInvoker.1
                @Override // java.lang.Runnable
                public void run() {
                    ScheduleExtensionInvoker scheduleExtensionInvoker = ScheduleExtensionInvoker.this;
                    scheduleExtensionInvoker.proceedSafe(scheduleExtensionInvoker.targetExtensions, obj, method, objArr);
                }
            });
            return ExtensionInvoker.InvokeResult.pending();
        }
        try {
            this.mExecutorService.getExecutor(executorTypeValue).execute(new Runnable() { // from class: com.taobao.process.interaction.extension.invoke.ScheduleExtensionInvoker.2
                @Override // java.lang.Runnable
                public void run() {
                    ScheduleExtensionInvoker scheduleExtensionInvoker = ScheduleExtensionInvoker.this;
                    scheduleExtensionInvoker.proceedSafe(scheduleExtensionInvoker.targetExtensions, obj, method, objArr);
                }
            });
        } catch (RejectedExecutionException unused) {
            PLogger.m46643e(TAG, "Reject execution, add task to worker thread");
            if (executorTypeValue == ExecutorType.NORMAL) {
                this.mExecutorService.getExecutor(ExecutorType.WORKER).execute(new Runnable() { // from class: com.taobao.process.interaction.extension.invoke.ScheduleExtensionInvoker.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ScheduleExtensionInvoker scheduleExtensionInvoker = ScheduleExtensionInvoker.this;
                        scheduleExtensionInvoker.proceedSafe(scheduleExtensionInvoker.targetExtensions, obj, method, objArr);
                    }
                });
            }
        } catch (Exception e11) {
            PLogger.m46644e(TAG, "default execute exception:", e11);
        }
        return ExtensionInvoker.InvokeResult.pending();
    }
}
