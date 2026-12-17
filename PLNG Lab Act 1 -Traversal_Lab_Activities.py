class Node:
    def __init__(self, value):
        self.value = value
        self.left = None
        self.right = None


def preorder(root):
    if root is None:
        return []
    return [root.value] + preorder(root.left) + preorder(root.right)


def inorder(root):
    if root is None:
        return []
    return inorder(root.left) + [root.value] + inorder(root.right)


def postorder(root):
    if root is None:
        return []
    return postorder(root.left) + postorder(root.right) + [root.value]


def show_traversals(root, title=""):
    if title != "":
        print(title)
    print("Preorder :", preorder(root))
    print("Inorder  :", inorder(root))
    print("Postorder:", postorder(root))


def insert(root, value):
    if root is None:
        return Node(value)
    if value < root.value:
        root.left = insert(root.left, value)
    elif value > root.value:
        root.right = insert(root.right, value)
    return root


def build_bst(values):
    root = None
    for value in values:
        root = insert(root, value)
    return root


def search(root, key):
    if root is None or root.value == key:
        return root
    if key < root.value:
        return search(root.left, key)
    return search(root.right, key)


def count_nodes(root):
    if root is None:
        return 0
    return 1 + count_nodes(root.left) + count_nodes(root.right)


def count_leaves(root):
    if root is None:
        return 0
    if root.left is None and root.right is None:
        return 1
    return count_leaves(root.left) + count_leaves(root.right)


def height(root):
    if root is None:
        return 0
    return 1 + max(height(root.left), height(root.right))


def sum_values(root):
    if root is None:
        return 0
    return root.value + sum_values(root.left) + sum_values(root.right)


def mirror_copy(root):
    if root is None:
        return None
    copy = Node(root.value)
    copy.left = mirror_copy(root.right)
    copy.right = mirror_copy(root.left)
    return copy


def is_integer(text):
    if "_" in text:
        return False
    try:
        int(text)
        return True
    except ValueError:
        return False


def read_values():
    while True:
        line = input("Enter integers separated by spaces (blank = empty tree): ").strip()
        tokens = line.split()

        if len(tokens) > 100:
            print("Too many values. Enter at most 100 values.")
            continue

        valid = True
        for token in tokens:
            if not is_integer(token):
                print("Invalid input '" + token + "'. Enter the complete list again.")
                valid = False
                break

        if valid:
            return [int(token) for token in tokens]


def read_key():
    while True:
        text = input("Enter the search key (integer): ").strip()
        if is_integer(text):
            return int(text)
        print("Invalid input. Enter a whole number.")


def read_choice(prompt, low, high):
    while True:
        text = input(prompt).strip()
        if is_integer(text) and low <= int(text) <= high:
            return int(text)
        print("Invalid choice. Enter a number from " + str(low) + " to " + str(high) + ".")


def check(label, passed):
    print(("PASS" if passed else "FAIL") + " " + label)



def program1():
    root = Node(10)
    root.left = Node(5)
    root.right = Node(15)
    root.left.left = Node(2)
    root.left.right = Node(7)
    root.right.left = Node(12)
    root.right.right = Node(20)

    show_traversals(root, "\nTraversals of the given tree:")

    pre = preorder(root)
    inn = inorder(root)
    post = postorder(root)

    check("First preorder value is 10", pre[0] == 10)
    check("Last postorder value is 10", post[-1] == 10)
    check("Each traversal has all 7 nodes exactly once",
          len(pre) == 7 and len(set(pre)) == 7 and
          len(inn) == 7 and len(set(inn)) == 7 and
          len(post) == 7 and len(set(post)) == 7)
    check("Traversals of None return empty lists",
          preorder(None) == [] and inorder(None) == [] and postorder(None) == [])


def program2():
    values = [50, 30, 70, 20, 40, 60, 80, 30]
    root = build_bst(values)

    print("Insertion list:", values)
    show_traversals(root, "\nTraversals of the BST:")

    check("Inorder is [20, 30, 40, 50, 60, 70, 80]",
          inorder(root) == [20, 30, 40, 50, 60, 70, 80])
    check("All traversals contain 7 values",
          len(preorder(root)) == 7 and len(inorder(root)) == 7 and len(postorder(root)) == 7)
    check("Building from an empty list gives None", build_bst([]) is None)


def program3():
    values = read_values()
    root = build_bst(values)

    print("\nInput list:", values)
    show_traversals(root, "\nTraversals of the BST:")

    print("\nStatistics:")
    print("Unique nodes:", count_nodes(root))
    print("Leaf nodes  :", count_leaves(root))
    print("Height      :", height(root))


def program4():
    values = [50, 30, 70, 20, 40, 60, 80, 35, 45]
    root = build_bst(values)

    print("Insertion list:", values)
    show_traversals(root, "\nFull tree traversals:")

    key = read_key()
    node = search(root, key)

    if node is None:
        print("\nValue not found")
    else:
        show_traversals(node, "\nSubtree rooted at " + str(key) + ":")
        print("Subtree node count:", count_nodes(node))
        print("Subtree sum       :", sum_values(node))


def program5():
    values = [40, 20, 60, 10, 30, 50, 70, 20]
    root = build_bst(values)

    print("Insertion list:", values)
    show_traversals(root, "\nOriginal tree:")

    original_pre = preorder(root)
    original_in = inorder(root)
    original_post = postorder(root)

    mirrored = mirror_copy(root)
    show_traversals(mirrored, "\nMirrored tree:")

    check("Mirrored inorder equals original inorder reversed",
          inorder(mirrored) == original_in[::-1])
    check("Original traversals are unchanged",
          preorder(root) == original_pre and
          inorder(root) == original_in and
          postorder(root) == original_post)
    check("Mirrored root is a different object from the original root",
          mirrored is not root)
    check("Empty tree mirrors to None", mirror_copy(None) is None)
    check("Single-node tree keeps the same traversal values",
          preorder(mirror_copy(Node(5))) == [5])



def main():
    while True:
        print("1. Traverse a Given Binary Tree")
        print("2. Build and Traverse a Binary Search Tree")
        print("3. Analyze a User Entered Search Tree")
        print("4. Search and Traverse a Subtree")
        print("5. Mirror a Tree and Compare Traversals")

        choice = read_choice("Which program do you want to run (1-5)? ", 1, 5)
        print()

        if choice == 1:
            program1()
        elif choice == 2:
            program2()
        elif choice == 3:
            program3()
        elif choice == 4:
            program4()
        else:
            program5()

        again = read_choice("\nDo you want to go again? (1 = Yes, 0 = No): ", 0, 1)
        if again == 0:
            break

    print("Goodbye!")


main()