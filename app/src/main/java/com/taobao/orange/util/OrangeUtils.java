package com.taobao.orange.util;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.model.IndexDO;
import com.taobao.orange.model.NameSpaceDO;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;
import kotlin.jvm.internal.LongCompanionObject;

/* loaded from: classes.dex */
public class OrangeUtils {
    private static final String TAG = "OrangeUtils";

    public static void close(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static String encodeQueryParams(Map<String, String> map, String str) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(64);
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    sb2.append(URLEncoder.encode(entry.getKey(), str));
                    sb2.append("=");
                    sb2.append(URLEncoder.encode(entry.getValue() == null ? "" : entry.getValue(), str).replace("+", "%20"));
                    sb2.append("&");
                }
            }
            sb2.deleteCharAt(sb2.length() - 1);
        } catch (UnsupportedEncodingException unused) {
        }
        return sb2.toString();
    }

    public static String formatIndexDO(IndexDO indexDO) {
        if (indexDO == null) {
            return null;
        }
        SimplePropertyPreFilter simplePropertyPreFilter = new SimplePropertyPreFilter(IndexDO.class, new String[0]);
        simplePropertyPreFilter.getExcludes().add("mergedNamespaces");
        return JSON.toJSONString(indexDO, simplePropertyPreFilter, SerializerFeature.PrettyFormat);
    }

    public static String formatNamespaceDO(NameSpaceDO nameSpaceDO) {
        if (nameSpaceDO == null) {
            return null;
        }
        return JSON.toJSONString(nameSpaceDO, new SimplePropertyPreFilter(NameSpaceDO.class, "name", "version", "resourceId", "candidates"), SerializerFeature.PrettyFormat);
    }

    public static String formatOperateSymbols(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (i11 == 0) {
                sb2.append(list.get(i11));
            } else {
                sb2.append("|");
                sb2.append(list.get(i11));
            }
        }
        return sb2.toString();
    }

    public static String getCurFormatTime() {
        return getEncodeValue(String.valueOf(System.currentTimeMillis() + (GlobalOrange.reqTimestampOffset * 1000)));
    }

    public static String getDecodeValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return URLDecoder.decode(str, OConstant.UTF_8);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static String getEncodeValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return URLEncoder.encode(str, OConstant.UTF_8);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static long hash(String str) {
        long j11 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        int length = str.length();
        char[] charArray = str.toCharArray();
        for (int i11 = 0; i11 < length; i11++) {
            j11 = (j11 * 31) + charArray[i11];
        }
        return j11 & LongCompanionObject.MAX_VALUE;
    }

    public static long parseLong(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0L;
            }
            return Long.parseLong(str);
        } catch (Exception e11) {
            OLog.m46631e(TAG, "parseLong", e11, new Object[0]);
            return 0L;
        }
    }

    public static List<String> randomListFromSet(Set<String> set) {
        int iNextInt;
        ArrayList arrayList = new ArrayList();
        int size = set.size();
        if (size <= 2) {
            arrayList.addAll(set);
            return arrayList;
        }
        Random random = new Random();
        int iNextInt2 = random.nextInt(size);
        do {
            iNextInt = random.nextInt(size);
        } while (iNextInt == iNextInt2);
        int i11 = 0;
        for (String str : set) {
            if (i11 == iNextInt2 || i11 == iNextInt) {
                arrayList.add(str);
                if (arrayList.size() == 2) {
                    break;
                }
            }
            i11++;
        }
        return arrayList;
    }

    public static <T> Map<String, T> sortMapByKey(Map<String, T> map, final boolean z11) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        TreeMap treeMap = new TreeMap(new Comparator<String>() { // from class: com.taobao.orange.util.OrangeUtils.1
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                return z11 ? str.compareTo(str2) : str2.compareTo(str);
            }
        });
        treeMap.putAll(map);
        return treeMap;
    }
}
