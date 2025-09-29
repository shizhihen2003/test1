package com.facebook.systrace;

import defpackage.qf2;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public class Systrace {
    public static final long TRACE_TAG_REACT_APPS = 0;
    public static final long TRACE_TAG_REACT_FRESCO = 0;
    public static final long TRACE_TAG_REACT_JAVA_BRIDGE = 0;
    public static final long TRACE_TAG_REACT_JS_VM_CALLS = 0;
    public static final long TRACE_TAG_REACT_VIEW = 0;

    public enum EventScope {
        THREAD('t'),
        PROCESS('p'),
        GLOBAL('g');

        private final char mCode;

        EventScope(char c) {
            this.mCode = c;
        }

        public char getCode() {
            return this.mCode;
        }
    }

    public static void beginAsyncSection(long j, String str, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        qf2.a(str, i);
    }

    public static void beginSection(long j, String str) {
        qf2.c(str);
    }

    public static void endAsyncFlow(long j, String str, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        endAsyncSection(j, str, i);
    }

    public static void endAsyncSection(long j, String str, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        qf2.d(str, i);
    }

    public static void endSection(long j) {
        qf2.f();
    }

    public static boolean isTracing(long j) {
        return false;
    }

    public static void registerListener(TraceListener traceListener) {
    }

    public static void startAsyncFlow(long j, String str, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        beginAsyncSection(j, str, i);
    }

    public static void stepAsyncFlow(long j, String str, int i) {
    }

    public static void traceCounter(long j, String str, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        qf2.j(str, i);
    }

    public static void traceInstant(long j, String str, EventScope eventScope) {
    }

    public static void unregisterListener(TraceListener traceListener) {
    }

    public static void beginAsyncSection(long j, String str, int i, long j2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        beginAsyncSection(j, str, i);
    }

    public static void endAsyncSection(long j, String str, int i, long j2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        endAsyncSection(j, str, i);
    }
}
