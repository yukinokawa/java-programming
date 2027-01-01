# Rotating Java v2: 재생 오류 수정

[v1](../v1-basic)에서 찾은 오류를 고친 버전입니다. 버튼 구성과 기본 동작은 v1과 같습니다. 여러 thread가 같은 데이터를 함께 쓸 때 생기는 문제와 해결 방법을 학습했습니다.

## 실행 방법

`rotating-java/v2-replay-fix` 폴더에서 실행합니다.

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out LabMain
```

## v1의 문제

| 상황 | 결과 | 원인 |
|:---|:---|:---|
| 재생 중에 회전이나 배율 버튼을 누름 | 재생이 중간에 멈춤 | 재생 thread가 읽고 있는 `history`에 새 동작이 추가되어 `ConcurrentModificationException`이 발생. 빈 `catch`가 이를 숨김 |
| 재생 중에 `Replay`를 다시 누름 | 각도와 배율이 원래와 다르게 끝남 | 두 재생 thread가 같은 각도와 배율을 함께 바꿈 |
| `Scale Down`을 계속 누름 | 이미지가 180도 돌아간 채 다시 커짐 | 배율에 하한이 없어 0보다 작아짐 |

## 수정 사항

코드에는 `// 수정:` 주석으로 표시했습니다.

| 위치 | 수정 전 | 수정 후 |
|:---|:---|:---|
| `ReplayButtonListener` | 재생 중에도 모든 버튼을 누를 수 있음 | 재생하는 동안 버튼 5개를 비활성화하고, 끝나면 다시 활성화 |
| `MyDrawPanel.replayHistory` | 재생이 끝난 시점을 알리지 않고, 모든 exception을 무시 | 재생이 끝나면 `onFinish`를 실행하고, `InterruptedException`만 처리 |
| `MyDrawPanel.scaleJava` | 배율을 제한 없이 변경 | 배율이 0.1보다 작아지면 바꾸지 않고 `false` 반환 |
| `ScaleDownButtonListener` | 항상 기록 | 실제로 축소했을 때만 기록 |

- 버튼은 event dispatch thread에서 바꿔야 하므로, 재생 thread는 `SwingUtilities.invokeLater`로 `onFinish`를 실행합니다.
- `onFinish`는 `finally`에서 호출합니다. 그래서 재생 중에 exception이 발생해도 버튼이 비활성화된 채로 남지 않습니다.
- 0.1을 반복해서 빼면 `double` 계산 오차가 생깁니다. 그래서 하한을 비교할 때 `1e-9`만큼의 오차를 허용합니다.
- 재생 thread가 바꾸는 각도와 배율을 event dispatch thread가 동기화 없이 읽는 한계가 남아 있습니다. `javax.swing.Timer`를 쓰면 event dispatch thread에서 모두 처리할 수 있습니다.

## 확인한 결과

`CCW` 3번, `CW` 7번, `Scale Up` 5번, `Scale Down` 11번을 누르면 각도는 40도, 배율은 0.4배가 됩니다. 이 상태에서 다음 동작을 확인했습니다.

| 동작 | v1 | v2 |
|:---|:---|:---|
| `Replay`를 누르고 0.2초 뒤 `Replay`를 다시 누름 | 원래와 다른 값으로 끝남(예: 90도, -0.2배). 실행할 때마다 달라짐 | 40도, 0.4배로 끝남 |
| `Replay`를 누르고 0.2초 뒤 `CW`를 누름 | 재생이 중간에 멈춤 | 버튼이 눌리지 않고 끝까지 재생 |
| `Scale Down`을 13번 더 누름 | 배율이 0보다 작아짐 | 0.1배에서 멈춤 |
