package com.google.firebase.abt;

import android.content.Context;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k40.InterfaceC17676b;
import m30.C19029a;
import p30.InterfaceC20048a;

/* loaded from: classes.dex */
public class FirebaseABTesting {

    /* renamed from: a */
    public final InterfaceC17676b f36046a;

    /* renamed from: b */
    public final String f36047b;

    /* renamed from: c */
    public Integer f36048c = null;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface OriginService {
    }

    public FirebaseABTesting(Context context, InterfaceC17676b interfaceC17676b, String str) {
        this.f36046a = interfaceC17676b;
        this.f36047b = str;
    }

    /* renamed from: c */
    public static List m42933c(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C19029a.m61022b((Map) it.next()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m42934a(InterfaceC20048a.c cVar) {
        ((InterfaceC20048a) this.f36046a.get()).mo64335c(cVar);
    }

    /* renamed from: b */
    public final void m42935b(List list) {
        ArrayDeque arrayDeque = new ArrayDeque(m42938f());
        int iM42941i = m42941i();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C19029a c19029a = (C19029a) it.next();
            while (arrayDeque.size() >= iM42941i) {
                m42943k(((InterfaceC20048a.c) arrayDeque.pollFirst()).f58784b);
            }
            InterfaceC20048a.c cVarM61027f = c19029a.m61027f(this.f36047b);
            m42934a(cVarM61027f);
            arrayDeque.offer(cVarM61027f);
        }
    }

    /* renamed from: d */
    public final boolean m42936d(List list, C19029a c19029a) {
        String strM61024c = c19029a.m61024c();
        String strM61026e = c19029a.m61026e();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C19029a c19029a2 = (C19029a) it.next();
            if (c19029a2.m61024c().equals(strM61024c) && c19029a2.m61026e().equals(strM61026e)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public List m42937e() throws AbtException {
        m42947o();
        List listM42938f = m42938f();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM42938f.iterator();
        while (it.hasNext()) {
            arrayList.add(C19029a.m61021a((InterfaceC20048a.c) it.next()));
        }
        return arrayList;
    }

    /* renamed from: f */
    public final List m42938f() {
        return ((InterfaceC20048a) this.f36046a.get()).mo64338f(this.f36047b, "");
    }

    /* renamed from: g */
    public final ArrayList m42939g(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C19029a c19029a = (C19029a) it.next();
            if (!m42936d(list2, c19029a)) {
                arrayList.add(c19029a);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public final ArrayList m42940h(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C19029a c19029a = (C19029a) it.next();
            if (!m42936d(list2, c19029a)) {
                arrayList.add(c19029a.m61027f(this.f36047b));
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public final int m42941i() {
        if (this.f36048c == null) {
            this.f36048c = Integer.valueOf(((InterfaceC20048a) this.f36046a.get()).mo64337e(this.f36047b));
        }
        return this.f36048c.intValue();
    }

    /* renamed from: j */
    public void m42942j() throws AbtException {
        m42947o();
        m42944l(m42938f());
    }

    /* renamed from: k */
    public final void m42943k(String str) {
        ((InterfaceC20048a) this.f36046a.get()).clearConditionalUserProperty(str, null, null);
    }

    /* renamed from: l */
    public final void m42944l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m42943k(((InterfaceC20048a.c) it.next()).f58784b);
        }
    }

    /* renamed from: m */
    public void m42945m(List list) throws AbtException {
        m42947o();
        if (list == null) {
            throw new IllegalArgumentException("The replacementExperiments list is null.");
        }
        m42946n(m42933c(list));
    }

    /* renamed from: n */
    public final void m42946n(List list) throws AbtException {
        if (list.isEmpty()) {
            m42942j();
            return;
        }
        List listM42937e = m42937e();
        m42944l(m42940h(listM42937e, list));
        m42935b(m42939g(list, listM42937e));
    }

    /* renamed from: o */
    public final void m42947o() throws AbtException {
        if (this.f36046a.get() == null) {
            throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
    }
}
