package com.example.govefficientapp.Utils;

import java.util.*;
import java.util.function.Function;

/**
 * Red‑Black Tree based ordered map implementation backed by an *intrusive*
 * {@code Node} structure. All operations run in <em>O(log n)</em> time in
 * the worst case, except for linear‑time traversals such as {@link #values()}.
 *
 * <p><strong>Design notes</strong>:
 * <ul>
 *   <li>Keys must implement {@link Comparable} (natural ordering).</li>
 *   <li>The implementation is <em>not</em> thread‑safe.</li>
 *   <li>Only a subset of the full {@code java.util.TreeMap} API that is needed
 *       by the GovEfficientApp code base is provided.</li>
 * </ul>
 * </p>
 *
 * @param <K> key type, must be {@link Comparable}
 * @param <V> value type
 *
 * @author Shengjie Liu
 * @version 1.0
 */
public class RBTreeMap<K, V> {

    /** Node colour flag for readability. */
    private static final boolean RED   = true;
    /** Node colour flag for readability. */
    private static final boolean BLACK = false;

    /**
     * A single node in the red‑black tree. The class is deliberately kept
     * {@code public} so that callers can use it for iteration helpers
     * (e.g. {@link #successor(Node)}).
     */
    public static final class Node<K, V> {
        /** Key associated with this node. */
        public K key;
        /** Value stored at this node. */
        public V value;
        /** Left child; may be {@code null}. */
        Node<K, V> left;
        /** Right child; may be {@code null}. */
        Node<K, V> right;
        /** Parent pointer to enable upward traversal. */
        Node<K, V> parent;
        /** Node colour: {@link #RED} or {@link #BLACK}. */
        boolean color = RED;

        Node(K k, V v, Node<K, V> p) {
            key = k;
            value = v;
            parent = p;
        }
    }

    /** Root of the tree; {@code null} for an empty map. */
    private Node<K, V> root;
    /** Cached size of the map. */
    private int size = 0;

    /* -------------------------------------------------------------
     *  Fundamental helpers
     * ------------------------------------------------------------- */

    @SuppressWarnings("unchecked")
    private int cmp(K k1, K k2) {
        // Use the keys' natural ordering.
        return ((Comparable<? super K>) k1).compareTo(k2);
    }

    private static <K, V> boolean colorOf(Node<K, V> n) { return n == null ? BLACK : n.color; }
    private static <K, V> Node<K, V> parentOf(Node<K, V> n) { return n == null ? null : n.parent; }
    private static <K, V> void setColor(Node<K, V> n, boolean c) { if (n != null) n.color = c; }

    /* -------------------------------------------------------------
     *  Rotations
     * ------------------------------------------------------------- */

    /**
     * Rotate the subtree rooted at {@code p} leftwards:
     * <pre>
     *    p                    r
     *     \       -->        / \
     *      r               p   C
     *     / \               \
     *    B   C               B
     * </pre>
     */
    private void rotateLeft(Node<K, V> p) {
        Node<K, V> r = p.right;
        p.right = r.left;
        if (r.left != null) r.left.parent = p;
        r.parent = p.parent;
        if (p.parent == null)            root = r;
        else if (p == p.parent.left)     p.parent.left = r;
        else                             p.parent.right = r;
        r.left = p;
        p.parent = r;
    }

    /**
     * Symmetric right‑rotation for the {@link #rotateLeft(Node)} operation.
     */
    private void rotateRight(Node<K, V> p) {
        Node<K, V> l = p.left;
        p.left = l.right;
        if (l.right != null) l.right.parent = p;
        l.parent = p.parent;
        if (p.parent == null)            root = l;
        else if (p == p.parent.right)    p.parent.right = l;
        else                             p.parent.left = l;
        l.right = p;
        p.parent = l;
    }

    /* -------------------------------------------------------------
     *  Re‑balancing after insertion
     * ------------------------------------------------------------- */

    /**
     * Restore the red‑black properties after inserting {@code x}.
     *
     * <p>The algorithm follows the textbook cases (CLR §13.3) using parent,
     * uncle and grandparent relationships.</p>
     */
    private void fixAfterInsertion(Node<K, V> x) {
        x.color = RED;
        while (x != null && x != root && colorOf(parentOf(x)) == RED) {
            if (parentOf(x) == parentOf(parentOf(x)).left) {
                Node<K, V> y = parentOf(parentOf(x)).right; // uncle
                if (colorOf(y) == RED) {                    // Case 1
                    setColor(parentOf(x), BLACK);
                    setColor(y, BLACK);
                    setColor(parentOf(parentOf(x)), RED);
                    x = parentOf(parentOf(x));
                } else {
                    if (x == parentOf(x).right) {           // Case 2
                        x = parentOf(x);
                        rotateLeft(x);
                    }
                    // Case 3
                    setColor(parentOf(x), BLACK);
                    setColor(parentOf(parentOf(x)), RED);
                    rotateRight(parentOf(parentOf(x)));
                }
            } else {
                // Symmetric to the above with "left" and "right" exchanged.
                Node<K, V> y = parentOf(parentOf(x)).left;
                if (colorOf(y) == RED) {
                    setColor(parentOf(x), BLACK);
                    setColor(y, BLACK);
                    setColor(parentOf(parentOf(x)), RED);
                    x = parentOf(parentOf(x));
                } else {
                    if (x == parentOf(x).left) {
                        x = parentOf(x);
                        rotateRight(x);
                    }
                    setColor(parentOf(x), BLACK);
                    setColor(parentOf(parentOf(x)), RED);
                    rotateLeft(parentOf(parentOf(x)));
                }
            }
        }
        setColor(root, BLACK);
    }

    /* -------------------------------------------------------------
     *  Public API
     * ------------------------------------------------------------- */

    /**
     * Associates the specified value with the specified key.
     *
     * @param key   key with which the specified value is to be associated
     * @param value value to be associated
     * @return the previous value associated with {@code key}, or {@code null}
     *         if there was no mapping
     * @throws ClassCastException if the key's type prevents it from being
     *         compared to existing keys
     */
    public V put(K key, V value) {
        if (root == null) {
            root = new Node<>(key, value, null);
            setColor(root, BLACK);
            size = 1;
            return null;
        }
        Node<K, V> p = root, parent = null;
        int c = 0;
        while (p != null) {
            parent = p;
            c = cmp(key, p.key);
            if (c < 0)       p = p.left;
            else if (c > 0)  p = p.right;
            else { // overwrite existing
                V old = p.value;
                p.value = value;
                return old;
            }
        }
        Node<K, V> e = new Node<>(key, value, parent);
        if (c < 0) parent.left = e; else parent.right = e;
        fixAfterInsertion(e);
        size++;
        return null;
    }

    /**
     * Returns the value to which the specified key is mapped, or {@code null}
     * if this map contains no mapping for the key.
     */
    public V get(Object o) { return get(root, (K) o); }

    /**
     * If the specified key is not already associated with a value, attempts
     * to compute its value using the given mapping function and enters it.
     *
     * @param key key with which the computed value is to be associated
     * @param fn  mapping function
     * @return current (existing or computed) value for the specified key
     */
    public V computeIfAbsent(K key, Function<? super K, ? extends V> fn) {
        V v = get(key);
        if (v == null) { v = fn.apply(key); put(key, v); }
        return v;
    }

    /** @return number of key‑value mappings in the map */
    public int size() { return size; }

    /** @return {@code true} if the map contains no key‑value mappings */
    public boolean isEmpty() { return size == 0; }

    /** Removes all mappings from this map. */
    public void clear() { root = null; size = 0; }

    /**
     * Returns a view of the portion of this map whose keys are greater than
     * (or optionally equal to) {@code fromKey}.
     *
     * @param fromKey   lower bound key
     * @param inclusive whether {@code fromKey} itself should be included
     * @return a new {@code RBTreeMap} containing the requested slice
     */
    public RBTreeMap<K, V> tailMap(K fromKey, boolean inclusive) {
        RBTreeMap<K, V> out = new RBTreeMap<>();
        tailCollect(root, fromKey, inclusive, out);
        return out;
    }

    /**
     * Collect helper for {@link #tailMap(Object, boolean)} using DFS.
     */
    private void tailCollect(Node<K, V> n, K fk, boolean inc, RBTreeMap<K, V> out) {
        if (n == null) return;
        int c = cmp(fk, n.key);
        if (c < 0 || (inc && c == 0)) {
            out.put(n.key, n.value);
            tailCollect(n.left, fk, inc, out);
            tailCollect(n.right, fk, inc, out);
        } else {
            tailCollect(n.right, fk, inc, out);
        }
    }

    /**
     * Returns an inorder list of all values stored in the map.
     */
    public List<V> values() {
        List<Node<K, V>> list = new ArrayList<>();
        inorder(root, list);
        List<V> vs = new ArrayList<>(list.size());
        for (Node<K, V> n : list) vs.add(n.value);
        return vs;
    }

    /* -------------------------------------------------------------
     *  Traversal helpers
     * ------------------------------------------------------------- */

    private void inorder(Node<K, V> n, List<Node<K, V>> acc) {
        if (n == null) return;
        inorder(n.left, acc);
        acc.add(n);
        inorder(n.right, acc);
    }

    /**
     * Finds the first node whose key is greater than or equal to
     * {@code target}. Equivalent to a lower‑bound search.
     */
    public Node<K, V> firstGreaterOrEqual(K target) {
        Node<K, V> cur = root, res = null;
        while (cur != null) {
            int cmp = cmp(target, cur.key);
            if (cmp <= 0) {
                res = cur;
                cur = cur.left;
            } else {
                cur = cur.right;
            }
        }
        return res;
    }

    /**
     * Returns the successor of the given node in an inorder traversal,
     * or {@code null} if the supplied node has the greatest key.
     */
    public Node<K, V> successor(Node<K, V> n) {
        if (n == null) return null;
        if (n.right != null) {
            n = n.right;
            while (n.left != null) n = n.left;
            return n;
        }
        Node<K, V> p = n.parent;
        while (p != null && n == p.right) {
            n = p;
            p = p.parent;
        }
        return p;
    }

    /* -------------------------------------------------------------
     *  Private helpers
     * ------------------------------------------------------------- */

    private V get(Node<K, V> n, K key) {
        while (n != null) {
            int c = cmp(key, n.key);
            if (c < 0)          n = n.left;
            else if (c > 0)     n = n.right;
            else                return n.value;
        }
        return null;
    }

}
