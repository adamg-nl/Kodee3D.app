package com.jetbrains.common.logging

fun <A> with(
    k1: LogField<A>, v1: A
): Map<LogField<*>, Any?> = mapOf(k1 to v1)

fun <A, B> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2)

fun <A, B, C> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3)

fun <A, B, C, D> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4)

fun <A, B, C, D, E> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5)

fun <A, B, C, D, E, F> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6)

fun <A, B, C, D, E, F, G> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7)

fun <A, B, C, D, E, F, G, H> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8)

fun <A, B, C, D, E, F, G, H, I> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9)

fun <A, B, C, D, E, F, G, H, I, J> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10)

fun <A, B, C, D, E, F, G, H, I, J, K> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J,
    k11: LogField<K>, v11: K
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10, k11 to v11)

fun <A, B, C, D, E, F, G, H, I, J, K, L> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J,
    k11: LogField<K>, v11: K,
    k12: LogField<L>, v12: L
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10, k11 to v11, k12 to v12)

fun <A, B, C, D, E, F, G, H, I, J, K, L, M> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J,
    k11: LogField<K>, v11: K,
    k12: LogField<L>, v12: L,
    k13: LogField<M>, v13: M
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10, k11 to v11, k12 to v12, k13 to v13)

fun <A, B, C, D, E, F, G, H, I, J, K, L, M, N> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J,
    k11: LogField<K>, v11: K,
    k12: LogField<L>, v12: L,
    k13: LogField<M>, v13: M,
    k14: LogField<N>, v14: N
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10, k11 to v11, k12 to v12, k13 to v13, k14 to v14)

fun <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J,
    k11: LogField<K>, v11: K,
    k12: LogField<L>, v12: L,
    k13: LogField<M>, v13: M,
    k14: LogField<N>, v14: N,
    k15: LogField<O>, v15: O
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10, k11 to v11, k12 to v12, k13 to v13, k14 to v14, k15 to v15)

fun <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J,
    k11: LogField<K>, v11: K,
    k12: LogField<L>, v12: L,
    k13: LogField<M>, v13: M,
    k14: LogField<N>, v14: N,
    k15: LogField<O>, v15: O,
    k16: LogField<P>, v16: P
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10, k11 to v11, k12 to v12, k13 to v13, k14 to v14, k15 to v15, k16 to v16)

fun <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J,
    k11: LogField<K>, v11: K,
    k12: LogField<L>, v12: L,
    k13: LogField<M>, v13: M,
    k14: LogField<N>, v14: N,
    k15: LogField<O>, v15: O,
    k16: LogField<P>, v16: P,
    k17: LogField<Q>, v17: Q
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10, k11 to v11, k12 to v12, k13 to v13, k14 to v14, k15 to v15, k16 to v16, k17 to v17)

fun <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J,
    k11: LogField<K>, v11: K,
    k12: LogField<L>, v12: L,
    k13: LogField<M>, v13: M,
    k14: LogField<N>, v14: N,
    k15: LogField<O>, v15: O,
    k16: LogField<P>, v16: P,
    k17: LogField<Q>, v17: Q,
    k18: LogField<R>, v18: R
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10, k11 to v11, k12 to v12, k13 to v13, k14 to v14, k15 to v15, k16 to v16, k17 to v17, k18 to v18)

fun <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J,
    k11: LogField<K>, v11: K,
    k12: LogField<L>, v12: L,
    k13: LogField<M>, v13: M,
    k14: LogField<N>, v14: N,
    k15: LogField<O>, v15: O,
    k16: LogField<P>, v16: P,
    k17: LogField<Q>, v17: Q,
    k18: LogField<R>, v18: R,
    k19: LogField<S>, v19: S
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10, k11 to v11, k12 to v12, k13 to v13, k14 to v14, k15 to v15, k16 to v16, k17 to v17, k18 to v18, k19 to v19)

fun <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T> with(
    k1: LogField<A>, v1: A,
    k2: LogField<B>, v2: B,
    k3: LogField<C>, v3: C,
    k4: LogField<D>, v4: D,
    k5: LogField<E>, v5: E,
    k6: LogField<F>, v6: F,
    k7: LogField<G>, v7: G,
    k8: LogField<H>, v8: H,
    k9: LogField<I>, v9: I,
    k10: LogField<J>, v10: J,
    k11: LogField<K>, v11: K,
    k12: LogField<L>, v12: L,
    k13: LogField<M>, v13: M,
    k14: LogField<N>, v14: N,
    k15: LogField<O>, v15: O,
    k16: LogField<P>, v16: P,
    k17: LogField<Q>, v17: Q,
    k18: LogField<R>, v18: R,
    k19: LogField<S>, v19: S,
    k20: LogField<T>, v20: T
): Map<LogField<*>, Any?> = mapOf(k1 to v1, k2 to v2, k3 to v3, k4 to v4, k5 to v5, k6 to v6, k7 to v7, k8 to v8, k9 to v9, k10 to v10, k11 to v11, k12 to v12, k13 to v13, k14 to v14, k15 to v15, k16 to v16, k17 to v17, k18 to v18, k19 to v19, k20 to v20)
