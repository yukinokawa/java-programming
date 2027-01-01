# Linked List

`int` key와 `double` value를 저장하는 singly linked list를 직접 구현한 콘솔 프로그램입니다. Node를 참조로 연결하고, 추가와 삭제 때 연결을 바꾸는 방법을 학습했습니다.

## 실행 방법

`linked-list` 폴더에서 실행합니다.

```bash
javac -d out src/*.java src/linkedlist/*.java
java -cp out LinkedListTestClass
```

## Class 구성

| Class | 역할 |
|:---|:---|
| `Node` | key와 value, 다음 node의 참조를 저장 |
| `LinkedList` | 첫 node와 원소 개수를 관리하고, 추가와 삭제, 출력을 담당 |
| `LinkedListTestClass` | 추가, 중복 key, 삭제, 없는 key 삭제를 차례로 확인 |

`Node`와 `LinkedList`의 field는 모두 `private`입니다. `Node`의 값은 getter와 setter로 다룹니다.

## 메서드

| 메서드 | 동작 | 시간 복잡도 |
|:---|:---|:---|
| `insert(key, value)` | 맨 끝에 추가. 같은 key가 있으면 추가하지 않고 `false` 반환 | O(n) |
| `delete(key)` | key가 같은 node를 삭제. 없으면 `false` 반환 | O(n) |
| `print()` | 원소 개수와 전체 원소를 저장된 순서대로 출력 | O(n) |

- `insert`는 중복 key를 확인하면서 마지막 node까지 이동한 뒤 새 node를 연결합니다.
- `delete`는 첫 node와 그 뒤의 node를 나누어 처리합니다. 첫 node를 지울 때는 시작 참조를 다음 node로 옮기고, 나머지는 이전 node를 다음 node에 바로 연결합니다.

## 실행 결과

```text
insert (5, 100)
insert (7, 29)
insert (2, 60)
insert (7, 80)
fail to insert (7, 80)
List: 3 elements
     (5,100.0)
     (7,29.0)
     (2,60.0)
delete a node with key = 5
delete a node with key = 5 again
fail to delete a node with key = 5
List: 2 elements
     (7,29.0)
     (2,60.0)
insert (10, 100)
insert (20, 200)
List: 4 elements
     (7,29.0)
     (2,60.0)
     (10,100.0)
     (20,200.0)
delete a node with key = 10
List: 3 elements
     (7,29.0)
     (2,60.0)
     (20,200.0)
```
