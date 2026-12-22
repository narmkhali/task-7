# Library Management System

Menyu ilə işləyən kitabxana proqramı: kitab və jurnal əlavə etmək, axtarmaq, götürmək, qaytarmaq. Java 17 və ya daha yeni versiya lazımdır.

## İşə salmaq

IntelliJ: qovluğu açın, SDK seçin, `Main` sinfini işə salın.

Terminal:

```
javac -encoding UTF-8 -d out src/az/iktex/library/*.java
java -cp out az.iktex.library.Main
```

## Əmrlər

| Əmr | Nə edir |
|---|---|
| `ADD` | Kitab (`BOOK`) və ya jurnal (`MAGAZINE`) əlavə edir |
| `SHOW` | Hamısını göstərir |
| `SEARCH` | Ada görə axtarır, böyük-kiçik hərf və kənar boşluqlar fərq etmir |
| `CHECKOUT` | Id ilə götürür |
| `RETURN` | Id ilə qaytarır |
| `EXIT` | Proqramı bağlayır |

Əmrləri kiçik hərflə də yazmaq olar. Kitabxanada ən çox 10 element saxlanılır. Proqram açılanda 3 nümunə element əlavə olunur.
