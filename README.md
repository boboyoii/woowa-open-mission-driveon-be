# DriveOn Backend

DriveOn Backend는 DriveOn 게임에서 플레이어의 기록을 저장하고 조회하기 위한 백엔드 서버입니다.
플레이어의 주행 기록을 DB에 저장하고 나중에 랭킹을 불러올 때 사용됩니다.

## 기술 스택

- 프레임워크 : Spring Boot 3.5
- 언어 : Java 17
- 데이터베이스 : PostgreSQL (Supabase)
- ORM : Spring Data JPA
- 빌드 도구 : Gradle

## 기능 목록

- [x] **기록 저장** : 플레이어 이름과 주행 거리, 플레이 종료 시간을 DB에 저장한다.
- [x] **랭킹 조회** : 저장된 기록 중에서 주행 거리를 기준으로 상위 랭킹 10명을 보여준다. 

## API 명세 


### 1. 기록 저장 POST /api/records

**Request** : 이름, 주행 거리, 게임이 끝난 시간을 포함한다 
```json
{
  "playerName": "bobo",
  "distance": 1520,
  "playedAt": "2025-11-18T12:00:00Z"
}
```

**Response** :  저장된 레코드의 id와 모든 필드를 반환한다
```json
{
  "id": 1,
  "playerName": "bobo",
  "distance": 1520,
  "playedAt": "2025-11-18T12:00:00Z"
}
```


### 2. 랭킹 조회 GET /api/records/rankings 


**Response** : distance 기록이 높은 순으로 정렬된 기록 목록을 반환한다
```json5
[
  {
    "playerName": "bobo",
    "distance": 1520,
    "playedAt": "2025-11-18T12:00:00Z"
  },
  {
    "playerName": "minsoo",
    "distance": 980,
    "playedAt": "2025-11-18T11:30:00Z"
  },
  //... (최대 10개)
]
```
