package com.google.common.p115io;

import com.google.common.base.InterfaceC11268p;
import com.google.common.base.ParametricNullness;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.File;

/* loaded from: classes5.dex */
enum Files$FilePredicate implements InterfaceC11268p {
    IS_DIRECTORY { // from class: com.google.common.io.Files$FilePredicate.1
        @Override // java.lang.Enum
        public String toString() {
            return "Files.isDirectory()";
        }

        @Override // com.google.common.p115io.Files$FilePredicate, com.google.common.base.InterfaceC11268p
        public boolean apply(File file) {
            return file.isDirectory();
        }
    },
    IS_FILE { // from class: com.google.common.io.Files$FilePredicate.2
        @Override // java.lang.Enum
        public String toString() {
            return "Files.isFile()";
        }

        @Override // com.google.common.p115io.Files$FilePredicate, com.google.common.base.InterfaceC11268p
        public boolean apply(File file) {
            return file.isFile();
        }
    };

    @Override // com.google.common.base.InterfaceC11268p
    @CanIgnoreReturnValue
    public abstract /* synthetic */ boolean apply(@ParametricNullness Object obj);

    /* synthetic */ Files$FilePredicate(AbstractC11675a abstractC11675a) {
        this();
    }
}
