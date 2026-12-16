# 프로젝트 실행
Java 17, Maven 3.9 이상. 테스트는 mvn -B test, 빌드는 mvn -B package.

## 계층 규칙
Controller는 Service를 통해 데이터를 조회하며 Mapper를 직접 호출하지 않습니다.
