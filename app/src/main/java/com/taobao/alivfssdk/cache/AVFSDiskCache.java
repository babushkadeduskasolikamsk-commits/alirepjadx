package com.taobao.alivfssdk.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.alivfsadapter.AVFSAdapterManager;
import com.taobao.alivfsadapter.AVFSSDKAppMonitor;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.alivfssdk.fresco.binaryresource.BinaryResource;
import com.taobao.alivfssdk.fresco.cache.common.CacheErrorLogger;
import com.taobao.alivfssdk.fresco.cache.common.CacheEvent;
import com.taobao.alivfssdk.fresco.cache.common.CacheEventListener;
import com.taobao.alivfssdk.fresco.cache.common.CacheKey;
import com.taobao.alivfssdk.fresco.cache.common.NoEncryptionKey;
import com.taobao.alivfssdk.fresco.cache.common.PairCacheKey;
import com.taobao.alivfssdk.fresco.cache.common.WriterCallback;
import com.taobao.alivfssdk.fresco.cache.common.WriterCallbacks;
import com.taobao.alivfssdk.fresco.cache.disk.DiskStorage;
import com.taobao.alivfssdk.fresco.cache.disk.DiskStorageCache;
import com.taobao.alivfssdk.fresco.cache.disk.FileCache;
import com.taobao.alivfssdk.utils.AVFSCacheLog;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.OutputStream;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes5.dex */
public class AVFSDiskCache extends AVFSBaseCache implements CacheEventListener, CacheErrorLogger {
    private static final String TAG = "AVFSCache";
    private final AVFSCache mCaches;
    private final FileCache mFileCache;
    private LruCache<CacheKey, byte[]> mMemoryCache;
    private final String mType;

    public static class ObjectInputStream extends java.io.ObjectInputStream {
        private final ClassLoader mClassLoader;

        public ObjectInputStream(InputStream inputStream, ClassLoader classLoader) throws IOException {
            super(inputStream);
            this.mClassLoader = classLoader;
        }

        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
            try {
                return super.resolveClass(objectStreamClass);
            } catch (ClassNotFoundException unused) {
                return Class.forName(objectStreamClass.getName(), false, this.mClassLoader);
            }
        }
    }

    public AVFSDiskCache(@NonNull AVFSCache aVFSCache, String str, DiskStorage diskStorage, DiskStorageCache.Params params, int i11) {
        this.mCaches = aVFSCache;
        this.mType = str;
        this.mFileCache = new DiskStorageCache(diskStorage, null, params, this, this, null, AVFSCacheManager.getInstance().getContext(), Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.taobao.alivfssdk.cache.AVFSDiskCache.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "AVFSDiskCache #" + AVFSDiskCache.this.mCaches.getModuleName());
            }
        }));
        if (i11 > 0) {
            this.mMemoryCache = new HotEndLruCache<CacheKey, byte[]>(i11, 0.2f) { // from class: com.taobao.alivfssdk.cache.AVFSDiskCache.2
                @Override // com.taobao.alivfssdk.cache.HotEndLruCache
                public int getSize(byte[] bArr) {
                    return bArr.length;
                }
            };
        }
    }

    private void onHitMemoryCache(@NonNull String str, String str2, boolean z11) {
        AVFSSDKAppMonitor cacheMonitor = AVFSAdapterManager.getInstance().getCacheMonitor();
        if (cacheMonitor != null) {
            cacheMonitor.hitMemoryCacheForModule(this.mCaches.getModuleName(), z11);
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void clearMemCache() {
        LruCache<CacheKey, byte[]> lruCache = this.mMemoryCache;
        if (lruCache != null) {
            lruCache.clear();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        clearMemCache();
        FileCache fileCache = this.mFileCache;
        if (fileCache != null) {
            fileCache.close();
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean containObjectForKey(@NonNull String str, int i11) {
        return containObjectForKey(str, (String) null, i11);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public List<String> extendsKeysForKey(@NonNull String str) {
        PairCacheKey pairCacheKey = new PairCacheKey(str, null);
        System.currentTimeMillis();
        try {
            List<String> catalogs = this.mFileCache.getCatalogs(pairCacheKey);
            System.currentTimeMillis();
            return catalogs;
        } catch (Exception e11) {
            AVFSCacheLog.m46602e(TAG, e11, new Object[0]);
            return null;
        }
    }

    @NonNull
    public MonitorCacheEvent.Builder getEvenBuilder(String str) {
        return MonitorCacheEvent.newBuilder(this.mCaches.getModuleName(), this.mType, this.mMemoryCache != null).operation(str);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public InputStream inputStreamForKey(@NonNull String str, String str2) {
        if (str == null) {
            return null;
        }
        PairCacheKey pairCacheKey = new PairCacheKey(str, str2);
        System.currentTimeMillis();
        try {
            BinaryResource resource = this.mFileCache.getResource(pairCacheKey);
            System.currentTimeMillis();
            if (resource != null) {
                AVFSCacheLog.m46601d(TAG, "- inputStreamForKey: moduleName=" + this.mCaches.getModuleName() + ", key1=" + str + ", key2=" + str2);
                return resource.openStream();
            }
        } catch (IOException e11) {
            AVFSCacheLog.m46602e(TAG, e11, new Object[0]);
        }
        return null;
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public Set<String> keySet() {
        try {
            Collection<DiskStorage.Entry> entries = this.mFileCache.getEntries();
            HashSet hashSet = new HashSet(entries.size());
            Iterator<DiskStorage.Entry> it = entries.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getId());
            }
            return hashSet;
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public long lengthForKey(String str, String str2) {
        if (str == null) {
            return -1L;
        }
        BinaryResource resource = this.mFileCache.getResource(new PairCacheKey(str, str2));
        if (resource != null) {
            return resource.size();
        }
        return -1L;
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheErrorLogger
    public void logError(CacheErrorLogger.CacheErrorCategory cacheErrorCategory, String str, String str2, @Nullable Throwable th2) {
        AVFSCacheLog.m46602e(TAG, th2, new Object[0]);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    @Nullable
    public <T> T objectForKey(@NonNull String str, String str2) {
        return (T) objectForKey(str, str2, (Class) null);
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public boolean onEviction(CacheEvent cacheEvent) {
        return false;
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onHit(CacheEvent cacheEvent) {
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onMiss(CacheEvent cacheEvent) {
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onReadException(CacheEvent cacheEvent) {
        AVFSSDKAppMonitor cacheMonitor = AVFSAdapterManager.getInstance().getCacheMonitor();
        if (cacheMonitor != null) {
            cacheMonitor.writeEvent(getEvenBuilder("read").errorCode(-2).errorMessage(cacheEvent.getException().getMessage()).build());
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onRemoveSuccess(CacheEvent cacheEvent) {
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onWriteAttempt(CacheEvent cacheEvent) {
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onWriteException(CacheEvent cacheEvent) {
        AVFSSDKAppMonitor cacheMonitor = AVFSAdapterManager.getInstance().getCacheMonitor();
        if (cacheMonitor != null) {
            cacheMonitor.writeEvent(getEvenBuilder("write").errorCode(-2).errorMessage(cacheEvent.getException().getMessage()).build());
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.common.CacheEventListener
    public void onWriteSuccess(CacheEvent cacheEvent) {
        AVFSSDKAppMonitor cacheMonitor = AVFSAdapterManager.getInstance().getCacheMonitor();
        if (cacheMonitor != null) {
            cacheMonitor.writeEvent(getEvenBuilder("write").diskTime(cacheEvent.getElapsed()).build());
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean removeAllObject() {
        LruCache<CacheKey, byte[]> lruCache = this.mMemoryCache;
        if (lruCache != null) {
            lruCache.clear();
        }
        this.mFileCache.clearAll();
        return true;
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean removeObjectForKey(@NonNull String str, int i11) {
        return removeObjectForKey(str, (String) null, i11);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean setObjectForKey(@NonNull String str, String str2, final Object obj, int i11) {
        if (str == null) {
            return false;
        }
        if (obj == null) {
            return removeObjectForKey(str, str2);
        }
        final CacheKey noEncryptionKey = i11 == 268435456 ? new NoEncryptionKey(str) : new PairCacheKey(str, str2);
        try {
            this.mFileCache.insert(noEncryptionKey, new WriterCallback() { // from class: com.taobao.alivfssdk.cache.AVFSDiskCache.4
                @Override // com.taobao.alivfssdk.fresco.cache.common.WriterCallback
                public OutputStream write(OutputStream outputStream) throws IOException {
                    ObjectOutputStream objectOutputStream = AVFSDiskCache.this.mMemoryCache != null ? new ObjectOutputStream(new BufferedOutputStream(outputStream) { // from class: com.taobao.alivfssdk.cache.AVFSDiskCache.4.1
                        private final ByteArrayOutputStream mByteArrayOutputStream = new ByteArrayOutputStream();

                        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                        public void close() throws IOException {
                            AVFSDiskCache.this.mMemoryCache.put(noEncryptionKey, this.mByteArrayOutputStream.toByteArray());
                            super.close();
                        }

                        @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
                        public synchronized void write(byte[] bArr, int i12, int i13) throws IOException {
                            this.mByteArrayOutputStream.write(bArr, i12, i13);
                            super.write(bArr, i12, i13);
                        }

                        @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
                        public synchronized void write(int i12) throws IOException {
                            this.mByteArrayOutputStream.write(i12);
                            super.write(i12);
                        }
                    }) : new ObjectOutputStream(new BufferedOutputStream(outputStream));
                    objectOutputStream.writeObject(obj);
                    return objectOutputStream;
                }
            });
            return true;
        } catch (Exception e11) {
            AVFSCacheLog.m46602e(TAG, e11, new Object[0]);
            return false;
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean setStreamForKey(@NonNull String str, String str2, @NonNull InputStream inputStream, int i11) {
        if (str == null) {
            return false;
        }
        PairCacheKey pairCacheKey = new PairCacheKey(str, str2);
        try {
            System.currentTimeMillis();
            this.mFileCache.insert(pairCacheKey, WriterCallbacks.from(inputStream));
            System.currentTimeMillis();
            return true;
        } catch (Exception e11) {
            AVFSCacheLog.m46602e(TAG, e11, new Object[0]);
            return false;
        }
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean containObjectForKey(@NonNull String str, String str2) {
        return containObjectForKey(str, str2, 0);
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0059: MOVE (r8 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:25:0x0059 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0170 A[EXC_TOP_SPLITTER, PHI: r11 r19
  0x0170: PHI (r11v4 com.taobao.alivfssdk.cache.AVFSDiskCache$ObjectInputStream) = 
  (r11v3 com.taobao.alivfssdk.cache.AVFSDiskCache$ObjectInputStream)
  (r11v5 com.taobao.alivfssdk.cache.AVFSDiskCache$ObjectInputStream)
 binds: [B:80:0x016e, B:87:0x019f] A[DONT_GENERATE, DONT_INLINE]
  0x0170: PHI (r19v5 T) = (r19v4 T), (r19v7 T) binds: [B:80:0x016e, B:87:0x019f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0150 A[Catch: all -> 0x0058, TryCatch #13 {all -> 0x0058, blocks: (B:23:0x0054, B:32:0x006a, B:34:0x0072, B:36:0x007a, B:38:0x0080, B:54:0x00ad, B:61:0x00c9, B:62:0x00cd, B:63:0x00d1, B:65:0x00e3, B:69:0x00fb, B:70:0x011d, B:72:0x011f, B:73:0x0141, B:76:0x0146, B:78:0x0150, B:79:0x0168, B:83:0x0174, B:85:0x017e, B:86:0x0199), top: B:107:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017e A[Catch: all -> 0x0058, TryCatch #13 {all -> 0x0058, blocks: (B:23:0x0054, B:32:0x006a, B:34:0x0072, B:36:0x007a, B:38:0x0080, B:54:0x00ad, B:61:0x00c9, B:62:0x00cd, B:63:0x00d1, B:65:0x00e3, B:69:0x00fb, B:70:0x011d, B:72:0x011f, B:73:0x0141, B:76:0x0146, B:78:0x0150, B:79:0x0168, B:83:0x0174, B:85:0x017e, B:86:0x0199), top: B:107:0x000f }] */
    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T objectForKey(@androidx.annotation.NonNull java.lang.String r17, java.lang.String r18, java.lang.Class<T> r19, int r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.alivfssdk.cache.AVFSDiskCache.objectForKey(java.lang.String, java.lang.String, java.lang.Class, int):java.lang.Object");
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean removeObjectForKey(@NonNull String str, String str2) {
        return removeObjectForKey(str, str2, 0);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean containObjectForKey(@NonNull String str, String str2, int i11) {
        CacheKey pairCacheKey;
        if (str == null) {
            return false;
        }
        if (i11 == 268435456) {
            pairCacheKey = new NoEncryptionKey(str);
        } else {
            pairCacheKey = new PairCacheKey(str, str2);
        }
        return this.mFileCache.hasKey(pairCacheKey);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean removeObjectForKey(@NonNull String str, String str2, int i11) {
        CacheKey pairCacheKey;
        if (str == null) {
            return false;
        }
        if (i11 == 268435456) {
            pairCacheKey = new NoEncryptionKey(str);
        } else {
            pairCacheKey = new PairCacheKey(str, str2);
        }
        LruCache<CacheKey, byte[]> lruCache = this.mMemoryCache;
        if (lruCache != null) {
            lruCache.remove(pairCacheKey);
        }
        return this.mFileCache.remove(pairCacheKey);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    @Nullable
    public <T> T objectForKey(@NonNull String str, String str2, Class<T> cls) {
        return (T) objectForKey(str, str2, cls, 0);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    @Nullable
    public <T> T objectForKey(@NonNull String str, int i11) {
        return (T) objectForKey(str, (String) null, (Class) null, i11);
    }
}
