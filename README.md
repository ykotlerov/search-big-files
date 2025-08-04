# Search Big Files

Консольная утилита, для поиска файлов больше заданного размера в указанной директории и её поддиректориях.  
Поддерживает многопоточный поиск с использованием Fork-Join Framework.

## 📥 Загрузка
Скачайте готовый JAR-файл:  
[SearchBigFiles-1.0.jar](https://github.com/ykotlerov/search-big-files/releases/latest)

## 🚀 Использование
```
bash
java -jar SearchBigFiles-1.0.jar <путь_к_папке> <минимальный_размер_в_МБ>
```
### Пример:

Поиск файлов >512 МБ в папке ~/Users
````
bash
java -jar SearchBigFiles-1.0.jar /Users 512
````
### Результат поиска:
````
text
Поиск в директории: /Users вложенных файлов размером более 512 Mb
--------------------------------------------------------------------
2.08Gb  C:\Users\User\Downloads\move_720p.mp4
1.28Gb  C:\Users\User\.docker\machine\machines\default\disk.vmdk
532.4Mb  C:\Users\User\Downloads\Docker Desktop Installer.exe
--------------------------------------------------------------------
````
## 🔧 Сборка из исходников


### Клонируйте репозиторий:
````
bash
git clone https://github.com/ykotlerov/search-big-files.git
````
### Соберите проект:
````
bash
mvn clean package
````
Готовый JAR будет в target/SearchBigFiles-1.0.jar

## ⚙️ Технологии

- Java 17+

- Fork-Join Framework (многопоточный поиск)
- Maven (сборка)


## 📌 Особенности
- Рекурсивный обход поддиректории

- Автоматическое преобразование размеров (Кб/Мб/Гб)

- Сортировка результатов по убыванию размера

- Оптимизация для больших директорий

## 📄 Лицензия
MIT License.

## 📬 Обратная связь
- **Telegram**: [@ykotlerov](https://t.me/ykotlerov)
- **Email**: worker2004k@mail.ru