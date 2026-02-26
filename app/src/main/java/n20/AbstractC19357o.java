package n20;

import android.content.Context;
import android.content.IntentFilter;
import java.util.HashSet;
import java.util.Set;

/* renamed from: n20.o */
/* loaded from: classes5.dex */
public abstract class AbstractC19357o {

    /* renamed from: a */
    public final C19358p f56755a;

    /* renamed from: b */
    public final IntentFilter f56756b;

    /* renamed from: c */
    public final Context f56757c;

    /* renamed from: d */
    public final Set f56758d = new HashSet();

    /* renamed from: e */
    public volatile boolean f56759e = false;

    public AbstractC19357o(C19358p c19358p, IntentFilter intentFilter, Context context) {
        this.f56755a = c19358p;
        this.f56756b = intentFilter;
        this.f56757c = AbstractC19344b0.m62084a(context);
    }
}
