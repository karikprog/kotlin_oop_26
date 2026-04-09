package org.example


class SingleLinkedList : CustomList {

    private class Node(value: Int) {
        var value: Int = value
        var next: Node? = null
    }

    private var head: Node? = null
    private var tail: Node? = null
    private var length = 0

    override val size: Int
        get() = length

    override fun add(element: Int) {
        val newNode = Node(element)
        if (length == 0) {
            head = newNode
        } else {
            tail?.next = newNode
        }

        tail = newNode
        length++
    }

    override operator fun set(index: Int, value: Int) {
        if (index > length - 1 || index < 0) {
            throw IndexOutOfBoundsException("Index $index, size $length")
        }
        if (index == length - 1) {
            tail?.value = value
            return
        }
        var currVal = head
        for (i in 0 until index) {
            currVal = currVal?.next
        }
        currVal?.value = value
    }

    override fun addFirst(element: Int) {
        val newNode = Node(element)
        if (length == 0) {
            head = newNode
            tail = newNode
        } else {
            newNode.next = head
            head = newNode
        }
        length++
    }

    override operator fun get(index: Int): Int {
        if (index > length - 1 || index < 0) {
            throw IndexOutOfBoundsException("Index $index, size $length")
        }
        var currNode = head
        for (i in 0 until index) {
            currNode = currNode?.next
        }

        return currNode?.value ?: throw IllegalStateException("List structure is corrupted")
    }

    override fun indexOf(element: Int): Int {
        var currNode = head
        var i = 0
        while (currNode != null) {
            if (currNode.value == element) {
                return i
            }
            i++
            currNode = currNode.next
        }
        return -1
    }

    override fun remove(element: Int): Boolean {
        if (head == null) {
            return false
        }
        if (head?.value == element) {
            head = head?.next
            length--
            if (head == null) {
                tail = null
            }

            return true
        }
        var preNode = head
        var currNode = head?.next
        while (currNode != null) {
            if (currNode.value == element) {
                if (currNode == tail) {
                    tail = preNode
                }
                preNode?.next = currNode.next
                length--
                return true
            }
            preNode = preNode?.next
            currNode = currNode.next
        }

        return false
    }

    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            private var current = head
            override fun hasNext(): Boolean {
                return current != null
            }

            override fun next(): Int {
                val node = current ?: throw NoSuchElementException()
                val value = node.value
                current = node.next
                return value
            }
        }
    }

    companion object {
        fun singleLinkedListOf(vararg items: Int) =
            items.fold(SingleLinkedList()) { list, item ->
                list.also { it.add(item) }
            }
    }
}

