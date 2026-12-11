package kotlin.io.path;

import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
/* loaded from: classes.jar:kotlin/io/path/PathTreeWalk$$ExternalSyntheticApiModelOutline0.class */
public final /* synthetic */ class PathTreeWalk$$ExternalSyntheticApiModelOutline0 {
    public static /* bridge */ /* synthetic */ Class m() {
        return BasicFileAttributes.class;
    }

    public static /* bridge */ /* synthetic */ DirectoryStream m(Object obj) {
        return (DirectoryStream) obj;
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ FileSystemException m2252m(Object obj) {
        return (FileSystemException) obj;
    }

    public static /* synthetic */ FileSystemException m(String str) {
        return new FileSystemException(str);
    }

    public static /* synthetic */ FileSystemException m(String str, String str2, String str3) {
        return new FileSystemException(str, str2, str3);
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* synthetic */ FileSystemLoopException m2253m(String str) {
        return new FileSystemLoopException(str);
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ FileVisitResult m2256m(Object obj) {
        return (FileVisitResult) obj;
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ FileVisitor m2257m(Object obj) {
        return (FileVisitor) obj;
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* synthetic */ NoSuchFileException m2259m(String str, String str2, String str3) {
        return new NoSuchFileException(str, str2, str3);
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Path m2260m(Object obj) {
        return (Path) obj;
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ SecureDirectoryStream m2263m(Object obj) {
        return (SecureDirectoryStream) obj;
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ BasicFileAttributeView m2266m(Object obj) {
        return (BasicFileAttributeView) obj;
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ BasicFileAttributes m2267m(Object obj) {
        return (BasicFileAttributes) obj;
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* synthetic */ void m2272m() {
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m2273m(Object obj) {
        return obj instanceof SecureDirectoryStream;
    }

    public static /* bridge */ /* synthetic */ Class m$1() {
        return BasicFileAttributeView.class;
    }

    /* renamed from: m$1  reason: collision with other method in class */
    public static /* synthetic */ void m2282m$1() {
    }

    /* renamed from: m$2  reason: collision with other method in class */
    public static /* synthetic */ void m2285m$2() {
    }
}
