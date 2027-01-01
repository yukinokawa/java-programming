# Simple Chat

여러 client가 server를 거쳐 메시지를 주고받는 Swing 채팅 프로그램입니다. `Socket`으로 통신하고, thread로 여러 client를 동시에 처리하며, `synchronized`로 공유 데이터를 보호하는 방법을 학습했습니다.

## 실행 방법

`simple-chat` 폴더에서 실행합니다.

```bash
javac -encoding UTF-8 -d out src/SimpleNetworkingTest/*.java
java -cp out SimpleNetworkingTest.SimpleNetworkingTest
```

- server와 client 3개(`TalkerA`, `TalkerB`, `TalkerC`)가 한 번에 실행됩니다.
- 창 하나를 닫으면 프로그램 전체가 종료됩니다.
- 5000번 port를 사용하므로, 다른 프로그램이 이 port를 쓰고 있으면 채팅할 수 없습니다.

## Class 구성

| Class | 역할 |
|:---|:---|
| `SimpleNetworkingTest` | server를 먼저 실행하고 1초 뒤 client 3개를 실행 |
| `SimpleChatServer` | client의 연결을 받고, 받은 메시지를 모든 client에게 전달 |
| `SimpleChatClient` | server에 연결하고 채팅 창을 만듦 |
| `SimpleChatGUI` | 채팅 창을 표시하고 메시지를 보내고 받음 |

## 구현 범위

수업에서 제공한 시작 코드에 통신 기능을 직접 구현했습니다.

| 구분 | 내용 |
|:---|:---|
| 제공된 코드 | class와 메서드의 틀, 채팅 창 화면 구성, server와 `TalkerA`를 실행하는 코드 |
| 직접 구현 | server의 연결 처리와 메시지 전달, client의 연결, 메시지 보내기와 받기, `TalkerB`와 `TalkerC` 실행 |

## 동작 과정

1. server가 5000번 port에서 연결을 기다리고, client가 연결할 때마다 새 thread를 만듭니다. 그래서 한 client의 메시지를 기다리는 동안에도 다른 client를 처리할 수 있습니다.
2. 각 thread는 client에게 메시지를 보낼 `PrintWriter`를 `writers` 목록에 추가합니다.
3. 메시지를 입력하고 `Send`나 Enter를 누르면 client가 이름을 붙여 server로 보냅니다.
4. server는 받은 메시지를 `writers`에 있는 모든 client에게 보냅니다. 보낸 사람도 server를 거쳐 자기 메시지를 받습니다.
5. client는 별도 thread에서 메시지를 기다리다가, 도착하면 `SwingUtilities.invokeLater`로 event dispatch thread에서 채팅 창에 추가합니다.

여러 thread가 `writers`를 함께 사용하므로 추가, 삭제, 전달을 모두 `synchronized (writers)` 안에서 실행합니다. 한 메시지를 모두에게 보낸 뒤 다음 메시지를 보내기 때문에 모든 창에 같은 순서로 표시됩니다.

## 수정 사항

실습 때 작성한 코드에서 네 곳을 고쳤습니다. 코드에는 `// 수정:` 주석으로 표시했습니다.

| 위치 | 수정 전 | 수정 후 | 이유 |
|:---|:---|:---|:---|
| `SimpleChatGUI`의 `readLine()` 다음 줄 | 확인하지 않음 | `if (in_msg == null) break;` | server가 연결을 닫으면 `readLine()`이 계속 `null`을 반환해 채팅 창에 `null`이 끝없이 쌓였음 |
| `SimpleChatGUI`의 수신 반복문 `catch` 안 | 비어 있음 | `break;` | 연결이 강제로 끊기면 exception이 계속 발생해 반복이 끝나지 않았음 |
| `SimpleChatGUI`의 메시지 추가 | 수신 thread에서 `incoming.append` 호출 | `SwingUtilities.invokeLater`로 호출 | Swing 화면은 event dispatch thread에서 바꿔야 함 |
| `SimpleChatServer.echoMessages` | `try` 안에서 `writers.remove` 호출 | `finally`에서 호출 | client의 연결이 강제로 끊기면 exception이 발생해, 끊긴 client가 `writers`에 계속 남았음 |

## 실행 화면

| `TalkerA` | `TalkerB` | `TalkerC` |
|:---:|:---:|:---:|
| <img src="./images/talker-a.png" width="260" alt="세 사람의 메시지가 표시된 TalkerA 창"> | <img src="./images/talker-b.png" width="260" alt="같은 메시지가 표시된 TalkerB 창"> | <img src="./images/talker-c.png" width="260" alt="같은 메시지가 표시된 TalkerC 창"> |
