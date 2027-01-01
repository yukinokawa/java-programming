# Guess Game

두 player가 0~9 중 숫자를 하나씩 정하고, 상대의 숫자를 맞힐 때까지 번갈아 추측하는 콘솔 게임입니다. Class를 나누고 객체끼리 메서드를 호출하는 방법을 익혔습니다. Head First Java의 Guessing Game 예제를 바탕으로, 두 player가 서로의 숫자를 맞히도록 확장했습니다.

## 실행 방법

`guess-game` 폴더에서 실행합니다.

```bash
javac -d out src/prac2/*.java
java -cp out prac2.GameLauncher
```

## Class 구성

| Class | 역할 |
|:---|:---|
| `GameLauncher` | Player 3명을 만들고 게임을 두 번 시작 |
| `GuessGame` | 한쪽이 맞힐 때까지 라운드를 반복하고 결과 출력 |
| `Player` | 이름과 숫자를 저장하고, 숫자 정하기와 추측, 정답 확인을 담당 |

`Player`의 field는 모두 `private`입니다. 이름은 getter와 setter로 다루고, 추측한 숫자는 `guess()`가 정하며 getter로만 읽습니다. 정한 숫자 `myPick`에는 getter가 없습니다. 상대가 맞혔는지는 `askToGuess`가 `true` 또는 `false`로만 알려 줍니다.

## 실행 예시

숫자를 무작위로 정하므로 실행할 때마다 결과가 다릅니다.

```text
First Game Players are Tom and Monica
Tom has picked 5
Monica has picked 1
Monica is guessing 6
Tom is guessing 3
Monica is guessing 2
Tom is guessing 4
Monica is guessing 3
Tom is guessing 3
Monica is guessing 5
Tom is guessing 5
Monica got it right.
Second Game Players are Tom and john
Tom has picked 4
john has picked 8
john is guessing 5
Tom is guessing 8
Tom got it right.
```

## 게임 규칙

- 한 라운드에 두 player가 한 번씩 추측합니다. 같은 라운드에 둘 다 맞히면 둘 다 정답으로 출력합니다.
- 이전에 추측한 숫자를 기억하지 않아 같은 숫자를 다시 말할 수 있습니다.
