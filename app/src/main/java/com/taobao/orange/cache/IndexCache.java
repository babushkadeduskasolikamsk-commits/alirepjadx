package com.taobao.orange.cache;

import android.text.TextUtils;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.candidate.MultiAnalyze;
import com.taobao.orange.model.CandidateDO;
import com.taobao.orange.model.IndexDO;
import com.taobao.orange.model.NameSpaceDO;
import com.taobao.orange.util.FileUtil;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class IndexCache {
    public static final String INDEX_STORE_NAME = "orange.index";
    private static final String TAG = "IndexCache";
    private volatile IndexDO mIndex = new IndexDO();
    public Map<String, Set<String>> candidateNamespace = new HashMap();

    private List<String> diffCache(IndexDO indexDO) {
        OLog.m46632e(TAG, "diffCache", "diff index, baseVersion = " + indexDO.baseVersion);
        ArrayList arrayList = new ArrayList();
        Map<String, NameSpaceDO> mergedNamespaceMap = formatMergedNamespaceMap(this.mIndex.mergedNamespaces);
        Map<String, NameSpaceDO> mergedNamespaceMap2 = formatMergedNamespaceMap(indexDO.mergedNamespaces);
        List<String> list = indexDO.offlineNamespaces;
        if (list != null && list.size() > 0) {
            Iterator<String> it = indexDO.offlineNamespaces.iterator();
            while (it.hasNext()) {
                mergedNamespaceMap.remove(it.next());
            }
            arrayList.addAll(indexDO.offlineNamespaces);
        }
        for (Map.Entry<String, NameSpaceDO> entry : mergedNamespaceMap2.entrySet()) {
            NameSpaceDO nameSpaceDO = mergedNamespaceMap.get(entry.getKey());
            NameSpaceDO value = entry.getValue();
            if (nameSpaceDO == null) {
                value.hasChanged = true;
            } else {
                boolean zEquals = value.equals(nameSpaceDO);
                boolean z11 = !zEquals;
                if (!zEquals && OLog.isPrintLog(2)) {
                    OLog.m46633i(TAG, "diffCache", "compare change NameSpaceDO", OrangeUtils.formatNamespaceDO(value));
                }
                value.hasChanged = z11;
            }
        }
        for (Map.Entry<String, NameSpaceDO> entry2 : mergedNamespaceMap.entrySet()) {
            if (!mergedNamespaceMap2.containsKey(entry2.getKey())) {
                mergedNamespaceMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        indexDO.mergedNamespaces.clear();
        indexDO.mergedNamespaces.addAll(new ArrayList(mergedNamespaceMap2.values()));
        this.candidateNamespace = getCandidateNamespace(indexDO);
        this.mIndex = indexDO;
        updateOrangeHeader();
        OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.IndexCache.2
            @Override // java.lang.Runnable
            public void run() {
                FileUtil.persistObject(IndexCache.this.mIndex, IndexCache.INDEX_STORE_NAME);
            }
        });
        OLog.m46632e(TAG, "diffCache", "success");
        return arrayList;
    }

    private Map<String, NameSpaceDO> formatMergedNamespaceMap(List<NameSpaceDO> list) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (NameSpaceDO nameSpaceDO : list) {
                map.put(nameSpaceDO.name, nameSpaceDO);
            }
        }
        return map;
    }

    private Map<String, Set<String>> getCandidateNamespace(IndexDO indexDO) {
        if (indexDO == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (NameSpaceDO nameSpaceDO : indexDO.mergedNamespaces) {
            List<CandidateDO> list = nameSpaceDO.candidates;
            if (list != null && !list.isEmpty()) {
                Iterator<CandidateDO> it = nameSpaceDO.candidates.iterator();
                while (it.hasNext()) {
                    for (String str : MultiAnalyze.complie(it.next().match, false).getKeySet()) {
                        Set hashSet = (Set) map.get(str);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(str, hashSet);
                        }
                        hashSet.add(nameSpaceDO.name);
                    }
                }
            }
        }
        if (OLog.isPrintLog(1)) {
            OLog.m46630d(TAG, "getCandidateNamespace", IWaStat.KEY_VERIFY_RESULT, map);
        }
        return map;
    }

    private void updateOrangeHeader() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("appKey");
        sb2.append("=");
        sb2.append(GlobalOrange.appKey);
        sb2.append("&");
        sb2.append("appVersion");
        sb2.append("=");
        sb2.append(GlobalOrange.appVersion);
        sb2.append("&");
        sb2.append(OConstant.KEY_CLIENTAPPINDEXVERSION);
        sb2.append("=");
        sb2.append(getAppIndexVersion());
        OLog.m46633i(TAG, "updateOrangeHeader", "reqOrangeHeaderDiff", sb2.toString());
        GlobalOrange.reqOrangeHeaderDiff = sb2.toString();
        sb2.append("&");
        sb2.append(OConstant.KEY_CLIENTVERSIONINDEXVERSION);
        sb2.append("=");
        sb2.append(getVersionIndexVersion());
        OLog.m46633i(TAG, "updateOrangeHeader", "reqOrangeHeader", sb2.toString());
        GlobalOrange.reqOrangeHeader = sb2.toString();
    }

    public List<String> cache(IndexDO indexDO) {
        if (GlobalOrange.indexDiff > 0) {
            if (!TextUtils.isEmpty(indexDO.baseVersion) && !"0".equals(indexDO.baseVersion)) {
                return diffCache(indexDO);
            }
            OLog.m46632e(TAG, "cache", "baseVersion is empty");
        }
        Map<String, NameSpaceDO> mergedNamespaceMap = formatMergedNamespaceMap(this.mIndex.mergedNamespaces);
        Map<String, NameSpaceDO> mergedNamespaceMap2 = formatMergedNamespaceMap(indexDO.mergedNamespaces);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(mergedNamespaceMap.keySet());
        arrayList.removeAll(mergedNamespaceMap2.keySet());
        for (Map.Entry<String, NameSpaceDO> entry : mergedNamespaceMap2.entrySet()) {
            NameSpaceDO nameSpaceDO = mergedNamespaceMap.get(entry.getKey());
            NameSpaceDO value = entry.getValue();
            if (nameSpaceDO == null) {
                value.hasChanged = true;
            } else {
                boolean zEquals = value.equals(nameSpaceDO);
                boolean z11 = !zEquals;
                if (!zEquals && OLog.isPrintLog(2)) {
                    OLog.m46633i(TAG, "cache", "compare change NameSpaceDO", OrangeUtils.formatNamespaceDO(value));
                }
                value.hasChanged = z11;
            }
        }
        this.candidateNamespace = getCandidateNamespace(indexDO);
        this.mIndex = indexDO;
        updateOrangeHeader();
        OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.IndexCache.1
            @Override // java.lang.Runnable
            public void run() {
                FileUtil.persistObject(IndexCache.this.mIndex, IndexCache.INDEX_STORE_NAME);
            }
        });
        return arrayList;
    }

    public Set<NameSpaceDO> getAllNameSpaces() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.mIndex.mergedNamespaces);
        return hashSet;
    }

    public String getAppIndexVersion() {
        return this.mIndex.appIndexVersion == null ? "0" : this.mIndex.appIndexVersion;
    }

    public String getCdnUrl() {
        if (TextUtils.isEmpty(this.mIndex.cdn)) {
            return null;
        }
        return GlobalOrange.schema + "://" + this.mIndex.cdn;
    }

    public IndexDO getIndex() {
        return this.mIndex;
    }

    public NameSpaceDO getNameSpace(String str) {
        long jNanoTime = System.nanoTime();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (str.equals(nameSpaceDO.name)) {
                OLog.m46630d(TAG, "time (getNameSpace)", "time: " + String.valueOf((System.nanoTime() - jNanoTime) / 1000));
                return nameSpaceDO;
            }
        }
        OLog.m46630d(TAG, "time (getNameSpace)", "time: " + String.valueOf((System.nanoTime() - jNanoTime) / 1000));
        return null;
    }

    public Set<NameSpaceDO> getUpdateNameSpaces(Set<String> set) {
        HashSet hashSet = new HashSet();
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (nameSpaceDO.hasChanged) {
                if (NameSpaceDO.LEVEL_HIGH.equals(nameSpaceDO.loadLevel)) {
                    hashSet.add(nameSpaceDO);
                } else if (set != null && set.contains(nameSpaceDO.name)) {
                    hashSet.add(nameSpaceDO);
                }
            }
        }
        return hashSet;
    }

    public String getVersionIndexVersion() {
        return this.mIndex.versionIndexVersion == null ? "0" : this.mIndex.versionIndexVersion;
    }

    public void load() {
        IndexDO indexDO = (IndexDO) FileUtil.restoreObject(INDEX_STORE_NAME);
        if (indexDO != null) {
            if (OLog.isPrintLog(2)) {
                OLog.m46633i(TAG, "load", "indexDO", OrangeUtils.formatIndexDO(indexDO));
            }
            this.candidateNamespace = getCandidateNamespace(indexDO);
            this.mIndex = indexDO;
        } else {
            OLog.m46636w(TAG, "load fail", new Object[0]);
            try {
                FileUtil.clearCacheFile();
            } catch (Throwable th2) {
                OLog.m46631e(TAG, "load clean cache exception", th2, new Object[0]);
            }
        }
        updateOrangeHeader();
    }
}
