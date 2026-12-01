package io.github.coderodde.util.sorting;

/**
 * Implements an integer sorting algorithm. It first finds the integer range
 * that covers the data most tightly. Then, it bucketizes each array element
 * into (sorted) buckets. The buckets are sorted by the AVL-tree algorithm. When
 * all the data is bucketized, the algorithm marches through them dumping all
 * the data on its way to the input array.
 */
public final class IntInterpolationTreeSort {

    private static final int MIN = 0;
    private static final int MAX = 1;
    
    private IntInterpolationTreeSort() {}

    // The AVL-tree node class.
    private static final class TreeNode {
        TreeNode left;
        TreeNode right;
        TreeNode parent;
        int height;
        int element;
        int count = 1;
        
        TreeNode(int element) {
            this.element = element;
        }
        
        // Returns the minimum node rooted at this node:
        TreeNode minimum() {
            TreeNode minimumNode = this;
            
            while (minimumNode.left != null) {
                minimumNode = minimumNode.left;
            }
            
            return minimumNode;
        }
        
        // Returns the successor node of this node. Returns 'null' if this node
        // has no successor:
        TreeNode successor() {
            if (right != null) {
                return right.minimum();
            }
            
            TreeNode parentNode  = parent;
            TreeNode currentNode = this; 
            
            while (parentNode != null && parentNode.right == currentNode) {
                currentNode = parentNode;
                parentNode  = parentNode.parent;
            }
            
            return parentNode;
        }
    }
    
    /**
     * Sorts the input array from index {@code from} (inclusive) to {@code to}
     * (exclusive).
     * 
     * @param array the array holding the range to sort.
     * @param from  the smallest index.
     * @param to    the largest index plus one.
     */
    public static void sort(int[] array, int from, int to) {
        int rangeLength = to - from;
        
        if (rangeLength < 2) {
            // Trivially sorted:
            return;
        }
        
        int[] stats = new int[2];
        
        loadStats(array, 
                  from, 
                  to, 
                  stats);
        
        int min = stats[MIN];
        int max = stats[MAX];
        
        if (min == max) {
            // Trivially sorted.
            return;
        }
        
        long valueRange     = (long) max - min + 1L;
        int numberOfBuckets = (int) Math.ceil(Math.sqrt(rangeLength));
        TreeNode[] buckets  = new TreeNode[numberOfBuckets];
        
        // Build the buckets:
        for (int i = from; i < to; ++i) {
            int element = array[i];
            
            int bucketIndex = computeBucketIndex(element, 
                                                 min,
                                                 valueRange,
                                                 numberOfBuckets);
            
            insertIntoBucket(buckets,
                             bucketIndex, 
                             element);
        }
        
        // Now go dump the buckets to the input array:
        int index = from;
        
        for (TreeNode bucketRootNode : buckets) {
            if (bucketRootNode != null) {
                TreeNode node = bucketRootNode.minimum();
                
                while (node != null) {
                    int count = node.count;

                    // Dump with possible repetitions:
                    for (int i = 0; i != count; ++i) {
                        array[index++] = node.element;
                    }
                    
                    node = node.successor();
                }
            }
        }
    }
    
    public static void sort(int[] array) {
        sort(array, 0, array.length);
    }
    
    // Loads the minimum and maximum integers.
    private static void loadStats(int[] array,
                                  int from, 
                                  int to, 
                                  int[] stats) {
        int min = array[from];
        int max = min;
        
        for (int i = from + 1; i < to; ++i) {
            int elem = array[i];
            
            min = Math.min(min, elem);
            max = Math.max(max, elem);
        }
        
        stats[MIN] = min;
        stats[MAX] = max;
    }
    
    // 
    private static void insertIntoBucket(TreeNode[] buckets, 
                                         int bucketIndex, 
                                         int element) {
        TreeNode root    = buckets[bucketIndex];
        
        if (root == null) {
            buckets[bucketIndex] = new TreeNode(element);
            return;
        }
        
        TreeNode current = root;
        TreeNode parent  = null;
        
        while (current != null) {
            int currentElement = current.element;
            
            if (currentElement == element) {
                current.count++;
                return;
            }
            
            parent = current;
            
            current = element < currentElement
                    ? current.left
                    : current.right;
        }
        
        TreeNode newNode = new TreeNode(element);
        newNode.parent   = parent;
        
        if (element < parent.element) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }
        
        balance(parent);
        
        if (root.parent != null) {
            buckets[bucketIndex] = root.parent;
        }
    }
    
    private static void balance(TreeNode node) {
        while (node != null) {
            int oldHeight = node.height;
            
            updateHeight(node);
            
            int balanceFactor = getBalanceFactor(node);
            
            if (balanceFactor > 1) {
                if (getBalanceFactor(node.left) < 0) {
                    rotateLeft(node.left);
                }
                
                rotateRight(node);
                return;
            }
            
            if (balanceFactor < -1) {
                if (getBalanceFactor(node.right) > 0) {
                    rotateRight(node.right);
                }
                
                rotateLeft(node);
                return;
            }
            
            if (node.height == oldHeight) {
                return;
            }
            
            node = node.parent;
        }
    }
    
    private static void rotateLeft(TreeNode node) {
        TreeNode right  = node.right;
        TreeNode parent = node.parent;
        
        node.right = right.left;
        
        if (node.right != null) {
            node.right.parent = node;
        }
        
        right.left   = node;
        right.parent = parent;
        node.parent  = right;
        
        if (parent != null) {
            if (parent.left == node) {
                parent.left = right;
            } else {
                parent.right = right;
            }
        }
        
        updateHeight(node);
        updateHeight(right);
    }
    
    private static void rotateRight(TreeNode node) {
        TreeNode left   = node.left;
        TreeNode parent = node.parent;
        
        node.left = left.right;
        
        if (node.left != null) {
            node.left.parent = node;
        }
        
        left.right  = node;
        left.parent = parent;
        node.parent = left;
        
        if (parent != null) {
            if (parent.left == node) {
                parent.left = left;
            } else {
                parent.right = left;
            }
        }
        
        updateHeight(node);
        updateHeight(left);
    }
    
    private static void updateHeight(TreeNode node) {
        node.height = 1 + Math.max(height(node.left),
                                   height(node.right));
    }
    
    private static int getBalanceFactor(TreeNode node) {
        return height(node.left) - height(node.right);
    }
    
    private static int height(TreeNode node) {
        return node == null ? -1 : node.height;
    }
    
    private static int computeBucketIndex(int element,
                                          int min,
                                          long valueRange,
                                          int numberOfBuckets) {
        
        return (int)(((long) element - min) * numberOfBuckets / valueRange);
    }
}
