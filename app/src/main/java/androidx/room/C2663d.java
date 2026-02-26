package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.room.RoomDatabase;
import androidx.room.util.AbstractC2749g;
import com.p125uc.webview.export.extension.UCCore;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3284c;
import p050c4.InterfaceC3595e;

/* renamed from: androidx.room.d */
/* loaded from: classes.dex */
public class C2663d {

    /* renamed from: a */
    public final Context f9750a;

    /* renamed from: b */
    public final String f9751b;

    /* renamed from: c */
    public final InterfaceC3595e.c f9752c;

    /* renamed from: d */
    public final RoomDatabase.C2631d f9753d;

    /* renamed from: e */
    public final List f9754e;

    /* renamed from: f */
    public final boolean f9755f;

    /* renamed from: g */
    public final RoomDatabase.JournalMode f9756g;

    /* renamed from: h */
    public final Executor f9757h;

    /* renamed from: i */
    public final Executor f9758i;

    /* renamed from: j */
    public final Intent f9759j;

    /* renamed from: k */
    public final boolean f9760k;

    /* renamed from: l */
    public final boolean f9761l;

    /* renamed from: m */
    public final Set f9762m;

    /* renamed from: n */
    public final String f9763n;

    /* renamed from: o */
    public final File f9764o;

    /* renamed from: p */
    public final Callable f9765p;

    /* renamed from: q */
    public final List f9766q;

    /* renamed from: r */
    public final List f9767r;

    /* renamed from: s */
    public final boolean f9768s;

    /* renamed from: t */
    public final InterfaceC3284c f9769t;

    /* renamed from: u */
    public final CoroutineContext f9770u;

    /* renamed from: v */
    public final boolean f9771v;

    /* renamed from: w */
    public boolean f9772w;

    public C2663d(Context context, String str, InterfaceC3595e.c cVar, RoomDatabase.C2631d migrationContainer, List list, boolean z11, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z12, boolean z13, Set set, String str2, File file, Callable callable, RoomDatabase.AbstractC2632e abstractC2632e, List typeConverters, List autoMigrationSpecs, boolean z14, InterfaceC3284c interfaceC3284c, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(migrationContainer, "migrationContainer");
        Intrinsics.checkNotNullParameter(journalMode, "journalMode");
        Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
        Intrinsics.checkNotNullParameter(transactionExecutor, "transactionExecutor");
        Intrinsics.checkNotNullParameter(typeConverters, "typeConverters");
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        this.f9750a = context;
        this.f9751b = str;
        this.f9752c = cVar;
        this.f9753d = migrationContainer;
        this.f9754e = list;
        this.f9755f = z11;
        this.f9756g = journalMode;
        this.f9757h = queryExecutor;
        this.f9758i = transactionExecutor;
        this.f9759j = intent;
        this.f9760k = z12;
        this.f9761l = z13;
        this.f9762m = set;
        this.f9763n = str2;
        this.f9764o = file;
        this.f9765p = callable;
        this.f9766q = typeConverters;
        this.f9767r = autoMigrationSpecs;
        this.f9768s = z14;
        this.f9769t = interfaceC3284c;
        this.f9770u = coroutineContext;
        this.f9771v = intent != null;
        this.f9772w = true;
    }

    /* renamed from: b */
    public static /* synthetic */ C2663d m12828b(C2663d c2663d, Context context, String str, InterfaceC3595e.c cVar, RoomDatabase.C2631d c2631d, List list, boolean z11, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, Intent intent, boolean z12, boolean z13, Set set, String str2, File file, Callable callable, RoomDatabase.AbstractC2632e abstractC2632e, List list2, List list3, boolean z14, InterfaceC3284c interfaceC3284c, CoroutineContext coroutineContext, int i11, Object obj) {
        RoomDatabase.AbstractC2632e abstractC2632e2;
        CoroutineContext coroutineContext2;
        InterfaceC3284c interfaceC3284c2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        Context context2 = (i11 & 1) != 0 ? c2663d.f9750a : context;
        String str3 = (i11 & 2) != 0 ? c2663d.f9751b : str;
        InterfaceC3595e.c cVar2 = (i11 & 4) != 0 ? c2663d.f9752c : cVar;
        RoomDatabase.C2631d c2631d2 = (i11 & 8) != 0 ? c2663d.f9753d : c2631d;
        List list4 = (i11 & 16) != 0 ? c2663d.f9754e : list;
        boolean z15 = (i11 & 32) != 0 ? c2663d.f9755f : z11;
        RoomDatabase.JournalMode journalMode2 = (i11 & 64) != 0 ? c2663d.f9756g : journalMode;
        Executor executor3 = (i11 & 128) != 0 ? c2663d.f9757h : executor;
        Executor executor4 = (i11 & 256) != 0 ? c2663d.f9758i : executor2;
        Intent intent2 = (i11 & 512) != 0 ? c2663d.f9759j : intent;
        boolean z16 = (i11 & 1024) != 0 ? c2663d.f9760k : z12;
        boolean z17 = (i11 & 2048) != 0 ? c2663d.f9761l : z13;
        Set set2 = (i11 & 4096) != 0 ? c2663d.f9762m : set;
        String str4 = (i11 & 8192) != 0 ? c2663d.f9763n : str2;
        Context context3 = context2;
        File file2 = (i11 & 16384) != 0 ? c2663d.f9764o : file;
        Callable callable2 = (i11 & 32768) != 0 ? c2663d.f9765p : callable;
        if ((i11 & 65536) != 0) {
            c2663d.getClass();
            abstractC2632e2 = null;
        } else {
            abstractC2632e2 = abstractC2632e;
        }
        Callable callable3 = callable2;
        List list5 = (i11 & 131072) != 0 ? c2663d.f9766q : list2;
        List list6 = (i11 & 262144) != 0 ? c2663d.f9767r : list3;
        boolean z18 = (i11 & 524288) != 0 ? c2663d.f9768s : z14;
        InterfaceC3284c interfaceC3284c3 = (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? c2663d.f9769t : interfaceC3284c;
        if ((i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0) {
            interfaceC3284c2 = interfaceC3284c3;
            coroutineContext2 = c2663d.f9770u;
        } else {
            coroutineContext2 = coroutineContext;
            interfaceC3284c2 = interfaceC3284c3;
        }
        return c2663d.m12829a(context3, str3, cVar2, c2631d2, list4, z15, journalMode2, executor3, executor4, intent2, z16, z17, set2, str4, file2, callable3, abstractC2632e2, list5, list6, z18, interfaceC3284c2, coroutineContext2);
    }

    /* renamed from: a */
    public final C2663d m12829a(Context context, String str, InterfaceC3595e.c cVar, RoomDatabase.C2631d migrationContainer, List list, boolean z11, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z12, boolean z13, Set set, String str2, File file, Callable callable, RoomDatabase.AbstractC2632e abstractC2632e, List typeConverters, List autoMigrationSpecs, boolean z14, InterfaceC3284c interfaceC3284c, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(migrationContainer, "migrationContainer");
        Intrinsics.checkNotNullParameter(journalMode, "journalMode");
        Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
        Intrinsics.checkNotNullParameter(transactionExecutor, "transactionExecutor");
        Intrinsics.checkNotNullParameter(typeConverters, "typeConverters");
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new C2663d(context, str, cVar, migrationContainer, list, z11, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, str2, file, callable, abstractC2632e, typeConverters, autoMigrationSpecs, z14, interfaceC3284c, coroutineContext);
    }

    /* renamed from: c */
    public final Set m12830c() {
        return this.f9762m;
    }

    /* renamed from: d */
    public final boolean m12831d() {
        return this.f9772w;
    }

    /* renamed from: e */
    public boolean m12832e(int i11, int i12) {
        return AbstractC2749g.m13036d(this, i11, i12);
    }

    /* renamed from: f */
    public final void m12833f(boolean z11) {
        this.f9772w = z11;
    }
}
