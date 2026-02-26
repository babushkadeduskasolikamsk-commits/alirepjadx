package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* renamed from: com.bumptech.glide.load.engine.h */
/* loaded from: classes.dex */
public abstract class AbstractC8354h {

    /* renamed from: a */
    public static final AbstractC8354h f25770a = new a();

    /* renamed from: b */
    public static final AbstractC8354h f25771b = new b();

    /* renamed from: c */
    public static final AbstractC8354h f25772c = new c();

    /* renamed from: d */
    public static final AbstractC8354h f25773d = new d();

    /* renamed from: e */
    public static final AbstractC8354h f25774e = new e();

    /* renamed from: com.bumptech.glide.load.engine.h$a */
    public class a extends AbstractC8354h {
        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: a */
        public boolean mo31543a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: b */
        public boolean mo31544b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: c */
        public boolean mo31545c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: d */
        public boolean mo31546d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.h$b */
    public class b extends AbstractC8354h {
        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: a */
        public boolean mo31543a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: b */
        public boolean mo31544b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: c */
        public boolean mo31545c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: d */
        public boolean mo31546d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.h$c */
    public class c extends AbstractC8354h {
        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: a */
        public boolean mo31543a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: b */
        public boolean mo31544b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: c */
        public boolean mo31545c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: d */
        public boolean mo31546d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.h$d */
    public class d extends AbstractC8354h {
        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: a */
        public boolean mo31543a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: b */
        public boolean mo31544b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: c */
        public boolean mo31545c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: d */
        public boolean mo31546d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.h$e */
    public class e extends AbstractC8354h {
        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: a */
        public boolean mo31543a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: b */
        public boolean mo31544b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: c */
        public boolean mo31545c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC8354h
        /* renamed from: d */
        public boolean mo31546d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z11 && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    /* renamed from: a */
    public abstract boolean mo31543a();

    /* renamed from: b */
    public abstract boolean mo31544b();

    /* renamed from: c */
    public abstract boolean mo31545c(DataSource dataSource);

    /* renamed from: d */
    public abstract boolean mo31546d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy);
}
