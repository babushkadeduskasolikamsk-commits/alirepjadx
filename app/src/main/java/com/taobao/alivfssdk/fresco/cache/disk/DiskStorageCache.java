package com.taobao.alivfssdk.fresco.cache.disk;

import android.content.Context;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import com.taobao.alivfssdk.config.AliVfsConfig;
import com.taobao.alivfssdk.fresco.binaryresource.BinaryResource;
import com.taobao.alivfssdk.fresco.cache.common.CacheErrorLogger;
import com.taobao.alivfssdk.fresco.cache.common.CacheEventListener;
import com.taobao.alivfssdk.fresco.cache.common.CacheKey;
import com.taobao.alivfssdk.fresco.cache.common.MultiCacheKey;
import com.taobao.alivfssdk.fresco.cache.common.NoEncryptionKey;
import com.taobao.alivfssdk.fresco.cache.common.WriterCallback;
import com.taobao.alivfssdk.fresco.cache.disk.DiskStorage;
import com.taobao.alivfssdk.fresco.common.disk.DiskTrimmable;
import com.taobao.alivfssdk.fresco.common.disk.DiskTrimmableRegistry;
import com.taobao.alivfssdk.fresco.common.internal.VisibleForTesting;
import com.taobao.alivfssdk.fresco.common.statfs.StatFsHelper;
import com.taobao.alivfssdk.fresco.common.util.SecureHashUtil;
import com.taobao.alivfssdk.utils.AVFSCacheLog;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

@ThreadSafe
/* loaded from: classes5.dex */
public class DiskStorageCache implements FileCache, DiskTrimmable {
    private static final String SHARED_PREFS_FILENAME_PREFIX = "disk_entries_list";
    public static final int START_OF_VERSIONING = 1;
    private static final String TAG = "DiskStorageCache";
    private static final double TRIMMING_LOWER_BOUND = 0.02d;
    private static final long UNINITIALIZED = -1;
    private final CacheErrorLogger mCacheErrorLogger;
    private final CacheEventListener mCacheEventListener;

    @GuardedBy
    private long mCacheSizeLastUpdateTime;
    private long mCacheSizeLimit;
    private final long mCacheSizeLimitMinimum;
    private final CacheStats mCacheStats;
    private long mDefaultCacheSizeLimit;
    private final EntryEvictionComparatorSupplier mEntryEvictionComparatorSupplier;
    private final long mLowDiskSpaceCacheSizeLimit;

    @GuardedBy
    @VisibleForTesting
    final Set<String> mResourceIndex;
    private final StatFsHelper mStatFsHelper;
    private final DiskStorage mStorage;
    private static final long FUTURE_TIMESTAMP_THRESHOLD_MS = TimeUnit.HOURS.toMillis(2);
    private static final long FILECACHE_SIZE_UPDATE_PERIOD_MS = TimeUnit.MINUTES.toMillis(30);
    private final CountDownLatch mCountDownLatch = new CountDownLatch(1);
    private final Object mLock = new Object();

    @VisibleForTesting
    public static class CacheStats {
        private boolean mInitialized = false;
        private long mSize = -1;
        private long mCount = -1;

        public synchronized long getCount() {
            return this.mCount;
        }

        public synchronized long getSize() {
            return this.mSize;
        }

        public synchronized void increment(long j11, long j12) {
            if (this.mInitialized) {
                this.mSize += j11;
                this.mCount += j12;
            }
        }

        public synchronized boolean isInitialized() {
            return this.mInitialized;
        }

        public synchronized void reset() {
            this.mInitialized = false;
            this.mCount = -1L;
            this.mSize = -1L;
        }

        public synchronized void set(long j11, long j12) {
            this.mCount = j12;
            this.mSize = j11;
            this.mInitialized = true;
        }
    }

    public static class Params {
        public final long mCacheSizeLimitMinimum;
        public final long mDefaultCacheSizeLimit;
        public final long mLowDiskSpaceCacheSizeLimit;

        public Params(long j11, long j12, long j13) {
            this.mCacheSizeLimitMinimum = j11;
            this.mLowDiskSpaceCacheSizeLimit = j12;
            this.mDefaultCacheSizeLimit = j13;
        }
    }

    public DiskStorageCache(DiskStorage diskStorage, EntryEvictionComparatorSupplier entryEvictionComparatorSupplier, Params params, CacheEventListener cacheEventListener, CacheErrorLogger cacheErrorLogger, @Nullable DiskTrimmableRegistry diskTrimmableRegistry, final Context context, ExecutorService executorService) {
        this.mLowDiskSpaceCacheSizeLimit = params.mLowDiskSpaceCacheSizeLimit;
        long j11 = params.mDefaultCacheSizeLimit;
        this.mDefaultCacheSizeLimit = j11;
        this.mCacheSizeLimit = j11;
        this.mStatFsHelper = StatFsHelper.getInstance();
        this.mStorage = diskStorage;
        this.mEntryEvictionComparatorSupplier = entryEvictionComparatorSupplier;
        this.mCacheSizeLastUpdateTime = -1L;
        this.mCacheEventListener = cacheEventListener;
        this.mCacheSizeLimitMinimum = params.mCacheSizeLimitMinimum;
        this.mCacheErrorLogger = cacheErrorLogger;
        this.mCacheStats = new CacheStats();
        if (diskTrimmableRegistry != null) {
            diskTrimmableRegistry.registerDiskTrimmable(this);
        }
        this.mResourceIndex = new HashSet();
        executorService.execute(new Runnable() { // from class: com.taobao.alivfssdk.fresco.cache.disk.DiskStorageCache.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (DiskStorageCache.this.mLock) {
                    DiskStorageCache.this.maybeUpdateFileCacheSize();
                    DiskStorageCache.maybeDeleteSharedPreferencesFile(context, DiskStorageCache.this.mStorage.getStorageName());
                }
                DiskStorageCache.this.mCountDownLatch.countDown();
            }
        });
    }

    private BinaryResource endInsert(DiskStorage.Inserter inserter, CacheKey cacheKey, String str) throws IOException {
        BinaryResource binaryResourceCommit;
        synchronized (this.mLock) {
            binaryResourceCommit = inserter.commit(cacheKey, cacheKey);
            this.mResourceIndex.add(str);
            this.mCacheStats.increment(binaryResourceCommit.size(), 1L);
        }
        return binaryResourceCommit;
    }

    @GuardedBy
    private void evictAboveSize(long j11, CacheEventListener.EvictionReason evictionReason) throws IOException {
        try {
            Collection<DiskStorage.Entry> sortedEntries = getSortedEntries(this.mStorage.getEntries());
            long size = this.mCacheStats.getSize();
            long j12 = size - j11;
            int i11 = 0;
            long j13 = 0;
            for (DiskStorage.Entry entry : sortedEntries) {
                if (j13 > j12) {
                    break;
                }
                long jRemove = this.mStorage.remove(entry);
                this.mResourceIndex.remove(entry.getId());
                if (jRemove > 0) {
                    i11++;
                    j13 += jRemove;
                    CacheEventListener cacheEventListener = this.mCacheEventListener;
                    if (cacheEventListener != null) {
                        cacheEventListener.onEviction(new SettableCacheEvent().setResourceId(entry.getId()).setEvictionReason(evictionReason).setItemSize(jRemove).setCacheSize(size - j13).setCacheLimit(j11));
                    }
                }
            }
            this.mCacheStats.increment(-j13, -i11);
            this.mStorage.purgeUnexpectedResources();
        } catch (IOException e11) {
            this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "evictAboveSize: " + e11.getMessage(), e11);
            throw e11;
        }
    }

    @VisibleForTesting
    public static String getFirstResourceId(CacheKey cacheKey) {
        try {
            return cacheKey instanceof MultiCacheKey ? secureHashKey(((MultiCacheKey) cacheKey).getCacheKeys().get(0)) : cacheKey instanceof NoEncryptionKey ? cacheKey.toString() : secureHashKey(cacheKey);
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException(e11);
        }
    }

    private static List<String> getResourceIds(CacheKey cacheKey) {
        try {
            ArrayList arrayList = new ArrayList();
            if (!(cacheKey instanceof MultiCacheKey)) {
                if (cacheKey instanceof NoEncryptionKey) {
                    arrayList.add(cacheKey.toString());
                    return arrayList;
                }
                arrayList.add(secureHashKey(cacheKey));
                return arrayList;
            }
            List<CacheKey> cacheKeys = ((MultiCacheKey) cacheKey).getCacheKeys();
            for (int i11 = 0; i11 < cacheKeys.size(); i11++) {
                arrayList.add(secureHashKey(cacheKeys.get(i11)));
            }
            return arrayList;
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException(e11);
        }
    }

    private Collection<DiskStorage.Entry> getSortedEntries(Collection<DiskStorage.Entry> collection) {
        if (this.mEntryEvictionComparatorSupplier == null) {
            return collection;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + FUTURE_TIMESTAMP_THRESHOLD_MS;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        for (DiskStorage.Entry entry : collection) {
            if (entry.getTimestamp() > jCurrentTimeMillis) {
                arrayList.add(entry);
            } else {
                arrayList2.add(entry);
            }
        }
        Collections.sort(arrayList2, this.mEntryEvictionComparatorSupplier.get());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void maybeDeleteSharedPreferencesFile(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(applicationContext.getFilesDir().getParent());
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("shared_prefs");
        sb2.append(str2);
        sb2.append(SHARED_PREFS_FILENAME_PREFIX);
        sb2.append(str);
        File file = new File(sb2.toString() + ".xml");
        try {
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
            AVFSCacheLog.m46603e(TAG, "Fail to delete SharedPreference from file system. ");
        }
    }

    private void maybeEvictFilesInCacheDir() throws IOException {
        synchronized (this.mLock) {
            try {
                boolean zMaybeUpdateFileCacheSize = maybeUpdateFileCacheSize();
                updateFileCacheSizeLimit();
                long size = this.mCacheStats.getSize();
                if (size > this.mCacheSizeLimit && !zMaybeUpdateFileCacheSize) {
                    this.mCacheStats.reset();
                    maybeUpdateFileCacheSize();
                }
                if (size > this.mCacheSizeLimit) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j11 = (this.mCacheSizeLimit * 9) / 10;
                    evictAboveSize(j11, CacheEventListener.EvictionReason.CACHE_FULL);
                    AVFSCacheLog.m46601d(TAG, "- evictAboveSize: desiredSize=" + j11 + ", elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy
    public boolean maybeUpdateFileCacheSize() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mCacheStats.isInitialized()) {
            long j11 = this.mCacheSizeLastUpdateTime;
            if (j11 != -1 && jCurrentTimeMillis - j11 <= FILECACHE_SIZE_UPDATE_PERIOD_MS) {
                return false;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        maybeUpdateFileCacheSizeAndIndex();
        AVFSCacheLog.m46601d(TAG, "- maybeUpdateFileCacheSizeAndIndex: now=" + jCurrentTimeMillis + ", elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis2) + "ms, thread=" + Thread.currentThread());
        this.mCacheSizeLastUpdateTime = jCurrentTimeMillis;
        return true;
    }

    @GuardedBy
    private void maybeUpdateFileCacheSizeAndIndex() {
        long j11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j12 = FUTURE_TIMESTAMP_THRESHOLD_MS + jCurrentTimeMillis;
        Set<String> hashSet = this.mResourceIndex.isEmpty() ? this.mResourceIndex : new HashSet<>();
        try {
            long size = 0;
            boolean z11 = false;
            long jMax = -1;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            for (DiskStorage.Entry entry : this.mStorage.getEntries()) {
                i11++;
                size += entry.getSize();
                if (entry.getTimestamp() > j12) {
                    i12++;
                    j11 = jCurrentTimeMillis;
                    int size2 = (int) (i13 + entry.getSize());
                    jMax = Math.max(entry.getTimestamp() - j11, jMax);
                    i13 = size2;
                    z11 = true;
                } else {
                    j11 = jCurrentTimeMillis;
                    hashSet.add(entry.getId());
                }
                jCurrentTimeMillis = j11;
            }
            if (z11) {
                this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.READ_INVALID_ENTRY, TAG, "Future timestamp found in " + i12 + " files , with a total size of " + i13 + " bytes, and a maximum time delta of " + jMax + "ms", null);
            }
            long j13 = i11;
            if (this.mCacheStats.getCount() == j13 && this.mCacheStats.getSize() == size) {
                return;
            }
            Set<String> set = this.mResourceIndex;
            if (set != hashSet) {
                set.clear();
                this.mResourceIndex.addAll(hashSet);
            }
            this.mCacheStats.set(size, j13);
        } catch (IOException e11) {
            this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, TAG, "calcFileCacheSize: " + e11.getMessage(), e11);
        }
    }

    private static String secureHashKey(CacheKey cacheKey) throws UnsupportedEncodingException {
        return AliVfsConfig.getInstance().useKeyEncryption() ? SecureHashUtil.makeSHA1HashBase64(cacheKey.toString().getBytes(Constants.ENCODING)) : cacheKey.toString();
    }

    private DiskStorage.Inserter startInsert(String str, CacheKey cacheKey) throws IOException {
        maybeEvictFilesInCacheDir();
        return this.mStorage.insert(str, cacheKey, cacheKey);
    }

    private void trimBy(double d11) {
        synchronized (this.mLock) {
            try {
                this.mCacheStats.reset();
                maybeUpdateFileCacheSize();
                long size = this.mCacheStats.getSize();
                evictAboveSize(size - ((long) (d11 * size)), CacheEventListener.EvictionReason.CACHE_MANAGER_TRIMMED);
            } catch (IOException e11) {
                this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "trimBy: " + e11.getMessage(), e11);
            }
        }
    }

    @GuardedBy
    private void updateFileCacheSizeLimit() {
        if (this.mStatFsHelper.testLowDiskSpace(this.mStorage.isExternal() ? StatFsHelper.StorageType.EXTERNAL : StatFsHelper.StorageType.INTERNAL, this.mDefaultCacheSizeLimit - this.mCacheStats.getSize())) {
            this.mCacheSizeLimit = this.mLowDiskSpaceCacheSizeLimit;
        } else {
            this.mCacheSizeLimit = this.mDefaultCacheSizeLimit;
        }
    }

    @VisibleForTesting
    public void awaitIndex() throws InterruptedException {
        try {
            this.mCountDownLatch.await();
        } catch (InterruptedException unused) {
            AVFSCacheLog.m46603e(TAG, "Memory Index is not ready yet. ");
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public void clearAll() {
        synchronized (this.mLock) {
            try {
                this.mStorage.clearAll();
                this.mResourceIndex.clear();
            } catch (IOException e11) {
                this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "clearAll: " + e11.getMessage(), e11);
            }
            this.mCacheStats.reset();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083 A[PHI: r9 r10
  0x0083: PHI (r9v5 int) = (r9v3 int), (r9v6 int) binds: [B:11:0x0052, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0083: PHI (r10v3 long) = (r10v1 long), (r10v4 long) binds: [B:11:0x0052, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long clearOldEntries(long r22) {
        /*
            r21 = this;
            r1 = r21
            java.lang.Object r2 = r1.mLock
            monitor-enter(r2)
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> La3
            com.taobao.alivfssdk.fresco.cache.disk.DiskStorage r0 = r1.mStorage     // Catch: java.lang.Throwable -> L7e java.io.IOException -> La3
            java.util.Collection r0 = r0.getEntries()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> La3
            com.taobao.alivfssdk.fresco.cache.disk.DiskStorageCache$CacheStats r7 = r1.mCacheStats     // Catch: java.lang.Throwable -> L7e java.io.IOException -> La3
            long r7 = r7.getSize()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> La3
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> La3
            r9 = 0
            r10 = 0
            r12 = 0
        L1e:
            boolean r14 = r0.hasNext()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            if (r14 == 0) goto L90
            java.lang.Object r14 = r0.next()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            com.taobao.alivfssdk.fresco.cache.disk.DiskStorage$Entry r14 = (com.taobao.alivfssdk.fresco.cache.disk.DiskStorage.Entry) r14     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            long r15 = r14.getTimestamp()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            long r15 = r5 - r15
            r17 = 0
            long r3 = java.lang.Math.abs(r15)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            r15 = r5
            r5 = 1
            long r3 = java.lang.Math.max(r5, r3)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            int r5 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r5 < 0) goto L86
            com.taobao.alivfssdk.fresco.cache.disk.DiskStorage r3 = r1.mStorage     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            long r3 = r3.remove(r14)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            java.util.Set<java.lang.String> r5 = r1.mResourceIndex     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            java.lang.String r6 = r14.getId()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            r5.remove(r6)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            int r5 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r5 <= 0) goto L83
            int r9 = r9 + 1
            long r10 = r10 + r3
            com.taobao.alivfssdk.fresco.cache.common.CacheEventListener r5 = r1.mCacheEventListener     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            if (r5 == 0) goto L83
            com.taobao.alivfssdk.fresco.cache.disk.SettableCacheEvent r6 = new com.taobao.alivfssdk.fresco.cache.disk.SettableCacheEvent     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            r6.<init>()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            java.lang.String r14 = r14.getId()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            com.taobao.alivfssdk.fresco.cache.disk.SettableCacheEvent r6 = r6.setResourceId(r14)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            com.taobao.alivfssdk.fresco.cache.common.CacheEventListener$EvictionReason r14 = com.taobao.alivfssdk.fresco.cache.common.CacheEventListener.EvictionReason.CONTENT_STALE     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            com.taobao.alivfssdk.fresco.cache.disk.SettableCacheEvent r6 = r6.setEvictionReason(r14)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            com.taobao.alivfssdk.fresco.cache.disk.SettableCacheEvent r3 = r6.setItemSize(r3)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            r19 = r7
            long r7 = r19 - r10
            com.taobao.alivfssdk.fresco.cache.disk.SettableCacheEvent r3 = r3.setCacheSize(r7)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            r5.onEviction(r3)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            goto L8c
        L7e:
            r0 = move-exception
            goto Lc9
        L80:
            r0 = move-exception
            r3 = r12
            goto La8
        L83:
            r19 = r7
            goto L8c
        L86:
            r19 = r7
            long r12 = java.lang.Math.max(r12, r3)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
        L8c:
            r5 = r15
            r7 = r19
            goto L1e
        L90:
            com.taobao.alivfssdk.fresco.cache.disk.DiskStorage r0 = r1.mStorage     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            r0.purgeUnexpectedResources()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            if (r9 <= 0) goto Lc7
            r1.maybeUpdateFileCacheSize()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            com.taobao.alivfssdk.fresco.cache.disk.DiskStorageCache$CacheStats r0 = r1.mCacheStats     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            long r3 = -r10
            int r5 = -r9
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            r0.increment(r3, r5)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
            goto Lc7
        La3:
            r0 = move-exception
            r17 = 0
            r3 = r17
        La8:
            com.taobao.alivfssdk.fresco.cache.common.CacheErrorLogger r5 = r1.mCacheErrorLogger     // Catch: java.lang.Throwable -> L7e
            com.taobao.alivfssdk.fresco.cache.common.CacheErrorLogger$CacheErrorCategory r6 = com.taobao.alivfssdk.fresco.cache.common.CacheErrorLogger.CacheErrorCategory.EVICTION     // Catch: java.lang.Throwable -> L7e
            java.lang.String r7 = "DiskStorageCache"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7e
            r8.<init>()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r9 = "clearOldEntries: "
            r8.append(r9)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r9 = r0.getMessage()     // Catch: java.lang.Throwable -> L7e
            r8.append(r9)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L7e
            r5.logError(r6, r7, r8, r0)     // Catch: java.lang.Throwable -> L7e
            r12 = r3
        Lc7:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7e
            return r12
        Lc9:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.alivfssdk.fresco.cache.disk.DiskStorageCache.clearOldEntries(long):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mStorage.close();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public List<String> getCatalogs(CacheKey cacheKey) {
        synchronized (this.mLock) {
            try {
                List<String> resourceIds = getResourceIds(cacheKey);
                if (resourceIds.size() <= 0) {
                    return null;
                }
                return this.mStorage.getCatalogs(resourceIds.get(0));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public long getCount() {
        return this.mCacheStats.getCount();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public DiskStorage.DiskDumpInfo getDumpInfo() throws IOException {
        return this.mStorage.getDumpInfo();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public Collection<DiskStorage.Entry> getEntries() throws IOException {
        return this.mStorage.getEntries();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public BinaryResource getResource(CacheKey cacheKey) {
        BinaryResource resource;
        AVFSCacheLog.m46601d(TAG, "- getResource: key=" + cacheKey + ", thread=" + Thread.currentThread());
        SettableCacheEvent cacheKey2 = new SettableCacheEvent().setCacheKey(cacheKey);
        try {
            synchronized (this.mLock) {
                try {
                    List<String> resourceIds = getResourceIds(cacheKey);
                    String str = null;
                    resource = null;
                    for (int i11 = 0; i11 < resourceIds.size(); i11++) {
                        str = resourceIds.get(i11);
                        cacheKey2.setResourceId(str);
                        resource = this.mStorage.getResource(str, cacheKey, cacheKey);
                        if (resource != null) {
                            break;
                        }
                    }
                    if (resource == null) {
                        CacheEventListener cacheEventListener = this.mCacheEventListener;
                        if (cacheEventListener != null) {
                            cacheEventListener.onMiss(cacheKey2);
                        }
                        this.mResourceIndex.remove(str);
                    } else {
                        CacheEventListener cacheEventListener2 = this.mCacheEventListener;
                        if (cacheEventListener2 != null) {
                            cacheEventListener2.onHit(cacheKey2);
                        }
                        this.mResourceIndex.add(str);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return resource;
        } catch (IOException e11) {
            this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, TAG, "getResource", e11);
            cacheKey2.setException(e11);
            CacheEventListener cacheEventListener3 = this.mCacheEventListener;
            if (cacheEventListener3 != null) {
                cacheEventListener3.onReadException(cacheKey2);
            }
            return null;
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public long getSize() {
        return this.mCacheStats.getSize();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public boolean hasKey(CacheKey cacheKey) {
        synchronized (this.mLock) {
            if (hasKeySync(cacheKey)) {
                return true;
            }
            try {
                List<String> resourceIds = getResourceIds(cacheKey);
                for (int i11 = 0; i11 < resourceIds.size(); i11++) {
                    String str = resourceIds.get(i11);
                    if (this.mStorage.contains(str, cacheKey, cacheKey)) {
                        this.mResourceIndex.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public boolean hasKeySync(CacheKey cacheKey) {
        synchronized (this.mLock) {
            try {
                List<String> resourceIds = getResourceIds(cacheKey);
                for (int i11 = 0; i11 < resourceIds.size(); i11++) {
                    if (this.mResourceIndex.contains(resourceIds.get(i11))) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public BinaryResource insert(CacheKey cacheKey, WriterCallback writerCallback) throws IOException {
        String firstResourceId;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SettableCacheEvent cacheKey2 = new SettableCacheEvent().setCacheKey(cacheKey);
        CacheEventListener cacheEventListener = this.mCacheEventListener;
        if (cacheEventListener != null) {
            cacheEventListener.onWriteAttempt(cacheKey2);
        }
        synchronized (this.mLock) {
            firstResourceId = getFirstResourceId(cacheKey);
        }
        cacheKey2.setResourceId(firstResourceId);
        try {
            DiskStorage.Inserter inserterStartInsert = startInsert(firstResourceId, cacheKey);
            try {
                inserterStartInsert.writeData(writerCallback, cacheKey, cacheKey);
                BinaryResource binaryResourceEndInsert = endInsert(inserterStartInsert, cacheKey, firstResourceId);
                cacheKey2.setItemSize(binaryResourceEndInsert.size()).setCacheSize(this.mCacheStats.getSize()).setElapsed(System.currentTimeMillis() - jCurrentTimeMillis);
                CacheEventListener cacheEventListener2 = this.mCacheEventListener;
                if (cacheEventListener2 != null) {
                    cacheEventListener2.onWriteSuccess(cacheKey2);
                }
                if (inserterStartInsert.cleanUp()) {
                    return binaryResourceEndInsert;
                }
                AVFSCacheLog.m46603e(TAG, "Failed to delete temp file");
                return binaryResourceEndInsert;
            } catch (Throwable th2) {
                if (!inserterStartInsert.cleanUp()) {
                    AVFSCacheLog.m46603e(TAG, "Failed to delete temp file");
                }
                throw th2;
            }
        } catch (IOException e11) {
            cacheKey2.setException(e11);
            CacheEventListener cacheEventListener3 = this.mCacheEventListener;
            if (cacheEventListener3 != null) {
                cacheEventListener3.onWriteException(cacheKey2);
            }
            AVFSCacheLog.m46603e(TAG, "Failed inserting a file into the cache", e11);
            throw e11;
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public boolean isEnabled() {
        return this.mStorage.isEnabled();
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public boolean probe(CacheKey cacheKey) throws Throwable {
        String str;
        IOException e11;
        String str2 = null;
        try {
            try {
                synchronized (this.mLock) {
                    try {
                        List<String> resourceIds = getResourceIds(cacheKey);
                        int i11 = 0;
                        while (i11 < resourceIds.size()) {
                            String str3 = resourceIds.get(i11);
                            if (this.mStorage.touch(str3, cacheKey, cacheKey)) {
                                this.mResourceIndex.add(str3);
                                return true;
                            }
                            i11++;
                            str2 = str3;
                        }
                        return false;
                    } catch (Throwable th2) {
                        str = str2;
                        th = th2;
                        try {
                            throw th;
                        } catch (IOException e12) {
                            e11 = e12;
                            CacheEventListener cacheEventListener = this.mCacheEventListener;
                            if (cacheEventListener != null) {
                                cacheEventListener.onReadException(new SettableCacheEvent().setCacheKey(cacheKey).setResourceId(str).setException(e11));
                            }
                            return false;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            str = null;
            e11 = e13;
        }
    }

    @Override // com.taobao.alivfssdk.fresco.cache.disk.FileCache
    public boolean remove(CacheKey cacheKey) {
        synchronized (this.mLock) {
            try {
                List<String> resourceIds = getResourceIds(cacheKey);
                if (resourceIds.size() > 0) {
                    String str = resourceIds.get(0);
                    SettableCacheEvent cacheKey2 = new SettableCacheEvent().setCacheKey(cacheKey);
                    cacheKey2.setResourceId(str);
                    long jRemove = this.mStorage.remove(str, cacheKey);
                    this.mResourceIndex.remove(str);
                    cacheKey2.setItemSize(jRemove).setCacheSize(this.mCacheStats.getSize());
                    CacheEventListener cacheEventListener = this.mCacheEventListener;
                    if (cacheEventListener != null) {
                        cacheEventListener.onRemoveSuccess(cacheKey2);
                    }
                    return jRemove >= 0;
                }
            } catch (IOException e11) {
                this.mCacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.DELETE_FILE, TAG, "delete: " + e11.getMessage(), e11);
            }
            return false;
        }
    }

    public void setDefaultCacheSizeLimit(long j11) {
        synchronized (this.mLock) {
            this.mDefaultCacheSizeLimit = j11;
        }
    }

    @Override // com.taobao.alivfssdk.fresco.common.disk.DiskTrimmable
    public void trimToMinimum() {
        synchronized (this.mLock) {
            try {
                maybeUpdateFileCacheSize();
                long size = this.mCacheStats.getSize();
                long j11 = this.mCacheSizeLimitMinimum;
                if (j11 > 0 && size > 0 && size >= j11) {
                    double d11 = 1.0d - (j11 / size);
                    if (d11 > TRIMMING_LOWER_BOUND) {
                        trimBy(d11);
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.taobao.alivfssdk.fresco.common.disk.DiskTrimmable
    public void trimToNothing() {
        clearAll();
    }
}
