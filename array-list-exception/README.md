# Array List Exception

`ArrayList<String>`을 상속하고, 잘못된 index나 없는 문자열을 다룰 때 직접 만든 exception을 던지는 콘솔 프로그램입니다. checked exception을 정의하고 `throws`, `throw`, `try-catch`로 처리하는 방법을 학습했습니다.

## 실행 방법

`array-list-exception` 폴더에서 실행합니다.

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out ArrayListExcTest
```

## Class 구성

| Class | 역할 |
|:---|:---|
| `ArrayListExc` | `ArrayList<String>`을 상속하고, exception을 던지는 메서드를 추가 |
| `ArrayListOutOfBoundException` | index가 범위를 벗어났을 때 발생. `getIndex()`로 잘못된 index를 반환 |
| `ArrayListStringNotFoundException` | 찾는 문자열이 없을 때 발생. `getMessage()`로 찾던 문자열을 반환 |
| `ArrayListExcTest` | 7가지 상황에서 exception이 발생하는지 확인 |

두 exception은 모두 `Exception`을 상속한 checked exception입니다. 그래서 호출하는 쪽에서 `try-catch`로 처리하거나 `throws`로 넘겨야 컴파일됩니다.

## 메서드

| 메서드 | 동작 | 발생하는 exception |
|:---|:---|:---|
| `getExc(index)` | index 위치의 원소 반환 | `ArrayListOutOfBoundException` |
| `setExc(index, elem)` | index 위치의 원소를 변경하고 이전 원소 반환 | `ArrayListOutOfBoundException` |
| `removeExc(index)` | index 위치의 원소를 삭제하고 삭제한 원소 반환 | `ArrayListOutOfBoundException` |
| `indexOfExc(str)` | 값이 같은 첫 원소의 index 반환 | `ArrayListStringNotFoundException` |
| `removeExc(str)` | 값이 같은 첫 원소를 삭제하고 `true` 반환 | `ArrayListStringNotFoundException` |

- index가 `0`보다 작거나 `size() - 1`보다 크면 범위를 벗어난 것으로 봅니다.
- `removeExc`는 parameter 타입에 따라 index로 삭제하거나 문자열로 삭제합니다(overloading).
- exception은 `Exc`가 붙은 메서드에서만 바뀝니다. 상속받은 `get`, `set` 등은 기존 `ArrayList`와 똑같이 동작합니다.

## 실행 결과

```text
test 1
-1 is out of bound.
test 2
7 is out of bound.
test 3
test 4
7 is out of bound.
[Sunday, 월요일, Tuesday, Wednesday, Thursday, Friday, Saturday]
test 5
아주대학교 is not found.
test 6
7 is out of bound.
test 7
Monday is not found in the list
[Sunday, 월요일, Tuesday, Wednesday, Thursday, Friday, Saturday]
```

- test 3은 index가 범위 안에 있어 exception 없이 `Monday`를 `월요일`로 바꿉니다.
- test 7은 test 3에서 `Monday`가 `월요일`로 바뀌었기 때문에 exception이 발생합니다.
