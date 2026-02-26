package com.google.common.collect;

import com.google.common.base.AbstractC11253a;
import com.google.common.base.AbstractC11262j;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.Equivalence;
import com.google.common.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public final class MapMaker {

    /* renamed from: a */
    public boolean f35344a;

    /* renamed from: b */
    public int f35345b = -1;

    /* renamed from: c */
    public int f35346c = -1;

    /* renamed from: d */
    public MapMakerInternalMap.Strength f35347d;

    /* renamed from: e */
    public MapMakerInternalMap.Strength f35348e;

    /* renamed from: f */
    public Equivalence f35349f;

    public enum Dummy {
        VALUE
    }

    /* renamed from: a */
    public MapMaker m41117a(int i11) {
        int i12 = this.f35346c;
        AbstractC11267o.m40622w(i12 == -1, "concurrency level was already set to %s", i12);
        AbstractC11267o.m40603d(i11 > 0);
        this.f35346c = i11;
        return this;
    }

    /* renamed from: b */
    public int m41118b() {
        int i11 = this.f35346c;
        if (i11 == -1) {
            return 4;
        }
        return i11;
    }

    /* renamed from: c */
    public int m41119c() {
        int i11 = this.f35345b;
        if (i11 == -1) {
            return 16;
        }
        return i11;
    }

    /* renamed from: d */
    public Equivalence m41120d() {
        return (Equivalence) AbstractC11262j.m40575a(this.f35349f, m41121e().defaultEquivalence());
    }

    /* renamed from: e */
    public MapMakerInternalMap.Strength m41121e() {
        return (MapMakerInternalMap.Strength) AbstractC11262j.m40575a(this.f35347d, MapMakerInternalMap.Strength.STRONG);
    }

    /* renamed from: f */
    public MapMakerInternalMap.Strength m41122f() {
        return (MapMakerInternalMap.Strength) AbstractC11262j.m40575a(this.f35348e, MapMakerInternalMap.Strength.STRONG);
    }

    /* renamed from: g */
    public MapMaker m41123g(int i11) {
        int i12 = this.f35345b;
        AbstractC11267o.m40622w(i12 == -1, "initial capacity was already set to %s", i12);
        AbstractC11267o.m40603d(i11 >= 0);
        this.f35345b = i11;
        return this;
    }

    /* renamed from: h */
    public MapMaker m41124h(Equivalence equivalence) {
        Equivalence equivalence2 = this.f35349f;
        AbstractC11267o.m40624y(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.f35349f = (Equivalence) AbstractC11267o.m40615p(equivalence);
        this.f35344a = true;
        return this;
    }

    /* renamed from: i */
    public ConcurrentMap m41125i() {
        return !this.f35344a ? new ConcurrentHashMap(m41119c(), 0.75f, m41118b()) : MapMakerInternalMap.create(this);
    }

    /* renamed from: j */
    public MapMaker m41126j(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.f35347d;
        AbstractC11267o.m40624y(strength2 == null, "Key strength was already set to %s", strength2);
        this.f35347d = (MapMakerInternalMap.Strength) AbstractC11267o.m40615p(strength);
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f35344a = true;
        }
        return this;
    }

    /* renamed from: k */
    public MapMaker m41127k(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.f35348e;
        AbstractC11267o.m40624y(strength2 == null, "Value strength was already set to %s", strength2);
        this.f35348e = (MapMakerInternalMap.Strength) AbstractC11267o.m40615p(strength);
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f35344a = true;
        }
        return this;
    }

    /* renamed from: l */
    public MapMaker m41128l() {
        return m41126j(MapMakerInternalMap.Strength.WEAK);
    }

    public String toString() {
        AbstractC11262j.b bVarM40576b = AbstractC11262j.m40576b(this);
        int i11 = this.f35345b;
        if (i11 != -1) {
            bVarM40576b.m40579b("initialCapacity", i11);
        }
        int i12 = this.f35346c;
        if (i12 != -1) {
            bVarM40576b.m40579b("concurrencyLevel", i12);
        }
        MapMakerInternalMap.Strength strength = this.f35347d;
        if (strength != null) {
            bVarM40576b.m40581d("keyStrength", AbstractC11253a.m40554c(strength.toString()));
        }
        MapMakerInternalMap.Strength strength2 = this.f35348e;
        if (strength2 != null) {
            bVarM40576b.m40581d("valueStrength", AbstractC11253a.m40554c(strength2.toString()));
        }
        if (this.f35349f != null) {
            bVarM40576b.m40587j("keyEquivalence");
        }
        return bVarM40576b.toString();
    }
}
