package p009a5;

import anet.channel.statist.StatObject;
import p424n5.C19388a;
import p424n5.C19389b;

/* renamed from: a5.a */
/* loaded from: classes.dex */
public abstract class AbstractC0115a {

    /* renamed from: a */
    public static volatile InterfaceC0117c f219a = new a(null);

    /* renamed from: b */
    public static volatile InterfaceC0117c f220b = null;

    /* renamed from: a5.a$a */
    public static class a implements InterfaceC0117c {

        /* renamed from: a */
        public InterfaceC0117c f221a;

        public a(InterfaceC0117c interfaceC0117c) {
            this.f221a = interfaceC0117c;
        }

        @Override // p009a5.InterfaceC0117c
        /* renamed from: a */
        public void mo390a(C19388a c19388a) {
            InterfaceC0117c interfaceC0117c = this.f221a;
            if (interfaceC0117c != null) {
                interfaceC0117c.mo390a(c19388a);
            }
        }

        @Override // p009a5.InterfaceC0117c
        /* renamed from: b */
        public void mo391b(C19389b c19389b) {
            InterfaceC0117c interfaceC0117c = this.f221a;
            if (interfaceC0117c != null) {
                interfaceC0117c.mo391b(c19389b);
            }
        }

        @Override // p009a5.InterfaceC0117c
        /* renamed from: c */
        public void mo392c(StatObject statObject) {
            if (AbstractC0115a.f220b != null) {
                AbstractC0115a.f220b.mo392c(statObject);
            }
            InterfaceC0117c interfaceC0117c = this.f221a;
            if (interfaceC0117c != null) {
                interfaceC0117c.mo392c(statObject);
            }
        }
    }

    /* renamed from: b */
    public static InterfaceC0117c m388b() {
        return f219a;
    }

    /* renamed from: c */
    public static void m389c(InterfaceC0117c interfaceC0117c) {
        f219a = new a(interfaceC0117c);
    }
}
