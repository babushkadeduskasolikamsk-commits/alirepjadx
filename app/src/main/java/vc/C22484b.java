package vc;

import java.util.List;
import java.util.Map;
import p551rc.AbstractC20727c;

/* renamed from: vc.b */
/* loaded from: classes4.dex */
public class C22484b {

    /* renamed from: a */
    public Object f66810a;

    public C22484b(List list) {
        this.f66810a = list;
    }

    /* renamed from: a */
    public static C22484b m71766a(List list) {
        return new C22484b(list);
    }

    /* renamed from: b */
    public static C22484b m71767b(Map map) {
        return new C22484b(map);
    }

    /* renamed from: c */
    public Object m71768c() {
        return this.f66810a;
    }

    public String toString() {
        try {
            return super.toString() + AbstractC20727c.m66340c(this.f66810a);
        } catch (Exception unused) {
            return super.toString();
        }
    }

    public C22484b(Map map) {
        this.f66810a = map;
    }
}
