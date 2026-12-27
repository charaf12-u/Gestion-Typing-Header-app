<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Inter&weight=800&size=24&pause=1500&color=00D9D9&center=true&vCenter=true&width=1000&lines=GESTION+%E2%80%94+ANDROID+UI+%26+NAVIGATION+DEMO;VIEW+BINDING+%E2%86%92+DATA+BINDING+%E2%86%92+FORM+VALIDATION;KOTLIN+ACTIVITIES+%26+BOTTOM+NAVIGATION+COMPONENTS" alt="Gestion Typing Header"/>

<br>

<img src="https://img.shields.io/badge/Kotlin-142631?style=for-the-badge&logo=kotlin&logoColor=white"/>
<img src="https://img.shields.io/badge/Android-00D9D9?style=for-the-badge&logo=android&logoColor=white"/>
<img src="https://img.shields.io/badge/ViewBinding-142631?style=for-the-badge&logo=androidstudio&logoColor=white"/>
<img src="https://img.shields.io/badge/DataBinding-00D9D9?style=for-the-badge&logo=jetpackcompose&logoColor=white"/>
<img src="https://img.shields.io/badge/Navigation_Component-142631?style=for-the-badge&logo=android&logoColor=white"/>

<br><br>

<table>
<tr>
<td align="center">
<b>CUSTOM TOOLBAR</b><br>
<sub>Menu • Notification • Back Actions</sub>
</td>

<td align="center">
<b>EMPLOYEE FORM</b><br>
<sub>Name • CIN • Gender Validation</sub>
</td>

<td align="center">
<b>NAVIGATION UI</b><br>
<sub>Home • Dashboard • Notifications</sub>
</td>

<td align="center">
<b>MVVM READY</b><br>
<sub>ViewModel & LiveData Fragments</sub>
</td>
</tr>
</table>

</div>

<br>

## Navigation

- [Mission Control](#mission-control)
- [System Architecture](#system-architecture)
- [Screens & Components](#screens--components)
- [Engineering Principles](#engineering-principles)
- [Technology Map](#technology-map)
- [Repository Map](#repository-map)
- [Run the App](#run-the-app)

<a id="mission-control"></a>

<div align="left">

<img src="https://readme-typing-svg.demolab.com?font=Inter&weight=800&size=29&pause=999999&color=00D9D9&vCenter=true&width=520&lines=MISSION+CONTROL" alt="Mission Control"/>

<img src="https://capsule-render.vercel.app/api?type=rect&color=00D9D9&height=2&width=330" alt="Section Line"/>

</div>

<br>

<table>
<tr>

<td width="50%" valign="top">

<h3>The Problem</h3>

<p>
Learning modern Android UI development requires combining several core
building blocks: custom toolbars, menus, Floating Action Buttons,
multi-activity navigation, form input validation, and fragment-based
navigation backed by ViewModels.
</p>

</td>

<td width="50%" valign="top">

<h3>The Engineering Response</h3>

<p>
<b>Gestion</b> (<code>com.example.ex</code>) brings these fundamentals
together in a compact Kotlin project featuring a custom toolbar in
<code>MainActivity</code>, an employee creation form in
<code>FormActivity</code>, and a Navigation Component host in
<code>HomeActivity</code>.
</p>

</td>

</tr>
</table>

> **Engineering Objective:** Provide a clean Android starter project demonstrating ViewBinding, DataBinding, Intent transitions, basic form validation, and Jetpack Navigation Fragments.

<br>

<a id="system-architecture"></a>

<div align="left">

<img src="https://readme-typing-svg.demolab.com?font=Inter&weight=800&size=29&pause=999999&color=00D9D9&vCenter=true&width=760&lines=SYSTEM+ARCHITECTURE+%E2%80%94+FLOW" alt="System Architecture"/>

<img src="https://capsule-render.vercel.app/api?type=rect&color=00D9D9&height=2&width=450" alt="Section Line"/>

</div>

<br>

```mermaid
flowchart LR

    A["MainActivity<br/>(Custom Toolbar + Options Menu)"] -->|"FAB Click"| B["FormActivity<br/>(Employee Form & Validation)"]
    B -->|"Return FAB"| A

    subgraph NAV["HomeActivity (Jetpack Navigation)"]
        H1["HomeFragment<br/>+ HomeViewModel"]
        H2["DashboardFragment<br/>+ DashboardViewModel"]
        H3["NotificationsFragment<br/>+ NotificationsViewModel"]
    end
```

<br>

<a id="screens--components"></a>

<div align="left">

<img src="https://readme-typing-svg.demolab.com?font=Inter&weight=800&size=29&pause=999999&color=00D9D9&vCenter=true&width=640&lines=SCREENS+%26+COMPONENTS" alt="Screens and Components"/>

<img src="https://capsule-render.vercel.app/api?type=rect&color=00D9D9&height=2&width=370" alt="Section Line"/>

</div>

<br>

| Component | Role | Key Features |
| :--- | :--- | :--- |
| `MainActivity.kt` | Main entry screen | `ActivityMainBinding`, custom toolbar listeners (menu, back, notifications), options menu (`menu_nav_bar`), FAB to open `FormActivity` |
| `FormActivity.kt` | Employee input form | Validates Name, CIN, and Gender (`RadioButton`), displays formatted `Toast` confirmation, clears fields on submit, return FAB |
| `HomeActivity.kt` | Navigation host | Hosts Jetpack Navigation graph across three destinations |
| `ui/home/*` | Home destination | `HomeFragment` + `HomeViewModel` |
| `ui/dashboard/*` | Dashboard destination | `DashboardFragment` + `DashboardViewModel` |
| `ui/notifications/*` | Notifications destination | `NotificationsFragment` + `NotificationsViewModel` |

<br>

<a id="engineering-principles"></a>

<div align="left">

<img src="https://readme-typing-svg.demolab.com?font=Inter&weight=800&size=29&pause=999999&color=00D9D9&vCenter=true&width=620&lines=ENGINEERING+PRINCIPLES" alt="Engineering Principles"/>

<img src="https://capsule-render.vercel.app/api?type=rect&color=00D9D9&height=2&width=360" alt="Section Line"/>

</div>

<br>

<table>
<tr>
<td align="center">
<b>VIEW & DATA BINDING</b><br>
<sub>Both <code>viewBinding</code> and <code>dataBinding</code> enabled in Gradle</sub>
</td>
<td align="center">
<b>FORM VALIDATION</b><br>
<sub>Checks required fields before accepting submission</sub>
</td>
</tr>
<tr>
<td align="center">
<b>LIFECYCLE-AWARE UI</b><br>
<sub><code>LiveData</code> and <code>ViewModel</code> integration inside Fragments</sub>
</td>
<td align="center">
<b>NAVIGATION COMPONENT</b><br>
<sub>Decoupled fragment switching with <code>navigation-fragment-ktx</code></sub>
</td>
</tr>
</table>

<br>

<a id="technology-map"></a>

<div align="left">

<img src="https://readme-typing-svg.demolab.com?font=Inter&weight=800&size=29&pause=999999&color=00D9D9&vCenter=true&width=520&lines=TECHNOLOGY+MAP" alt="Technology Map"/>

<img src="https://capsule-render.vercel.app/api?type=rect&color=00D9D9&height=2&width=310" alt="Section Line"/>

</div>

<br>

| Domain | Technology |
| :--- | :--- |
| **Language** | Kotlin (JVM 1.8) |
| **Android SDK** | `minSdk 24` / `targetSdk 34` / `compileSdk 34` |
| **UI & Layout** | Material Components • ConstraintLayout • AppCompat |
| **Architecture** | Lifecycle ViewModel & LiveData • Navigation Component |
| **Testing** | JUnit • AndroidX JUnit • Espresso |

<br>

<a id="repository-map"></a>

<div align="left">

<img src="https://readme-typing-svg.demolab.com?font=Inter&weight=800&size=29&pause=999999&color=00D9D9&vCenter=true&width=560&lines=REPOSITORY+MAP" alt="Repository Map"/>

<img src="https://capsule-render.vercel.app/api?type=rect&color=00D9D9&height=2&width=330" alt="Section Line"/>

</div>

<br>

```text
EX/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/example/ex/
│       │   │   ├── MainActivity.kt
│       │   │   ├── FormActivity.kt
│       │   │   ├── HomeActivity.kt
│       │   │   └── ui/
│       │   │       ├── home/
│       │   │       │   ├── HomeFragment.kt
│       │   │       │   └── HomeViewModel.kt
│       │   │       ├── dashboard/
│       │   │       │   ├── DashboardFragment.kt
│       │   │       │   └── DashboardViewModel.kt
│       │   │       └── notifications/
│       │   │           ├── NotificationsFragment.kt
│       │   │           └── NotificationsViewModel.kt
│       │   └── res/
│       ├── test/java/com/example/ex/ExampleUnitTest.kt
│       └── androidTest/java/com/example/ex/ExampleInstrumentedTest.kt
├── gradle/libs.versions.toml
├── build.gradle.kts
└── settings.gradle.kts
```

<br>

<a id="run-the-app"></a>

<div align="left">

<img src="https://readme-typing-svg.demolab.com?font=Inter&weight=800&size=29&pause=999999&color=00D9D9&vCenter=true&width=470&lines=RUN+THE+APP" alt="Run the App"/>

<img src="https://capsule-render.vercel.app/api?type=rect&color=00D9D9&height=2&width=290" alt="Section Line"/>

</div>

<br>

```bash
./gradlew assembleDebug
./gradlew test
```

Or open `EX/` directly in **Android Studio** and run on an emulator/device (`API 24+`).

<br>

<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Inter&weight=800&size=22&pause=2200&color=00D9D9&center=true&vCenter=true&width=1000&lines=GESTION+%E2%80%94+CORE+ANDROID+UI+%26+NAVIGATION+FUNDAMENTALS.;VIEW+BINDING+%E2%80%A2+FORMS+%E2%80%A2+JETPACK+NAVIGATION." alt="Gestion Footer"/>

<br><br>

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:142631,100:00D9D9&height=105&section=footer" alt="Wave Footer"/>

</div>
