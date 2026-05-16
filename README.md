# Project 6 - Othello

Java Swing과 Socket 통신을 사용해 만든 2인용 오셀로 게임입니다.

## 주요 기능

- 8x8 오셀로 게임판 표시
- 흑돌/백돌 턴 전환
- 둘 수 있는 위치 표시
- 돌 뒤집기 및 점수 계산
- 게임 종료 후 승자 표시
- `Server`와 `Client` 간 소켓 통신

## 실행 환경

- Java JDK 8 이상
- Windows PowerShell 기준 명령어

## 실행 방법

프로젝트 루트에서 Java 파일을 컴파일합니다.

```powershell
cd C:\SummerSemester\project6
javac -encoding UTF-8 -d bin src\*.java
```

서버를 먼저 실행합니다.

```powershell
cd C:\SummerSemester\project6\src
java -cp "..\bin;." Server
```

새 PowerShell 창을 열고 클라이언트를 실행합니다.

```powershell
cd C:\SummerSemester\project6\src
java -cp "..\bin;." Runner
```

## 프로젝트 구조

```text
project6
├── src
│   ├── Runner.java              # 클라이언트 실행 진입점
│   ├── Server.java              # 서버 실행 진입점
│   ├── Client.java              # 서버 접속 클라이언트
│   ├── GameBoard.java           # 게임 화면 및 버튼 이벤트
│   ├── Sender.java              # 소켓 데이터 송신
│   ├── Receiver.java            # 소켓 데이터 수신
│   ├── MyBtn.java               # 게임판 버튼 클래스
│   ├── FindAvailable*.java      # 착수 가능 위치 탐색
│   ├── FindFlip*.java           # 뒤집을 돌 탐색
│   ├── Flip.java                # 돌 뒤집기 처리
│   ├── Score.java               # 점수 계산
│   ├── End.java                 # 게임 종료 판정
│   └── *.jpg                    # 게임 이미지 리소스
├── bin                          # 컴파일된 class 파일
└── 오셀로.c.txt
```

## 참고

- 서버는 `16110` 포트를 사용합니다.
- 현재 `Client.java`의 서버 주소는 `localhost`로 설정되어 있어 같은 컴퓨터에서 서버와 클라이언트를 실행하는 방식입니다.
- 이미지 리소스 경로 때문에 실행 명령은 `src` 폴더에서 실행하는 것을 권장합니다.
