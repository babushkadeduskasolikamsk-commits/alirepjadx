package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.IOException;
import t30.C21734g;
import y30.C23132g;

/* renamed from: com.google.firebase.crashlytics.internal.common.z */
/* loaded from: classes.dex */
public class C12029z {

    /* renamed from: a */
    public final String f36362a;

    /* renamed from: b */
    public final C23132g f36363b;

    public C12029z(String str, C23132g c23132g) {
        this.f36362a = str;
        this.f36363b = c23132g;
    }

    /* renamed from: a */
    public boolean m43366a() {
        try {
            return m43367b().createNewFile();
        } catch (IOException e11) {
            C21734g.m69545f().m69550e("Error creating marker: " + this.f36362a, e11);
            return false;
        }
    }

    /* renamed from: b */
    public final File m43367b() {
        return this.f36363b.m73243g(this.f36362a);
    }

    /* renamed from: c */
    public boolean m43368c() {
        return m43367b().exists();
    }

    /* renamed from: d */
    public boolean m43369d() {
        return m43367b().delete();
    }
}
