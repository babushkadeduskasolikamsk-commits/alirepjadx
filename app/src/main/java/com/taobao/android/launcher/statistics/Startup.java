package com.taobao.android.launcher.statistics;

import android.content.Context;
import android.util.Log;
import com.taobao.android.job.core.task.ExecutionSummary;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class Startup {

    public static final class Lazy {
        private static Startup instance;

        public static Startup getInstance() {
            if (instance == null) {
                setInstance(new StartupDefaultImpl());
            }
            return instance;
        }

        public static void setInstance(Startup startup) {
            if (instance != null) {
                Log.e("Statistics: Startup ", "Implementation Already Set");
                return;
            }
            synchronized (Lazy.class) {
                try {
                    if (instance == null) {
                        instance = startup;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public abstract void addJank(int i11, long j11);

    public abstract void addStage(String str, ExecutionSummary executionSummary, Map<String, ExecutionSummary> map);

    public abstract void dump(Context context);

    public abstract void start();

    public abstract void submit(Context context);

    public abstract void teardown();
}
