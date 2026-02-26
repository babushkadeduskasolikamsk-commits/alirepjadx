package p498pu;

import android.support.v4.media.AbstractC0272a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p473ou.AbstractC19974d;

/* renamed from: pu.a */
/* loaded from: classes.dex */
public class C20288a {

    /* renamed from: a */
    public List f59721a = new ArrayList();

    /* renamed from: b */
    public ArrayList f59722b = new ArrayList();

    /* renamed from: a */
    public void m64947a(AbstractC19974d abstractC19974d) {
        synchronized (this.f59722b) {
            if (abstractC19974d != null) {
                try {
                    if (!this.f59722b.contains(abstractC19974d)) {
                        this.f59722b.add(abstractC19974d);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: b */
    public void m64948b() {
        Iterator it = this.f59721a.iterator();
        while (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
        }
        this.f59721a.clear();
        synchronized (this.f59722b) {
            try {
                Iterator it2 = this.f59722b.iterator();
                while (it2.hasNext()) {
                    AbstractC19974d abstractC19974d = (AbstractC19974d) it2.next();
                    if (abstractC19974d != null) {
                        abstractC19974d.m64225e();
                    }
                }
                this.f59722b.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public void m64949c(AbstractC19974d abstractC19974d) {
        synchronized (this.f59722b) {
            if (abstractC19974d != null) {
                try {
                    this.f59722b.remove(abstractC19974d);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
