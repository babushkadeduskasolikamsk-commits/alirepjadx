package com.taobao.alivfssdk.cache;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.C1401o;
import com.taobao.alivfsadapter.AVFSAdapterManager;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.alivfssdk.utils.AVFSCacheLog;
import com.taobao.alivfssdk.utils.IoUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class AVFSCacheManager {
    private static final int AVFS_MAX_CACHE_NUMBER = 5;
    private static final String TAG = "AVFSCacheManager";
    private static volatile AVFSCacheManager sInstance;
    private final C1401o mCaches;
    private final ConcurrentHashMap<String, AVFSCacheConfig> mConfigs = new ConcurrentHashMap<>();
    private final Context mContext;

    public AVFSCacheManager() {
        Application application = AVFSAdapterManager.getInstance().getApplication();
        Context applicationContext = application.getApplicationContext();
        if (applicationContext == null) {
            this.mContext = application;
        } else {
            this.mContext = applicationContext;
        }
        this.mCaches = new C1401o(5) { // from class: com.taobao.alivfssdk.cache.AVFSCacheManager.1
            @Override // androidx.collection.C1401o
            public void entryRemoved(boolean z11, String str, AVFSCache aVFSCache, AVFSCache aVFSCache2) {
            }
        };
    }

    @NonNull
    private AVFSCache createCache(File file, String str) {
        AVFSCache aVFSCache;
        synchronized (this.mCaches) {
            try {
                aVFSCache = (AVFSCache) this.mCaches.get(str);
                if (aVFSCache == null) {
                    aVFSCache = new AVFSCache(str, file == null ? null : new File(file, str));
                    AVFSCacheConfig aVFSCacheConfig = this.mConfigs.get(str);
                    if (aVFSCacheConfig != null) {
                        aVFSCache.moduleConfig(aVFSCacheConfig);
                    }
                    this.mCaches.put(str, aVFSCache);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVFSCache;
    }

    public static AVFSCacheManager getInstance() {
        if (sInstance == null) {
            synchronized (AVFSCacheManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AVFSCacheManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Nullable
    public AVFSCache cacheForModule(@NonNull String str) {
        File rootDir;
        if (str == null) {
            throw new IllegalArgumentException("moduleName cannot be null");
        }
        try {
            rootDir = getRootDir();
        } catch (IOException e11) {
            AVFSCacheLog.m46602e(TAG, e11, new Object[0]);
            rootDir = null;
        }
        return createCache(rootDir, str);
    }

    public AVFSCache defaultCache() {
        return cacheForModule(AVFSCacheConstants.AVFS_DEFAULT_MODULE_NAME);
    }

    public C1401o getCaches() {
        return this.mCaches;
    }

    public Context getContext() {
        return this.mContext;
    }

    public File getRootDir() throws IOException {
        try {
            return getRootDir(true);
        } catch (IOException e11) {
            AVFSCacheLog.m46602e(TAG, e11, new Object[0]);
            return getRootDir(false);
        }
    }

    public void putConfigs(@NonNull Map<? extends String, ? extends AVFSCacheConfig> map) {
        this.mConfigs.putAll(map);
    }

    public void removeCacheForModule(@NonNull String str) {
        if (str == null) {
            throw new IllegalArgumentException("moduleName cannot be null");
        }
        synchronized (this.mCaches) {
            try {
                AVFSCache aVFSCache = (AVFSCache) this.mCaches.remove(str);
                if (aVFSCache == null) {
                    return;
                }
                aVFSCache.clearAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public File getRootDir(boolean z11) throws IOException {
        if (z11) {
            try {
                File externalFilesDir = this.mContext.getExternalFilesDir("AVFSCache");
                if (externalFilesDir != null) {
                    return externalFilesDir;
                }
                throw new IOException("Couldn't create directory AVFSCache");
            } catch (Exception e11) {
                throw new IOException(e11);
            }
        }
        File file = new File(this.mContext.getFilesDir(), "AVFSCache");
        IoUtils.ensureDirectory(file);
        return file;
    }

    @NonNull
    public AVFSCache cacheForModule(@NonNull String str, boolean z11) {
        File rootDir;
        if (str != null) {
            try {
                rootDir = getRootDir(z11);
            } catch (IOException e11) {
                AVFSCacheLog.m46602e(TAG, e11, new Object[0]);
                rootDir = null;
            }
            return createCache(rootDir, str);
        }
        throw new IllegalArgumentException("moduleName cannot be null");
    }
}
