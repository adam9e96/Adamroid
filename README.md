# Adamroid

## 📚 챕터

### Chapter 1: Text & Modifier
**학습 목표**: Jetpack Compose의 기본적인 텍스트 표시와 수정자(Modifier)이용 예시

**주요 내용**:
- `Text` 컴포저블을 사용한 텍스트 표시
- `Modifier`를 통한 스타일링 (배경색, 패딩 등)
- 텍스트 스타일링 (`fontSize`, `color`, `fontStyle`)
- 텍스트 그림자 효과 (`Shadow`)
- 텍스트 마퀴(Marquee) 효과 (`basicMarquee`)
- 레이아웃 컴포저블 (`Column`, `Spacer`)

---

### Chapter 2: State & Button
**학습 목표**: Compose의 상태(State) 관리와 사용자 인터랙션 처리 방법을 학습

**주요 내용**:
- 상태 관리 (`remember`, `mutableStateOf`, `mutableIntStateOf`)
- 상태 변경에 따른 UI 업데이트
- `Button` 컴포저블 사용
- `TextField`를 사용한 텍스트 입력 (`TextFieldState`)
- 상태를 통한 동적 UI 변경 (색상 변경, 카운터 등)

---

### Chapter 2_exam: Todo 리스트 앱 만들기
**학습 목표**: Chapter 2에서 배운 내용을 활용하여 실제 Todo 리스트 구현

**주요 내용**:
- 데이터 클래스 정의 (`TodoItem`)
- 리스트 상태 관리 (`mutableStateListOf`)
- 체크박스 (`Checkbox`) 사용
- 리스트 아이템 추가/삭제/수정 기능
- 조건부 UI 렌더링 (수정 모드)
- 텍스트 장식 (`TextDecoration.LineThrough`)
- `Row`, `Column`을 활용한 레이아웃 구성
- 아이콘 사용 (`Icon`, `Icons.Filled.Add`)

---

### Chapter 3: LazyColumn 사용
**학습 목표**: 효율적인 리스트 표시를 위한 `LazyColumn` 사용기

**주요 내용**:
- `LazyColumn` 컴포저블 사용
- `items` 함수를 통한 리스트 아이템 렌더링
- 대량의 데이터를 효율적으로 표시하는 방법
- 리스트 아이템 스타일링 (`border`)

---

### Chapter 3-2: Card를 사용한 리스트
**학습 목표**: `Card` 컴포저블을 활용하여 더 나은 UI를 가진 리스트만들어보기

**주요 내용**:
- 데이터 클래스 정의 및 리스트 생성
- `Card` 컴포저블 사용
- 카드 엘리베이션 설정 (`cardElevation`)
- Material Design 타이포그래피 사용 (`MaterialTheme.typography`)
- 리스트 아이템을 카드 형태로 표시

---

### Chapter 3-3: Navigation Graph
**학습 목표**: Jetpack Navigation Compose를 사용하여 화면 간 이동을 구현

**주요 내용**:
- `NavHost`와 `NavController` 사용
- `NavGraph` 정의 및 화면 연결
- 화면 간 네비게이션 (`navigate`)
- 네비게이션 인자 전달 (`navArgument`, `NavType`)
- 여러 화면 구성 (Home, Detail, Setting)

**파일 위치**: 
- `app/src/main/java/com/adam9e96/adamroid/chapter/chapter3_list/Chapter3Screen3.kt`
- `app/src/main/java/com/adam9e96/adamroid/chapter/chapter3_list/navi/Ch3NavGraph.kt`

---

### Chapter 4: Bottom Navigation Bar
**학습 목표**: 하단 네비게이션 바를 구현

**주요 내용**:
- `Scaffold` 컴포저블 사용
- `NavigationBar`와 `NavigationBarItem` 구현
- Enum 클래스를 활용한 네비게이션 아이템 관리
- 현재 화면에 따른 선택 상태 표시
- `NavHost`와 Bottom Navigation 연동
- 백스택 관리 (`popUpTo`, `launchSingleTop`, `restoreState`)
- 아이콘 사용 (`Icons.Default`)

**파일 위치**: 
- `app/src/main/java/com/adam9e96/adamroid/chapter/chapter4_bottom_navigation/Chapter4Screen.kt`
- `app/src/main/java/com/adam9e96/adamroid/chapter/chapter4_bottom_navigation/BottomNavigationBarEx.kt`

---

### Chapter 5: TopAppBar와 Bottom Navigation Bar
**학습 목표**: 상단 앱 바와 하단 네비게이션 바를 함께 사용하는 완전한 네비게이션 구조 구현

**주요 내용**:
- `TopAppBar` 컴포저블 사용
- 뒤로가기 버튼 구현 (`navigationIcon`)
- `Scaffold`에서 `topBar`와 `bottomBar` 동시 사용
- `innerPadding`을 통한 콘텐츠 영역 조정
- 선택된 아이템에 따른 화면 내용 변경
- Material Icons 사용 (`Icons.AutoMirrored.Filled.ArrowBack`)

**파일 위치**: `app/src/main/java/com/adam9e96/adamroid/chapter/chapter5_topbar/Chapter5Screen.kt`

---

## 🛠 기술 스택

- **언어**: Kotlin
- **UI 프레임워크**: Jetpack Compose
- **네비게이션**: Navigation Compose
- **Material Design**: Material3