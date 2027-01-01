# Polyline Editor

마우스로 점을 찍어 선과 다각형을 그리는 Swing 프로그램입니다. `MouseAdapter`로 클릭과 드래그 event를 처리하고, lambda로 버튼 동작을 등록하는 방법을 학습했습니다.

## 실행 방법

`polyline-editor` 폴더에서 실행합니다.

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out PolylineEditor
```

## Class 구성

| Class | 역할 |
|:---|:---|
| `PolylineEditor` | 창과 버튼을 만들고, 현재 그리는 도형의 listener를 등록하고 해제 |
| `MyDrawPanel` | 도형 목록을 저장하고 모든 도형의 선과 점을 그림 |
| `Polyline` | `MouseAdapter`를 상속해 점을 추가하고 옮김. 점 목록과 닫힘 여부를 저장 |
| `Point` | 점 하나의 x, y 좌표를 저장 |

## 조작 방법

| 조작 | 동작 |
|:---|:---|
| 빈 곳 클릭 | 점을 추가하고 이전 점과 선으로 연결 |
| 점을 누른 채 드래그 | 점을 옮김. 점 중심에서 가로, 세로 6px 안을 누르면 선택됨 |
| `Closed` | 마지막 점과 첫 점을 이어 도형을 완성하고 새 도형을 시작 |
| `Clear` | 모든 도형을 지우고 새 도형을 시작 |

- 점이 3개 미만이면 `Closed`를 눌러도 도형이 완성되지 않고, 계속 점을 추가할 수 있습니다.
- `Closed`로 완성한 도형은 더 이상 수정할 수 없습니다.

## 동작 과정

1. 프로그램을 시작하면 빈 `Polyline`을 만들어 `MyDrawPanel`의 목록에 넣고, panel의 mouse listener로 등록합니다.
2. 마우스를 누르면 `mousePressed`가 그 위치에 기존 점이 있는지 찾습니다. 있으면 그 점을 선택하고, 없으면 새 점을 추가합니다.
3. 드래그하면 `mouseDragged`가 선택한 점의 좌표를 바꾸고 `repaint()`를 호출합니다. 마우스를 놓으면 선택이 풀립니다.
4. `Closed`를 누르면 현재 도형의 listener를 해제하고 새 `Polyline`을 등록합니다. 그래서 마우스 event는 항상 지금 그리는 도형에만 전달됩니다.

## 수정 사항

실습 때 작성한 코드에서 한 곳을 고쳤습니다.

| 위치 | 수정 전 | 수정 후 |
|:---|:---|:---|
| `PolylineEditor`의 `Closed` 버튼 | 점이 3개 미만이어도 현재 도형이 끝나고 새 도형이 시작됨 | 점이 3개 이상일 때만 도형을 완성 |

## 실행 화면

<img src="./images/result.png" width="500" alt="별, 삼각형, 사각형을 그린 Polyline Editor 창">
