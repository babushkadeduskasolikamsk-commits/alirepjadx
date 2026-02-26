package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.core.app.z */
/* loaded from: classes3.dex */
public final class C1552z implements Iterable {

    /* renamed from: a */
    public final ArrayList f6147a = new ArrayList();

    /* renamed from: b */
    public final Context f6148b;

    /* renamed from: androidx.core.app.z$a */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: A */
        Intent mo1332A();
    }

    public C1552z(Context context) {
        this.f6148b = context;
    }

    /* renamed from: k */
    public static C1552z m6890k(Context context) {
        return new C1552z(context);
    }

    /* renamed from: b */
    public C1552z m6891b(Intent intent) {
        this.f6147a.add(intent);
        return this;
    }

    /* renamed from: d */
    public C1552z m6892d(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f6148b.getPackageManager());
        }
        if (component != null) {
            m6894i(component);
        }
        m6891b(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public C1552z m6893f(Activity activity) {
        Intent intentMo1332A = activity instanceof a ? ((a) activity).mo1332A() : null;
        if (intentMo1332A == null) {
            intentMo1332A = AbstractC1536j.m6769a(activity);
        }
        if (intentMo1332A != null) {
            ComponentName component = intentMo1332A.getComponent();
            if (component == null) {
                component = intentMo1332A.resolveActivity(this.f6148b.getPackageManager());
            }
            m6894i(component);
            m6891b(intentMo1332A);
        }
        return this;
    }

    /* renamed from: i */
    public C1552z m6894i(ComponentName componentName) {
        int size = this.f6147a.size();
        try {
            Intent intentM6770b = AbstractC1536j.m6770b(this.f6148b, componentName);
            while (intentM6770b != null) {
                this.f6147a.add(size, intentM6770b);
                intentM6770b = AbstractC1536j.m6770b(this.f6148b, intentM6770b.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e11);
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f6147a.iterator();
    }

    /* renamed from: l */
    public void m6895l() {
        m6896o(null);
    }

    /* renamed from: o */
    public void m6896o(Bundle bundle) {
        if (this.f6147a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f6147a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (ContextCompat.m6913q(this.f6148b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f6148b.startActivity(intent);
    }
}
