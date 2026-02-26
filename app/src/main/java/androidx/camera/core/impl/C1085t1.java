package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.Config;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p315j$.util.Objects;

/* renamed from: androidx.camera.core.impl.t1 */
/* loaded from: classes3.dex */
public final class C1085t1 extends C1132y1 implements InterfaceC1081s1 {

    /* renamed from: L */
    public static final Config.OptionPriority f3825L = Config.OptionPriority.OPTIONAL;

    public C1085t1(TreeMap treeMap) {
        super(treeMap);
    }

    /* renamed from: V */
    public static C1085t1 m4272V() {
        return new C1085t1(new TreeMap(C1132y1.f3939J));
    }

    /* renamed from: W */
    public static C1085t1 m4273W(Config config) {
        TreeMap treeMap = new TreeMap(C1132y1.f3939J);
        for (Config.AbstractC0993a abstractC0993a : config.mo2768c()) {
            Set<Config.OptionPriority> setMo2777t = config.mo2777t(abstractC0993a);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority optionPriority : setMo2777t) {
                arrayMap.put(optionPriority, config.mo2773m(abstractC0993a, optionPriority));
            }
            treeMap.put(abstractC0993a, arrayMap);
        }
        return new C1085t1(treeMap);
    }

    /* renamed from: X */
    public Object m4274X(Config.AbstractC0993a abstractC0993a) {
        return this.f3941I.remove(abstractC0993a);
    }

    @Override // androidx.camera.core.impl.InterfaceC1081s1
    /* renamed from: k */
    public void mo4264k(Config.AbstractC0993a abstractC0993a, Config.OptionPriority optionPriority, Object obj) {
        Map map = (Map) this.f3941I.get(abstractC0993a);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.f3941I.put(abstractC0993a, arrayMap);
            arrayMap.put(optionPriority, obj);
            return;
        }
        Config.OptionPriority optionPriority2 = (Config.OptionPriority) Collections.min(map.keySet());
        if (Objects.equals(map.get(optionPriority2), obj) || !AbstractC1060n0.m4207a(optionPriority2, optionPriority)) {
            map.put(optionPriority, obj);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + abstractC0993a.mo3902c() + ", existing value (" + optionPriority2 + ")=" + map.get(optionPriority2) + ", conflicting (" + optionPriority + ")=" + obj);
    }

    @Override // androidx.camera.core.impl.InterfaceC1081s1
    /* renamed from: o */
    public void mo4265o(Config.AbstractC0993a abstractC0993a, Object obj) {
        mo4264k(abstractC0993a, f3825L, obj);
    }
}
