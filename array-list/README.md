# Array List

문자열을 저장하는 array list를 `String` 배열로 직접 구현한 콘솔 프로그램입니다. 배열이 가득 차면 크기를 늘리고, 중간에 추가하거나 삭제할 때 원소를 옮기는 방법을 학습했습니다.

## 실행 방법

`array-list` 폴더에서 실행합니다.

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out StringArrayListTest
```

## Class 구성

| Class | 역할 |
|:---|:---|
| `StringArrayList` | 배열과 원소 개수를 관리하고, 추가와 삭제, 조회, 수정, 검색, 출력을 담당 |
| `StringArrayListTest` | `size()`를 제외한 메서드를 차례로 호출하고 결과를 출력해 확인 |

## 메서드

| 메서드 | 동작 | 시간 복잡도 |
|:---|:---|:---|
| `add(val)` | 맨 끝에 추가 | 평균(amortized) O(1) |
| `insert(index, val)` | index 위치에 추가하고 뒤의 원소를 한 칸씩 뒤로 이동 | O(n) |
| `remove(index)` | index 위치의 원소를 삭제하고 뒤의 원소를 한 칸씩 앞으로 이동 | O(n) |
| `get(index)` | index 위치의 원소 반환 | O(1) |
| `set(index, val)` | index 위치의 원소를 변경 | O(1) |
| `indexOf(val)` | 값이 같은 첫 원소의 index 반환. 없으면 `-1` 반환 | O(n) |
| `contains(val)` | 값이 있으면 `true` 반환 | O(n) |
| `size()` | 원소 개수 반환 | O(1) |
| `println()` | 전체 원소를 저장된 순서대로 한 줄에 출력 | O(n) |

- 배열은 8칸으로 시작하고, 가득 찬 상태에서 원소를 추가하면 2배 크기의 새 배열로 옮깁니다.
- 원소를 옮길 때는 `System.arraycopy`를 사용합니다.
- index가 범위를 벗어나면 `insert`, `remove`, `set`은 `false`를, `get`은 `null`을 반환합니다.
- `null`도 저장하고 검색할 수 있습니다.
- `get`은 저장된 값이 `null`일 때와 index가 범위를 벗어났을 때 모두 `null`을 반환하므로 둘을 구분할 수 없습니다.

## 수정 사항

실습 때 작성한 코드에서 두 곳을 고쳤습니다. 코드에는 `// 수정:` 주석으로 표시했습니다.

| 위치 | 수정 전 | 수정 후 | 이유 |
|:---|:---|:---|:---|
| `size` field | `int size = 0;` | `private int size = 0;` | 같은 package의 다른 class가 원소 개수를 바꿀 수 있었음 |
| `indexOf` | `data[i].equals(val)` | `Objects.equals(data[i], val)` | `null`을 저장한 뒤 검색하면 `NullPointerException`이 발생할 수 있었음 |

## 실행 결과

```text
get() TEST: 4
1 2 3 4 5 6 7
0 1 2 3 4 55 5 6 7
0 1 2 4 55 5 6 7
0 1 2 33 55 5 6 7
0 1 2 33 55 5 6 7 8
0 1 2 33 55 5 6 7 9
```
