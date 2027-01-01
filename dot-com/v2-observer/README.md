# Dot Com v2: Observer Pattern

[v1](../v1-inheritance)에 Observer pattern을 더한 버전입니다. DotCom이 맞을 때마다 남은 칸과 손상률을 출력합니다. 출력할 항목을 별도 class로 나누어, `DotCom`의 판정 코드를 고치지 않고 추가하거나 뺄 수 있게 만드는 방법을 학습했습니다.

## 실행 방법

`dot-com/v2-observer` 폴더에서 실행합니다.

```bash
javac -encoding UTF-8 -d out src/dotcomgame/*.java src/dotcomobservers/*.java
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

## 수정 사항

실습 때는 `Submarine`을 주석 처리해 게임에서 제외했습니다. 이를 고쳐 v1처럼 DotCom 4개가 모두 나오게 했습니다. 코드에는 `// 수정:` 주석으로 표시했습니다.

| 위치 | 수정 전 | 수정 후 | 이유 |
|:---|:---|:---|:---|
| `DotComBust.setUpGame` | `Submarine` 관련 코드가 주석 처리됨 | 주석을 풀고 observer 두 개를 등록 | v1에 있던 `Submarine`이 게임에서 빠져 있었음 |
| `Submarine.checkYourself` | `notifyObservers()` 호출 없음 | 맞았을 때 `notifyObservers()` 호출 | `DotCom`의 메서드를 override하면서 호출이 빠져, 맞아도 남은 칸과 손상률이 출력되지 않았음 |
| `Observable.detach` | `dettach` | `detach` | 메서드 이름 오타 |

## 동작 과정

1. `DotComBust`가 `attach`로 DotCom마다 `SurvivingCells`와 `DamageRate`를 등록합니다.
2. 추측이 맞으면 DotCom이 맞은 칸을 지우고 `notifyObservers()`를 호출합니다.
3. 등록한 순서대로 각 observer의 `update()`가 실행됩니다.
4. 각 observer는 DotCom에서 필요한 값을 가져와 출력합니다.

손상률은 `(처음 칸 수 - 남은 칸 수) / 처음 칸 수 × 100`입니다. `HeavyDotCom`은 같은 칸을 두 번씩 맞혀야 하므로 처음 칸 수를 6으로 계산합니다.

## 실행 예시

DotCom의 위치가 무작위라서 실행할 때마다 결과가 다릅니다. 중간 출력은 생략했습니다.

```text
Surviving cells in eToys.com: c0 e0 f0
Damage rate of eToys.com : 25.00%
hit eToys.com
Surviving cells in Dolphin.com: e1 f1
Damage rate of Dolphin.com : 33.33%
hit Dolphin.com
Surviving cells in Dolphin.com: e1
Damage rate of Dolphin.com : 66.67%
hit Dolphin.com
...
You sunk eToys.com : (
Surviving cells in eToys.com:
Damage rate of eToys.com : 100.00%
kill eToys.com
All Dot Coms are dead!
Took you long enough. 127 guesses.
```
