package com.aliexpress.component.photopicker.crop;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import ru.aliexpress.buyer.core.activity.CoreActivity;

/* renamed from: com.aliexpress.component.photopicker.crop.d */
/* loaded from: classes4.dex */
public abstract class AbstractActivityC7911d extends CoreActivity {

    /* renamed from: D */
    public final ArrayList f24361D = new ArrayList();

    /* renamed from: com.aliexpress.component.photopicker.crop.d$a */
    public static class a implements b {
        @Override // com.aliexpress.component.photopicker.crop.AbstractActivityC7911d.b
        /* renamed from: a */
        public void mo29763a(AbstractActivityC7911d abstractActivityC7911d) {
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.crop.d$b */
    public interface b {
        /* renamed from: a */
        void mo29763a(AbstractActivityC7911d abstractActivityC7911d);

        /* renamed from: b */
        void mo29760b(AbstractActivityC7911d abstractActivityC7911d);

        /* renamed from: c */
        void mo29761c(AbstractActivityC7911d abstractActivityC7911d);

        /* renamed from: d */
        void mo29762d(AbstractActivityC7911d abstractActivityC7911d);
    }

    /* renamed from: h2 */
    public void mo29700h2(b bVar) {
        if (this.f24361D.contains(bVar)) {
            return;
        }
        this.f24361D.add(bVar);
    }

    /* renamed from: i2 */
    public void mo29701i2(b bVar) {
        this.f24361D.remove(bVar);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Iterator it = this.f24361D.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo29763a(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Iterator it = this.f24361D.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo29761c(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        Iterator it = this.f24361D.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo29760b(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        Iterator it = this.f24361D.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo29762d(this);
        }
    }
}
