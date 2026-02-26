package io.michaelrocks.libphonenumber.android.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class RegexCache {

    /* renamed from: a */
    public LRUCache f49243a;

    public static class LRUCache {

        /* renamed from: a */
        public LinkedHashMap f49244a;

        /* renamed from: b */
        public int f49245b;

        public LRUCache(int i11) {
            this.f49245b = i11;
            this.f49244a = new LinkedHashMap<Object, Object>(((i11 * 4) / 3) + 1, 0.75f, true) { // from class: io.michaelrocks.libphonenumber.android.internal.RegexCache.LRUCache.1
                @Override // java.util.LinkedHashMap
                public boolean removeEldestEntry(Map.Entry<Object, Object> entry) {
                    return size() > LRUCache.this.f49245b;
                }
            };
        }

        /* renamed from: b */
        public synchronized Object m55775b(Object obj) {
            return this.f49244a.get(obj);
        }

        /* renamed from: c */
        public synchronized void m55776c(Object obj, Object obj2) {
            this.f49244a.put(obj, obj2);
        }
    }

    public RegexCache(int i11) {
        this.f49243a = new LRUCache(i11);
    }

    /* renamed from: a */
    public Pattern m55773a(String str) {
        Pattern pattern = (Pattern) this.f49243a.m55775b(str);
        if (pattern != null) {
            return pattern;
        }
        Pattern patternCompile = Pattern.compile(str);
        this.f49243a.m55776c(str, patternCompile);
        return patternCompile;
    }
}
