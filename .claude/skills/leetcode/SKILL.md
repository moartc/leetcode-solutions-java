---
name: leetcode
description: Scaffold a new LeetCode problem in this repo - creates the numbered package in src/main and src/test, an empty Solution with the given method signature, and a SolutionTest built from the LeetCode examples. Use when the user calls /leetcode or pastes a LeetCode problem (number, title, examples, Java signature) and wants the files created. Never solves the problem.
---

# leetcode: scaffold a problem

Input, in any order or format: number and title (`1791. Find Center of Star Graph`), the class/method
template from LeetCode, and the examples, either as text or as ready-made Java.

If the number, title, signature or examples are missing, ask only for what is missing. Do not guess the
signature or invent examples.

## 1. Paths

```
src/main/java/solutions/algorithms/<bucket>/<package>/Solution.java
src/test/java/solutions/algorithms/<bucket>/<package>/SolutionTest.java
```

Paths are relative to the repo root, not to the shell's current directory.

**Bucket**, by number: `_0_999`, `_1000_1999`, `_2000_2999`, `_3000_3999`, and so on in thousands.
Create it if it does not exist yet.

**Package**: `_<number>_<Title>`. Keep the title's capitalisation, drop apostrophes, replace every other
run of characters outside `[A-Za-z0-9]` with a single `_`, no trailing `_`.

| LeetCode | Package |
|---|---|
| 1791. Find Center of Star Graph | `_1791_Find_Center_of_Star_Graph` |
| 119. Pascal's Triangle II | `_119_Pascals_Triangle_II` |
| 435. Non-overlapping Intervals | `_435_Non_overlapping_Intervals` |
| 50. Pow(x, n) | `_50_Pow_x_n` |

If a `_<number>_*` folder already exists in main or test, do not overwrite anything: say so and ask.

## 2. Solution.java

The given template with an empty body. Package-private class, no comments, no `return`, no TODO, even
though a non-void method will not compile until the user fills it in.

```java
package solutions.algorithms._1000_1999._1791_Find_Center_of_Star_Graph;

class Solution {
    public int findCenter(int[][] edges) {

    }
}
```

- Add the imports the signature needs (`java.util.List`, `commons.TreeNode`, `commons.ListNode`).
- Leave out LeetCode's commented-out `TreeNode` / `ListNode` definition; use the one from `commons`.
- `commons.Node` has `val, left, right, next`. If the problem's `Node` has other fields
  (`neighbors`, `random`, `children`), do not change `commons.Node`: put a package-private `class Node`
  with the given definition in the problem's main package.

## 3. SolutionTest.java

```java
package solutions.algorithms._1000_1999._1791_Find_Center_of_Star_Graph;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void findCenter1() {
        int[][] edges = new int[][]{{1, 2}, {2, 3}, {4, 2}};
        int answer = solution.findCenter(edges);
        Assertions.assertThat(answer).isEqualTo(2);
    }
}
```

- One test per example, named `<method>1`, `<method>2`, ...
- One local variable per argument, named like the parameter. The result is always `answer`, typed with
  the method's return type.
- If the examples come with Java code, copy its values and declarations as they are and only fit them
  into this structure.
- Only the examples given. Expected values come from the example's Output, never from your own solving.
- AssertJ (`org.assertj.core.api.Assertions`), not JUnit assertions.

| Result | Assertion |
|---|---|
| number, String | `.isEqualTo(2)` (`2L` in the input when a `long` needs it) |
| boolean | `.isTrue()` / `.isFalse()` |
| double | `.isEqualTo(12.75, Offset.offset(1e-5))`, import `org.assertj.core.data.Offset` |
| `int[]`, `List<T>` | `.containsExactly(1, 2, 3)`; empty: `.isEmpty()` |
| "return in any order" | `.containsExactlyInAnyOrder(...)` |
| `int[][]` | `.isDeepEqualTo(new int[][]{{1, 2}, {3, 4}})` |
| `List<List<T>>` | `.containsExactly(List.of(1, 2), List.of(3))` |
| `void`, modified in place | call the method, then assert on the argument; no `answer` |

If several answers are accepted ("return any"), assert the example's output and mention it in the
final message.

A `List` argument: `new ArrayList<>(Arrays.asList(3, -2, 1))`, so that the solution may modify it.

### Linked lists

Build with nested constructors, assert node by node, and finish with the `null` after the last node:

```java
ListNode head = new ListNode(1, new ListNode(2));
ListNode answer = solution.swapPairs(head);
Assertions.assertThat(answer.val).isEqualTo(2);
Assertions.assertThat(answer.next.val).isEqualTo(1);
Assertions.assertThat(answer.next.next).isNull();
```

For long lists `solutions.utils.ListNodeAssertions.listsEquals(expected, answer)` is shorter, but it does
not compare the last node's value, so assert that one separately.

### Trees

LeetCode's `[1,null,2,3]` is level order, and children of a `null` are not listed: here 3 is the left
child of 2. Build bottom-up with named nodes, no array parser:

```java
TreeNode right = new TreeNode(2, new TreeNode(3), null);
TreeNode root = new TreeNode(1, null, right);
```

Assert a returned tree field by field (`answer.left.val`, `answer.right` `.isNull()`).
For bigger trees use `solutions.utils.TreeNodeUtils.treeNodeAsList(answer)` (`NodeUtils.nodeAsList` for
`Node`). It differs from LeetCode's format: a missing node adds a `null` on every deeper level too, so
`[1,null,2,3]` gives `1, null, 2, null, 3`. Write the expected list in that format, with
`Arrays.asList`, because `List.of` rejects `null`. It throws on an empty tree: use `.isNull()` there.

### Design problems (LRUCache, MinStack, ...)

Name the files after the class: `LRUCache.java`, `LRUCacheTest.java`. Keep the constructor and all methods
with empty bodies. There is no `solution` field: each example is one test that creates the object and
replays the calls in order, asserting every non-null result. Name the tests `test1`, `test2`, ...

## 4. Finish

Reply in Polish, briefly: the two created paths and anything worth checking. Do not run the tests (the
body is empty) and do not commit or offer to. Give no hints, approach or complexity: the user
solves the problem on their own.
