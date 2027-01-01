# Dot Com v1: Inheritance

7×7 칸에 숨은 DotCom 4개를 찾아 모두 없애는 콘솔 게임입니다. Head First Java의 `DotComBust` 예제를 수업 실습에서 확장했습니다. `DotCom`을 상속한 class 4개를 만들고, inheritance와 method overriding을 학습했습니다.

## 실행 방법

`dot-com/v1-inheritance` 폴더에서 실행합니다.

```bash
javac -d out src/dotcomgame/*.java
java -cp out dotcomgame.DotComBustLauncher
```

컴파일할 때 `unchecked` 안내가 나오지만 실행에는 영향이 없습니다.

## Class 구성

| Class | 역할 |
|:---|:---|
| `DotComBustLauncher` | 게임 준비와 시작 |
| `DotComBust` | DotCom을 만들어 배치하고, 모두 없앨 때까지 추측을 반복한 뒤 결과 출력 |
| `GameHelper` | DotCom을 겹치지 않게 배치하고, 추측할 칸을 무작위로 생성 |
| `DotCom` | 이름과 남은 칸을 저장하고 `hit`, `miss`, `kill`을 판정하는 superclass |
| `ShortDotCom`, `LongDotCom`, `HeavyDotCom`, `Submarine` | `DotCom`을 상속한 subclass |

## DotCom 종류

| Class | 이름 | 칸 수 | 필요한 hit 수 | 특징 |
|:---|:---|:---:|:---:|:---|
| `ShortDotCom` | Pets.com | 2 | 2 | 기본 규칙 |
| `LongDotCom` | eToys.com | 4 | 4 | 기본 규칙 |
| `HeavyDotCom` | Go2.com | 3 | 6 | 같은 칸을 두 번씩 맞혀야 함 |
| `Submarine` | Dolphin.com | 3 | 3 | 한 번 맞으면 잠수하고, 잠수 중에는 맞지 않음 |

- `HeavyDotCom`은 `setLocationCells`를 override해 칸 목록을 두 번 저장합니다.
- `Submarine`은 `checkYourself`를 override합니다. 잠수한 뒤 남은 칸이 아닌 곳을 추측하면 다시 떠오릅니다. 다른 DotCom을 맞힌 추측은 `Submarine`까지 전달되지 않아 떠오르지 않습니다.
- `DotComBust`는 네 종류를 모두 `ArrayList<DotCom>`에 담고 `checkYourself`를 호출합니다. 어떤 메서드가 실행될지는 실제 객체의 type에 따라 정해집니다(polymorphism).

## 게임 규칙

- 칸은 `a0`부터 `g6`까지이며, 문자가 열이고 숫자가 행입니다.
- DotCom은 만든 순서에 따라 세로와 가로로 번갈아 배치합니다.
- 추측은 사용자가 입력하지 않고 `Random(10)`으로 만듭니다. 이미 추측한 칸이 다시 나올 수 있습니다.
- 빗나간 추측은 출력하지 않고 횟수에만 포함합니다.

## 실행 예시

추측 순서는 항상 같지만 DotCom의 위치가 무작위라서 실행할 때마다 결과가 다릅니다.

```text
hit Go2.com
hit eToys.com
hit Go2.com
hit Pets.com
hit eToys.com
hit Dolphin.com
hit Go2.com
hit Go2.com
hit Go2.com
hit eToys.com
You sunk Go2.com : (
kill Go2.com
You sunk Pets.com : (
kill Pets.com
You sunk eToys.com : (
kill eToys.com
hit Dolphin.com
You sunk Dolphin.com : (
kill Dolphin.com
All Dot Coms are dead!
Took you long enough. 193 guesses.
```
