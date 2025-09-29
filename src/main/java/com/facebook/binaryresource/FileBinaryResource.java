package com.facebook.binaryresource;

import com.facebook.common.internal.Files;
import defpackage.rt0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class FileBinaryResource implements BinaryResource {
    public static final Companion Companion = new Companion(null);
    private final File file;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FileBinaryResource create(File file) {
            rt0.f(file, "file");
            return new FileBinaryResource(file, null);
        }

        public final FileBinaryResource createOrNull(File file) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (file != null) {
                return new FileBinaryResource(file, defaultConstructorMarker);
            }
            return null;
        }
    }

    public /* synthetic */ FileBinaryResource(File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(file);
    }

    public static final FileBinaryResource create(File file) {
        return Companion.create(file);
    }

    public static final FileBinaryResource createOrNull(File file) {
        return Companion.createOrNull(file);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof FileBinaryResource)) {
            return false;
        }
        return rt0.a(this.file, ((FileBinaryResource) obj).file);
    }

    public final File getFile() {
        return this.file;
    }

    public int hashCode() {
        return this.file.hashCode();
    }

    @Override // com.facebook.binaryresource.BinaryResource
    public InputStream openStream() throws IOException {
        return new FileInputStream(this.file);
    }

    @Override // com.facebook.binaryresource.BinaryResource
    public byte[] read() throws Throwable {
        byte[] byteArray = Files.toByteArray(this.file);
        rt0.e(byteArray, "toByteArray(file)");
        return byteArray;
    }

    @Override // com.facebook.binaryresource.BinaryResource
    public long size() {
        return this.file.length();
    }

    private FileBinaryResource(File file) {
        this.file = file;
    }
}
