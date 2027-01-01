# Java Programming

객체지향프로그래밍 수업(2025년 가을)에서 한 Java 실습 8개를 모았습니다. 2027년 1월에 일부 실습의 오류를 고치고, 수정한 내용을 각 README에 적었습니다.

## 대표 실습

- **[Rotating Java v2](./rotating-java/v2-replay-fix)**: 재생 중에 버튼을 누르면 thread가 읽고 있는 기록에 새 동작이 추가되어 재생이 멈췄습니다. 재생하는 동안 버튼을 비활성화해 해결했습니다.
- **[Simple Chat](./simple-chat)**: server가 client마다 thread를 만들고, 공유하는 전송 목록을 `synchronized`로 보호합니다. 연결이 강제로 끊긴 client가 목록에 남는 오류도 고쳤습니다.

| Rotating Java | Simple Chat |
|:---:|:---:|
| <img src="./rotating-java/v1-basic/images/ccw.png" width="320" alt="이미지를 반시계 방향으로 회전한 Rotating Java 창"> | <img src="./simple-chat/images/talker-a.png" width="320" alt="세 사람의 메시지가 표시된 Simple Chat 창"> |

## 전체 실습

| 실습 | 내용 | 핵심 개념 | 시기 |
|:---|:---|:---|:---|
| [Guess Game](./guess-game) | 두 player가 서로의 숫자를 맞히는 게임 | class, encapsulation | 2025년 9월 |
| [Linked List](./linked-list) | key와 value를 저장하는 singly linked list | node, 참조 연결 | 2025년 9월 |
| [Array List](./array-list) | 문자열을 저장하는 array list | 배열 확장, 원소 이동 | 2025년 9월 |
| [Dot Com](./dot-com) | 7×7 칸에 숨은 DotCom을 찾아 없애는 게임 | inheritance, Observer pattern | 2025년 10월~11월 |
| [Array List Exception](./array-list-exception) | 직접 만든 exception을 던지는 array list | checked exception | 2025년 11월 |
| [Rotating Java](./rotating-java) | 이미지를 회전하고 확대, 축소하는 Swing 프로그램 | event 처리, `Graphics2D`, thread | 2025년 11월 (v2: 2027년 1월) |
| [Polyline Editor](./polyline-editor) | 마우스로 선과 다각형을 그리는 Swing 프로그램 | mouse event, lambda | 2025년 12월 |
| [Simple Chat](./simple-chat) | server를 거쳐 여러 client가 대화하는 Swing 채팅 프로그램 | socket, thread, `synchronized` | 2025년 12월 |

## 실행 방법

JDK 21을 기준으로 작성했습니다. 실습별 실행 명령은 각 폴더의 README에 있습니다.

```bash
git clone https://github.com/yukinokawa/java-programming.git
cd java-programming
```
