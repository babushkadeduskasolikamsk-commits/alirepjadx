package com.google.firebase.components;

import h40.InterfaceC15042c;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import k40.InterfaceC17675a;
import k40.InterfaceC17676b;

/* renamed from: com.google.firebase.components.b0 */
/* loaded from: classes.dex */
public final class C11931b0 implements InterfaceC11934e {

    /* renamed from: a */
    public final Set f36057a;

    /* renamed from: b */
    public final Set f36058b;

    /* renamed from: c */
    public final Set f36059c;

    /* renamed from: d */
    public final Set f36060d;

    /* renamed from: e */
    public final Set f36061e;

    /* renamed from: f */
    public final Set f36062f;

    /* renamed from: g */
    public final InterfaceC11934e f36063g;

    /* renamed from: com.google.firebase.components.b0$a */
    /* loaded from: classes5.dex */
    public static class a implements InterfaceC15042c {

        /* renamed from: a */
        public final Set f36064a;

        /* renamed from: b */
        public final InterfaceC15042c f36065b;

        public a(Set set, InterfaceC15042c interfaceC15042c) {
            this.f36064a = set;
            this.f36065b = interfaceC15042c;
        }
    }

    public C11931b0(C11932c c11932c, InterfaceC11934e interfaceC11934e) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (C11947r c11947r : c11932c.m42977g()) {
            if (c11947r.m43051e()) {
                if (c11947r.m43053g()) {
                    hashSet4.add(c11947r.m43049c());
                } else {
                    hashSet.add(c11947r.m43049c());
                }
            } else if (c11947r.m43050d()) {
                hashSet3.add(c11947r.m43049c());
            } else if (c11947r.m43053g()) {
                hashSet5.add(c11947r.m43049c());
            } else {
                hashSet2.add(c11947r.m43049c());
            }
        }
        if (!c11932c.m42981k().isEmpty()) {
            hashSet.add(Qualified.m42954b(InterfaceC15042c.class));
        }
        this.f36057a = Collections.unmodifiableSet(hashSet);
        this.f36058b = Collections.unmodifiableSet(hashSet2);
        this.f36059c = Collections.unmodifiableSet(hashSet3);
        this.f36060d = Collections.unmodifiableSet(hashSet4);
        this.f36061e = Collections.unmodifiableSet(hashSet5);
        this.f36062f = c11932c.m42981k();
        this.f36063g = interfaceC11934e;
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: a */
    public Object mo42959a(Class cls) {
        if (!this.f36057a.contains(Qualified.m42954b(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objMo42959a = this.f36063g.mo42959a(cls);
        return !cls.equals(InterfaceC15042c.class) ? objMo42959a : new a(this.f36062f, (InterfaceC15042c) objMo42959a);
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: b */
    public InterfaceC17676b mo42960b(Qualified qualified) {
        if (this.f36058b.contains(qualified)) {
            return this.f36063g.mo42960b(qualified);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", qualified));
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: c */
    public Set mo42961c(Qualified qualified) {
        if (this.f36060d.contains(qualified)) {
            return this.f36063g.mo42961c(qualified);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", qualified));
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: d */
    public InterfaceC17676b mo42962d(Qualified qualified) {
        if (this.f36061e.contains(qualified)) {
            return this.f36063g.mo42962d(qualified);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", qualified));
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: e */
    public Object mo42963e(Qualified qualified) {
        if (this.f36057a.contains(qualified)) {
            return this.f36063g.mo42963e(qualified);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", qualified));
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: f */
    public /* synthetic */ Set mo42964f(Class cls) {
        return AbstractC11933d.m43001f(this, cls);
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: g */
    public InterfaceC17676b mo42965g(Class cls) {
        return mo42960b(Qualified.m42954b(cls));
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: h */
    public InterfaceC17675a mo42966h(Qualified qualified) {
        if (this.f36059c.contains(qualified)) {
            return this.f36063g.mo42966h(qualified);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", qualified));
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: i */
    public InterfaceC17675a mo42967i(Class cls) {
        return mo42966h(Qualified.m42954b(cls));
    }
}
