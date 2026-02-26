package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p315j$.util.Objects;
import t30.C21734g;
import y30.C23132g;

/* renamed from: com.google.firebase.crashlytics.internal.common.k */
/* loaded from: classes5.dex */
public class C12003k {

    /* renamed from: d */
    public static final FilenameFilter f36263d = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.i
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("aqs.");
        }
    };

    /* renamed from: e */
    public static final Comparator f36264e = new Comparator() { // from class: com.google.firebase.crashlytics.internal.common.j
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    };

    /* renamed from: a */
    public final C23132g f36265a;

    /* renamed from: b */
    public String f36266b = null;

    /* renamed from: c */
    public String f36267c = null;

    public C12003k(C23132g c23132g) {
        this.f36265a = c23132g;
    }

    /* renamed from: d */
    public static void m43239d(C23132g c23132g, String str, String str2) throws IOException {
        if (str == null || str2 == null) {
            return;
        }
        try {
            c23132g.m73253q(str, "aqs." + str2).createNewFile();
        } catch (IOException e11) {
            C21734g.m69545f().m69556l("Failed to persist App Quality Sessions session id.", e11);
        }
    }

    /* renamed from: e */
    public static String m43240e(C23132g c23132g, String str) {
        List listM73254r = c23132g.m73254r(str, f36263d);
        if (!listM73254r.isEmpty()) {
            return ((File) Collections.min(listM73254r, f36264e)).getName().substring(4);
        }
        C21734g.m69545f().m69555k("Unable to read App Quality Sessions session id.");
        return null;
    }

    /* renamed from: c */
    public synchronized String m43241c(String str) {
        if (Objects.equals(this.f36266b, str)) {
            return this.f36267c;
        }
        return m43240e(this.f36265a, str);
    }

    /* renamed from: f */
    public synchronized void m43242f(String str) {
        if (!Objects.equals(this.f36267c, str)) {
            m43239d(this.f36265a, this.f36266b, str);
            this.f36267c = str;
        }
    }

    /* renamed from: g */
    public synchronized void m43243g(String str) {
        if (!Objects.equals(this.f36266b, str)) {
            m43239d(this.f36265a, str, this.f36267c);
            this.f36266b = str;
        }
    }
}
