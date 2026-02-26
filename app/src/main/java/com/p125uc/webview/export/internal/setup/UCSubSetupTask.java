package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Reflection;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.setup.UCSubSetupTask;
import java.util.HashMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class UCSubSetupTask<RETURN_TYPE extends UCSubSetupTask<RETURN_TYPE, CALLBACK_TYPE>, CALLBACK_TYPE extends UCSubSetupTask<RETURN_TYPE, CALLBACK_TYPE>> extends UCAsyncTask<RETURN_TYPE, CALLBACK_TYPE> {
    protected static final String OPTION_SHARE_CORE_SETUP_TASK_FLAG = "scst_flag";
    protected ClassLoader mCL;
    public ConcurrentHashMap<String, Object> mOptions;
    protected ClassLoader mShellCL;
    protected Pair<String, HashMap<String, String>> mStat;
    protected C13194bt mUCM;

    /* renamed from: com.uc.webview.export.internal.setup.UCSubSetupTask$a */
    public class C13146a<CB_TYPE extends UCSubSetupTask<CB_TYPE, CB_TYPE>> implements ValueCallback<CB_TYPE> {
        public C13146a() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Object obj) {
            UCSubSetupTask.this.callbackStat(((UCSubSetupTask) obj).getStat());
        }
    }

    public UCSubSetupTask(UCAsyncTask uCAsyncTask) {
        super(uCAsyncTask);
        this.mOptions = new ConcurrentHashMap<>();
    }

    public final void callbackStat(Pair<String, HashMap<String, String>> pair) {
        this.mStat = pair;
        callback(UCCore.EVENT_STAT);
    }

    public final Context getContext() {
        return (Context) getOption(UCCore.OPTION_CONTEXT);
    }

    public final Object getOption(String str) {
        return this.mOptions.get(str);
    }

    @Reflection
    public final Pair<String, HashMap<String, String>> getStat() {
        return this.mStat;
    }

    public C13194bt getUCM() {
        return this.mUCM;
    }

    public final RETURN_TYPE setClassLoader(ClassLoader classLoader) {
        this.mCL = classLoader;
        return this;
    }

    public RETURN_TYPE setOptions(ConcurrentHashMap<String, Object> concurrentHashMap) {
        ConcurrentHashMap<String, Object> concurrentHashMap2 = new ConcurrentHashMap<>();
        concurrentHashMap2.putAll(concurrentHashMap);
        this.mOptions = concurrentHashMap2;
        return this;
    }

    public final RETURN_TYPE setSdkShellClassLoader(ClassLoader classLoader) {
        this.mShellCL = classLoader;
        return this;
    }

    public final RETURN_TYPE setUCM(C13194bt c13194bt) {
        this.mUCM = c13194bt;
        return this;
    }

    public RETURN_TYPE setup(String str, Object obj) {
        if (obj == null) {
            this.mOptions.remove(str);
            return this;
        }
        this.mOptions.put(str, obj);
        return this;
    }

    public UCSubSetupTask() {
        super((Runnable) null);
        this.mOptions = new ConcurrentHashMap<>();
    }
}
