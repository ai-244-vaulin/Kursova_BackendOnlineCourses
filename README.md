# **Варіант 2. Backend-сервіс управління онлайн-курсами**

---

# **Предметна область**

Необхідно розробити backend-сервіс для управління онлайн-курсами.

Система повинна забезпечувати зберігання та обробку інформації про курси, викладачів і студентів.

Користувачі системи повинні мати можливість створювати нові курси, редагувати інформацію про них,

видаляти записи та переглядати доступні курси.

Студенти можуть записуватись на курси. Один студент може проходити декілька курсів,

і один курс можуть проходити багато студентів.

Кожен курс складається з навчальних модулів.

---

# **Сутності системи**

| **Сутність** | **Поля** |
| --- | --- |
| **Instructor** | id: Long, firstName: String, lastName: String, email: String, specialization: String |
| **Course** | id: Long, title: String, description: Text, level: String, createdDate: LocalDate |
| **Student** | id: Long, firstName: String, lastName: String, email: String, registrationDate: LocalDate |
| **Enrollment** | id: Long, enrollmentDate: LocalDate, completionDate: LocalDate, progress: Integer |
| **Module** | id: Long, title: String, description: Text, orderIndex: Integer |

---

# **Зв’язки між сутностями**

| **Зв’язок** | **Тип** |
| --- | --- |
| Instructor — Course | 1 : N |
| Course — Module | 1 : N |
| Student — Course | M : N |
| Course — Enrollment | 1 : N |
| Student — Enrollment | 1 : N |

---

# **REST API**

## **Instructors**

| **Метод** | **Endpoint** | **Опис** |
| --- | --- | --- |
| POST | /instructors | Створити нового викладача |
| GET | /instructors | Отримати список викладачів |
| GET | /instructors/{id} | Отримати інформацію про викладача |
| PUT | /instructors/{id} | Оновити дані викладача |
| DELETE | /instructors/{id} | Видалити викладача |
| GET | /instructors/{id}/courses | Отримати курси викладача |

---

## **Courses**

| **Метод** | **Endpoint** | **Опис** |
| --- | --- | --- |
| POST | /courses | Створити новий курс |
| GET | /courses | Отримати список курсів |
| GET | /courses/{id} | Отримати інформацію про курс |
| PUT | /courses/{id} | Оновити дані курсу |
| DELETE | /courses/{id} | Видалити курс |
| GET | /courses/instructor/{instructorId} | Отримати курси викладача |
| GET | /courses/{id}/modules | Отримати модулі курсу |
| GET | /courses/{id}/students | Отримати студентів курсу |

---

## **Students**

| **Метод** | **Endpoint** | **Опис** |
| --- | --- | --- |
| POST | /students | Зареєструвати нового студента |
| GET | /students | Отримати список студентів |
| GET | /students/{id} | Отримати інформацію про студента |
| PUT | /students/{id} | Оновити дані студента |
| DELETE | /students/{id} | Видалити студента |
| GET | /students/{id}/courses | Отримати курси студента |

---

## **Enrollments**

| **Метод** | **Endpoint** | **Опис** |
| --- | --- | --- |
| POST | /enrollments | Записати студента на курс |
| GET | /enrollments | Отримати список записів |
| GET | /enrollments/{id} | Отримати інформацію про запис |
| PUT | /enrollments/{id}/progress | Оновити прогрес навчання |
| DELETE | /enrollments/{id} | Скасувати запис на курс |

---

## **Modules**

| **Метод** | **Endpoint** | **Опис** |
| --- | --- | --- |
| POST | /modules | Створити новий модуль |
| GET | /modules | Отримати список модулів |
| GET | /modules/{id} | Отримати інформацію про модуль |
| PUT | /modules/{id} | Оновити модуль |
| DELETE | /modules/{id} | Видалити модуль |
| POST | /courses/{id}/modules/{moduleId} | Додати модуль до курсу |
| DELETE | /courses/{id}/modules/{moduleId} | Видалити модуль з курсу |

---

# **Повнотекстовий пошук**

| **Метод** | **Endpoint** | **Опис** |
| --- | --- | --- |
| GET | /search/courses?query= | Пошук курсів за назвою або описом |
| GET | /search/courses/advanced?query=&level= | Розширений пошук курсів |
| GET | /search/students?query= | Пошук студентів |

---

# **Аналітичні запити**

| **Метод** | **Endpoint** | **Опис** |
| --- | --- | --- |
| GET | /analytics/courses/count | Загальна кількість курсів |
| GET | /analytics/students/count | Кількість студентів |
| GET | /analytics/enrollments/active | Кількість активних записів |
| GET | /analytics/enrollments/completed | Кількість завершених курсів |
| GET | /analytics/courses/by-level | Кількість курсів за рівнем |

---

# **Метрики сервісу**

| **Метод** | **Endpoint** | **Опис** |
| --- | --- | --- |
| GET | /actuator/health | Перевірка стану сервісу |
| GET | /actuator/metrics | Список доступних метрик |
| GET | /actuator/prometheus | Метрики для систем моніторингу |

