# Dot Com v2: Observer Pattern

[v1](../v1-inheritance)에 Observer pattern을 더한 버전입니다. DotCom이 맞을 때마다 남은 칸과 손상률을 출력합니다. 출력할 항목을 별도 class로 나누어, `DotCom`의 판정 코드를 고치지 않고 추가하거나 뺄 수 있게 만드는 방법을 학습했습니다.

## 실행 방법

`dot-com/v2-observer` 폴더에서 실행합니다.

```bash
javac -d out src/dotcomgame/*.java src/dotcomobservers/*.java
java -cp out dotcomgame.DotComBustLauncher
```

컴파일할 때 `unchecked` 안내가 나오지만 실행에는 영향이 없습니다.

## v1에서 달라진 점

| 대상 | 변경 내용 |
|:---|:---|
| `Observable` | observer 목록을 관리하고 모두에게 알리는 abstract class. 새로 추가 |
| `Observer` | `update()`를 정의한 interface. 새로 추가 |
| `SurvivingCells` | 남은 칸을 출력하는 observer. 새로 추가 |
| `DamageRate` | 손상률을 출력하는 observer. 새로 추가 |
| `DotCom` | `Observable`을 상속하고, 맞으면 `notifyObservers()` 호출 |
| `HeavyDotCom` | 손상률 계산에 쓸 처음 칸 수를 두 배로 저장 |
| `DotComBust` | DotCom마다 observer 두 개를 등록 |

`Submarine`은 게임에서 제외했습니다.

## 동작 과정

1. `DotComBust`가 `attach`로 DotCom마다 `SurvivingCells`와 `DamageRate`를 등록합니다.
2. 추측이 맞으면 DotCom이 맞은 칸을 지우고 `notifyObservers()`를 호출합니다.
3. 등록한 순서대로 각 observer의 `update()`가 실행됩니다.
4. 각 observer는 DotCom에서 필요한 값을 가져와 출력합니다.

손상률은 `(처음 칸 수 - 남은 칸 수) / 처음 칸 수 × 100`입니다. `HeavyDotCom`은 같은 칸을 두 번씩 맞혀야 하므로 처음 칸 수를 6으로 계산합니다.

## 실행 예시

DotCom의 위치가 무작위라서 실행할 때마다 결과가 다릅니다. 중간 출력은 생략했습니다.

```text
Surviving cells in Go2.com: c0 c2 c0 c1 c2
Damage rate of Go2.com : 16.67%
hit Go2.com
Surviving cells in Go2.com: c0 c2 c0 c2
Damage rate of Go2.com : 33.33%
hit Go2.com
Surviving cells in eToys.com: b4 c4 e4
Damage rate of eToys.com : 25.00%
hit eToys.com
...
You sunk Pets.com : (
Surviving cells in Pets.com:
Damage rate of Pets.com : 100.00%
kill Pets.com
All Dot Coms are dead!
Took you long enough. 339 guesses.
```
