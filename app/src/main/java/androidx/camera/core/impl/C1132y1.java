package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.Config;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: androidx.camera.core.impl.y1 */
/* loaded from: classes3.dex */
public class C1132y1 implements Config {

    /* renamed from: J */
    public static final Comparator f3939J;

    /* renamed from: K */
    public static final C1132y1 f3940K;

    /* renamed from: I */
    public final TreeMap f3941I;

    static {
        Comparator comparator = new Comparator() { // from class: androidx.camera.core.impl.x1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Config.AbstractC0993a) obj).mo3902c().compareTo(((Config.AbstractC0993a) obj2).mo3902c());
            }
        };
        f3939J = comparator;
        f3940K = new C1132y1(new TreeMap(comparator));
    }

    public C1132y1(TreeMap treeMap) {
        this.f3941I = treeMap;
    }

    /* renamed from: T */
    public static C1132y1 m4448T() {
        return f3940K;
    }

    /* renamed from: U */
    public static C1132y1 m4449U(Config config) {
        if (C1132y1.class.equals(config.getClass())) {
            return (C1132y1) config;
        }
        TreeMap treeMap = new TreeMap(f3939J);
        for (Config.AbstractC0993a abstractC0993a : config.mo2768c()) {
            Set<Config.OptionPriority> setMo2777t = config.mo2777t(abstractC0993a);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority optionPriority : setMo2777t) {
                arrayMap.put(optionPriority, config.mo2773m(abstractC0993a, optionPriority));
            }
            treeMap.put(abstractC0993a, arrayMap);
        }
        return new C1132y1(treeMap);
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: K */
    public Config.OptionPriority mo2761K(Config.AbstractC0993a abstractC0993a) {
        Map map = (Map) this.f3941I.get(abstractC0993a);
        if (map != null) {
            return (Config.OptionPriority) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + abstractC0993a);
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: a */
    public Object mo2766a(Config.AbstractC0993a abstractC0993a) {
        Map map = (Map) this.f3941I.get(abstractC0993a);
        if (map != null) {
            return map.get((Config.OptionPriority) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + abstractC0993a);
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: b */
    public boolean mo2767b(Config.AbstractC0993a abstractC0993a) {
        return this.f3941I.containsKey(abstractC0993a);
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: c */
    public Set mo2768c() {
        return Collections.unmodifiableSet(this.f3941I.keySet());
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: d */
    public Object mo2769d(Config.AbstractC0993a abstractC0993a, Object obj) {
        try {
            return mo2766a(abstractC0993a);
        } catch (IllegalArgumentException unused) {
            return obj;
        }
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: l */
    public void mo2772l(String str, Config.InterfaceC0994b interfaceC0994b) {
        for (Map.Entry entry : this.f3941I.tailMap(Config.AbstractC0993a.m3900a(str, Void.class)).entrySet()) {
            if (!((Config.AbstractC0993a) entry.getKey()).mo3902c().startsWith(str) || !interfaceC0994b.mo3905a((Config.AbstractC0993a) entry.getKey())) {
                return;
            }
        }
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: m */
    public Object mo2773m(Config.AbstractC0993a abstractC0993a, Config.OptionPriority optionPriority) {
        Map map = (Map) this.f3941I.get(abstractC0993a);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + abstractC0993a);
        }
        if (map.containsKey(optionPriority)) {
            return map.get(optionPriority);
        }
        throw new IllegalArgumentException("Option does not exist: " + abstractC0993a + " with priority=" + optionPriority);
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: t */
    public Set mo2777t(Config.AbstractC0993a abstractC0993a) {
        Map map = (Map) this.f3941I.get(abstractC0993a);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }
}
