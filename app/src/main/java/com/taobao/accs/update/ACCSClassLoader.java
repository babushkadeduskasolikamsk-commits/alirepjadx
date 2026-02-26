package com.taobao.accs.update;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import dalvik.system.DexClassLoader;
import java.io.File;

/* loaded from: classes.dex */
public class ACCSClassLoader {
    private static final String TAG = "ACCSClassLoader";
    private static ACCSClassLoader sInstance;
    private Context mContext;
    private ClassLoader mClassLoader = null;
    private boolean dexOpting = false;

    /* loaded from: classes5.dex */
    public static class InnerClassLoader extends DexClassLoader {
        private ClassLoader contextClassLoader;

        public InnerClassLoader(String str, String str2, String str3, ClassLoader classLoader) {
            super(str, str2, str3, classLoader.getParent());
            this.contextClassLoader = classLoader;
        }

        @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
        public Class<?> findClass(String str) throws ClassNotFoundException {
            try {
                return super.findClass(str);
            } catch (Exception unused) {
                return this.contextClassLoader.loadClass(str);
            }
        }

        @Override // dalvik.system.BaseDexClassLoader
        public String toString() {
            return "ACCSClassLoader$InnerClassLoader$" + hashCode();
        }
    }

    private synchronized void dexopt(final String str, final String str2) {
        if (this.dexOpting) {
            ALog.m46593d(TAG, "dexOpting, exit", new Object[0]);
        } else {
            this.dexOpting = true;
            new Thread() { // from class: com.taobao.accs.update.ACCSClassLoader.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    new InnerClassLoader(str, str2, null, ACCSClassLoader.class.getClassLoader());
                    ALog.m46593d(ACCSClassLoader.TAG, "dexOpt done", new Object[0]);
                    ACCSClassLoader.this.dexOpting = false;
                    SharedPreferences.Editor editorEdit = ACCSClassLoader.this.mContext.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                    editorEdit.putBoolean(Constants.SP_KEY_UPDATE_DONE, true);
                    editorEdit.apply();
                }
            }.start();
        }
    }

    public static synchronized ACCSClassLoader getInstance() {
        try {
            if (sInstance == null) {
                sInstance = new ACCSClassLoader();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sInstance;
    }

    public synchronized ClassLoader getClassLoader(Context context) {
        if (context != null) {
            try {
                this.mContext = context;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.mClassLoader == null) {
            ALog.m46593d(TAG, "create new class loader", new Object[0]);
            SharedPreferences sharedPreferences = context.getSharedPreferences(Constants.SP_FILE_NAME, 0);
            String string = sharedPreferences.getString(Constants.SP_KEY_UPDATE_FOLDER, null);
            ALog.m46593d(TAG, "baseUpdateFolder:" + string, new Object[0]);
            if (string != null) {
                File dir = context.getDir(string, 0);
                if (dir.exists() && dir.isDirectory()) {
                    File file = new File(dir, Constants.UPDATE_DEX_FILE);
                    if (file.exists() && file.isFile() && sharedPreferences.getInt(Constants.SP_KEY_UPDATE_VERSION, Constants.SDK_VERSION_CODE) > 221) {
                        if (sharedPreferences.getBoolean(Constants.SP_KEY_UPDATE_DONE, false)) {
                            ALog.m46593d(TAG, "dexopt already done", new Object[0]);
                            this.mClassLoader = new InnerClassLoader(file.getAbsolutePath(), dir.getAbsolutePath(), new File(dir.getParentFile(), "lib").getAbsolutePath(), ACCSClassLoader.class.getClassLoader());
                        } else {
                            ALog.m46593d(TAG, "try dexopt", new Object[0]);
                            dexopt(file.getAbsolutePath(), dir.getAbsolutePath());
                        }
                    }
                }
            }
        }
        if (this.mClassLoader == null) {
            ALog.m46593d(TAG, "get defalut class loader", new Object[0]);
            this.mClassLoader = ACCSClassLoader.class.getClassLoader();
        }
        return this.mClassLoader;
    }

    public synchronized ClassLoader getClassLoader() {
        try {
            if (this.mClassLoader == null) {
                ALog.m46593d(TAG, "getClassLoader", new Object[0]);
                this.mClassLoader = ACCSClassLoader.class.getClassLoader();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.mClassLoader;
    }
}
