# Rotating Java v1: 기본 구현

버튼을 눌러 이미지를 회전하고 확대, 축소하는 Swing 프로그램입니다. 지금까지 누른 동작을 처음부터 다시 재생할 수도 있습니다. `ActionListener`로 버튼 event를 처리하고, `Graphics2D`로 이미지를 변환하는 방법을 학습했습니다.

재생 중에 버튼을 누르면 생기는 오류와 배율이 0보다 작아지는 오류는 [v2](../v2-replay-fix)에서 수정했습니다.

## 실행 방법

`rotating-java/v1-basic` 폴더에서 실행합니다. 이미지 `java.jpg`를 현재 폴더에서 읽으므로 다른 폴더에서 실행하면 이미지가 나오지 않습니다.

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out LabMain
```

## Class 구성

| Class | 역할 |
|:---|:---|
| `LabMain` | 창과 버튼을 만들고, 버튼마다 listener를 등록 |
| `MyDrawPanel` | 각도와 배율, 동작 기록을 저장하고 이미지를 그림 |
| `CCWButtonListener`, `CWButtonListener` | 회전 버튼을 처리 |
| `ScaleUpButtonListener`, `ScaleDownButtonListener` | 확대, 축소 버튼을 처리 |
| `ReplayButtonListener` | 재생 버튼을 처리 |

## 버튼

| 버튼 | 동작 | 기록 |
|:---|:---|:---|
| `CCW` | 반시계 방향으로 10도 회전 | `ROTATE:-10` |
| `CW` | 시계 방향으로 10도 회전 | `ROTATE:10` |
| `Scale Up` | 배율을 0.1 늘림 | `SCALE:0.1` |
| `Scale Down` | 배율을 0.1 줄임 | `SCALE:-0.1` |
| `Replay` | 처음 상태로 되돌린 뒤 기록한 동작을 순서대로 재생 | 기록하지 않음 |

## 동작 과정

1. 버튼을 누르면 listener가 `MyDrawPanel`의 각도나 배율을 바꾸고, 동작을 문자열로 기록합니다.
2. 값이 바뀌면 `repaint()`를 호출하고, Swing이 `paintComponent`를 실행해 화면을 다시 그립니다.
3. `paintComponent`는 좌표 원점을 panel 중앙으로 옮긴 뒤 회전과 배율을 적용하고, 200×200 크기의 이미지를 `(-100, -100)`에 그립니다. 그래서 이미지가 항상 자기 중심을 기준으로 회전합니다.
4. `Replay`를 누르면 각도와 배율을 처음 값으로 되돌리고, 별도 thread에서 기록을 50ms 간격으로 하나씩 실행합니다. 별도 thread에서 기다리므로 재생 중에도 화면이 멈추지 않습니다.

## 실행 화면

| 처음 상태 | `CCW` | `CW` |
|:---:|:---:|:---:|
| <img src="./images/initial.png" width="260" alt="회전하지 않은 처음 상태"> | <img src="./images/ccw.png" width="260" alt="반시계 방향으로 회전한 상태"> | <img src="./images/cw.png" width="260" alt="시계 방향으로 회전한 상태"> |

| `Scale Up` | `Scale Down` |
|:---:|:---:|
| <img src="./images/scale-up.png" width="260" alt="회전한 채로 확대한 상태"> | <img src="./images/scale-down.png" width="260" alt="회전한 채로 축소한 상태"> |
