package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class LRUCache<K, V> {
  private class Node {
    K key;
    V value;
    Node prev, next;

    Node(K k, V v) {
      this.key = k;
      this.value = v;
    }
  }

  private final int capacity;
  private final Map<K, Node> map;
  private final Node head, tail;
  private final ReentrantLock lock = new ReentrantLock();

  public LRUCache(int capacity) {
    this.map = new HashMap<>();
    this.capacity = capacity;
    this.head = new Node(null, null);
    this.tail = new Node(null, null);
    head.next = tail;
    tail.prev = head;
  }

  public V get(K key) {
    lock.lock();
    try {
      Node node = map.get(key);
      if (node == null) {
        return null;
      }
      moveToHead(node);
      return node.value;
    } finally {
      lock.unlock();
    }
  }

  public void put(K key, V value) {
    lock.lock();
    try {
      if (map.containsKey(key)) {
        Node node = map.get(key);
        node.value = value;
        moveToHead(node);
      } else {
        if (map.size() >= capacity) {
          Node lru = tail.prev;
          removeNode(lru);
          map.remove(lru.key);
        }
        Node newNode = new Node(key, value);
        map.put(key, newNode);
        addToHead(newNode);
      }
    } finally {
      lock.unlock();
    }
  }

  private void removeNode(Node node) {
    node.prev.next = node.next;
    node.next.prev = node.prev;
  }

  private void addToHead(Node node) {
    node.next = head.next;
    node.next.prev = node;
    node.prev = head;
    head.next = node;
  }

  private void moveToHead(Node node) {
    removeNode(node);
    addToHead(node);
  }
}
