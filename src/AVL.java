public class AVL {

    static class Node {
        int key;
        Node left;
        Node right;
        int height;
        Node(int key){
            this.key = key;
            height=1;
        }
    }

    static class AVLTree {
        Node root;

        int height(Node node) {
            if (node == null) {
                return 0;
            }
            return node.height;
        }

        int BalanceFac(Node node) {
            if (node == null) {
                return 0;
            }
            int left = height(node.left);
            int right = height(node.right);
            return left - right;
        }

        Node rightRotate(Node y) {
            Node x = y.left;
            Node T = x.right;
            x.right = y;
            y.left = T;
            y.height = Math.max(height(y.left), height(y.right)) + 1;
            x.height = Math.max(height(x.left), height(x.right)) + 1;
            return x;
        }

        Node leftRotate(Node x) {
            Node y = x.right;
            Node T = y.left;
            y.left = x;
            x.right = T;

            x.height = Math.max(height(x.left), height(x.right)) + 1;
            y.height = Math.max(height(y.left), height(y.right)) + 1;
            return y;
        }

        Node insert(Node node, int key) {

            if (node == null)
                return new Node(key);

            if (key < node.key)
                node.left = insert(node.left, key);
            else if (key > node.key)
                node.right = insert(node.right, key);
            else
                return node;


            node.height = 1 + Math.max(height(node.left), height(node.right));


            int balance = BalanceFac(node);


            // LL
            if (balance > 1 && key < node.left.key)
                return rightRotate(node);

            // RR
            if (balance < -1 && key > node.right.key)
                return leftRotate(node);

            // LR
            if (balance > 1 && key > node.left.key) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }

            // RL
            if (balance < -1 && key < node.right.key) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }

            return node;
        }

        //متد عمومی
        void insert(int key) {
            root = insert(root, key);
        }
        Node minValueNode(Node node) {
            Node current = node;
            while (current.left != null)
                current = current.left;
            return current;
        }
        Node delete(Node root, int key) {

            if (root == null)
                return root;

            if (key < root.key)
                root.left = delete(root.left, key);

            else if (key > root.key)
                root.right = delete(root.right, key);

            else {


                // حالت یک فرزند یا بدون فرزند
                if ((root.left == null) || (root.right == null)) {
                    Node temp = null;

                    if (root.left != null)
                        temp = root.left;
                    else
                        temp = root.right;

                    // بدون فرزند
                    if (temp == null) {
                        root = null;
                    }
                    // یک فرزند
                    else {
                        root = temp;
                    }
                }
                // حالت دو فرزند
                else {
                    Node temp = minValueNode(root.right);
                    root.key = temp.key;
                    root.right = delete(root.right, temp.key);
                }
            }

            // اگر درخت فقط یک نود داشت
            if (root == null)
                return root;

            // 2. آپدیت ارتفاع
            root.height = Math.max(height(root.left), height(root.right)) + 1;

            // 3. بالانس
            int balance = BalanceFac(root);

            // 4. چهار حالت چرخش

            // LL
            if (balance > 1 && BalanceFac(root.left) >= 0)
                return rightRotate(root);

            // LR
            if (balance > 1 && BalanceFac(root.left) < 0) {
                root.left = leftRotate(root.left);
                return rightRotate(root);
            }

            // RR
            if (balance < -1 && BalanceFac(root.right) <= 0)
                return leftRotate(root);

            // RL
            if (balance < -1 && BalanceFac(root.right) > 0) {
                root.right = rightRotate(root.right);
                return leftRotate(root);
            }

            return root;
        }
        //متد عمومی
        void delete(int key) {
            root = delete(root, key);
        }

    }
}


