# Java Programming

객체지향프로그래밍 Java 실습

## 대표 실습

- **[Rotating Java v2](./rotating-java/v2-replay-fix)**: 재생 중에 버튼을 누르면 재생이 멈추는 오류의 원인을 찾아, 재생하는 동안 버튼을 비활성화해 해결했습니다.
- **[Simple Chat](./simple-chat)**: client마다 thread를 만들고 공유하는 전송 목록을 `synchronized`로 보호해, 모든 창에 메시지를 같은 순서로 표시합니다.

## 전체 실습

| 프로젝트 | 내용 | 날짜 |
|:---|:---|:---|
| [Guess Game](./guess-game) | 두 player가 서로의 숫자를 맞히는 게임. class와 encapsulation을 익힘 | 2025년 9월 |
| [Linked List](./linked-list) | key와 value를 저장하는 singly linked list. node 연결과 추가, 삭제를 실습 | 2025년 9월 |
| [Array List](./array-list) | 문자열을 저장하는 array list. 배열 확장과 원소 추가, 삭제를 실습 | 2025년 9월 |
| [Dot Com](./dot-com) | 7×7 칸에 숨은 DotCom을 찾아 없애는 게임. inheritance를 활용하고 Observer pattern을 구현 | 2025년 10월~11월 |
| [Array List Exception](./array-list-exception) | `ArrayList`를 상속해 직접 만든 exception을 던지는 array list. checked exception 정의와 처리를 실습 | 2025년 11월 |
| [Rotating Java](./rotating-java) | 버튼으로 이미지를 회전하고 확대, 축소하는 Swing 프로그램. event 처리와 `Graphics2D` 변환을 학습 | 2025년 11월 (v2: 2027년 1월) |
| [Polyline Editor](./polyline-editor) | 마우스로 점을 찍어 선과 다각형을 그리는 Swing 프로그램. mouse event 처리를 구현하고 lambda를 사용 | 2025년 12월 |
| [Simple Chat](./simple-chat) | 여러 client가 server를 거쳐 대화하는 Swing 채팅 프로그램. socket 통신과 thread, `synchronized`를 실습 | 2025년 12월 |

## 실행 방법

JDK 21을 기준으로 작성했습니다. 프로젝트별 실행 명령은 각 폴더의 README에 있습니다.

```bash
git clone https://github.com/yukinokawa/java-programming.git
cd java-programming
```
